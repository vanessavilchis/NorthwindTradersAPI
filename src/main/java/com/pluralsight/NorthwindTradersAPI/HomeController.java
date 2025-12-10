package com.pluralsight.NorthwindTradersAPI;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @RequestMapping(path="/", method= RequestMethod.GET)
    public String index(@RequestParam(required = false) String country) {
        if (country != null) {
            return "Hello " + country;
        } else {
            return "Hello World";
        }
    }
}

