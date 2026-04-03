package com.example.crudsimple.controller;

import java.util.List;

import com.example.crudsimple.entity.Employee;
import com.example.crudsimple.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepository employeeRepository;


    private static final Logger logger=LoggerFactory.getLogger(EmployeeController.class);

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
            Employee savedEmployee=employeeRepository.save(employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);

    }



    //Get All Employee
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        List<Employee> employees=employeeRepository.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(employees);
    }
    //Get Specific employee
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeRepository.getEmployeesById(id))  ;
    }


    //Delete Employee by Id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){


        employeeRepository.deleteById(id);

            return ResponseEntity.noContent().build();

    }


}