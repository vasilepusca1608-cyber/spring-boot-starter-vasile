package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StarterName {

        @GetMapping("/start")
        public String getStart() {
            return "Vasile Pusca";
        }

}
