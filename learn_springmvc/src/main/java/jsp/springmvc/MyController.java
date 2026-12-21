package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController 
{
	@GetMapping("/home")
	public String homepage()
	{
		return "home.jsp";
	}
	@GetMapping("/student")
	public String studentDetails(Model model)
	{
		model.addAttribute("sid", 14);
		model.addAttribute("sname", "Smith");
		return "student.jsp";
	}
	@GetMapping("/employee")
	public String employeeDetails(ModelMap map)
	{
		map.put("role", "HR");
		map.put("salary", 45000.5);
		return "employee.jsp";
	}
	

	@GetMapping("/product")
	public ModelAndView productDetails(ModelAndView view)
	{
		view.addObject("pid: ", 401);
		view.addObject("pname: ", "laptop");
		view.setViewName("product.jsp");
		return view;
	}
	
//	@PostMapping("/save")
//	public ModelAndView saveStudent(HttpServletRequest req, ModelAndView view)
//	{
//		String sid = req.getParameter("id");
//		String sname = req.getParameter("name");
//		String sgender = req.getParameter("gender");
//		String sage = req.getParameter("age");
//		
//		view.addObject("id", sid);
//		view.addObject("name", sname);
//		view.addObject("gender", sgender);
//		view.addObject("age", sage);
//		view.setViewName("display.jsp");
//		return view;
//	}
	@PostMapping("/save")
	public  ModelAndView saveStudent(@ModelAttribute Student s, ModelAndView view)
	{
		view.addObject("student", s);
		view.setViewName("display.jsp");
		return view;
	}
	
	@GetMapping("/form")
	public String formCall() {
		return "form.jsp";
	}
	
	@PostMapping("/save")
	public ModelAndView saveEmployee(@ModelAttribute Employee e, ModelAndView view)
	{
		view.addObject("employee", e);
		view.setViewName("display.jsp");
		return view;
	}
}