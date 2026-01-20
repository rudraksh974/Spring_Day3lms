package com.example.day3part1.controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class Student_controller {
    @GetMapping("/")
    public String fun(){
        return "Rudraksha";
    }
}
