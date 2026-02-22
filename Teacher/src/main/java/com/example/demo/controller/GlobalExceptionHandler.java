package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exception.InvalidDepartment;
import com.example.demo.exception.InvalidEmail;
import com.example.demo.exception.InvalidId;
import com.example.demo.exception.InvalidMobileNumber;
import com.example.demo.exception.InvalidRoll;
@RestControllerAdvice
public class GlobalExceptionHandler  {
	
	@ExceptionHandler(InvalidMobileNumber.class)
	public ResponseEntity<?> invalidMobileNumber(InvalidMobileNumber e) {
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
				.body(e.getMessage());
	}
	
		
	@ExceptionHandler(InvalidId.class)
	public ResponseEntity<?> invalidId(InvalidId e) {
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
				.body(e.getMessage());		

	}
	
	
	@ExceptionHandler(InvalidRoll.class)
	public ResponseEntity<?> invalidRoll(InvalidRoll e) {
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
				.body(e.getMessage());		

	}
	
	
	@ExceptionHandler(InvalidEmail.class)
	public ResponseEntity<?> invalidEmail(InvalidEmail e) {
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
				.body(e.getMessage());		

	}
	
	
	@ExceptionHandler(InvalidDepartment.class)
	public ResponseEntity<?> invalidDepartment(InvalidDepartment e) {
		return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
				.body(e.getMessage());

	}
			

}
