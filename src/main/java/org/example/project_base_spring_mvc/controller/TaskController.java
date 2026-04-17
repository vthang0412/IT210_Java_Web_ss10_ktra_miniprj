package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        TaskItem t1 = new TaskItem();
        t1.setId("1");
        t1.setTitle("Học Java");
        t1.setDeadline(LocalDate.now().plusDays(3));
        t1.setPriority("HIGH");

        TaskItem t2 = new TaskItem();
        t2.setId("2");
        t2.setTitle("Làm bài tập");
        t2.setDeadline(LocalDate.now().plusDays(5));
        t2.setPriority("MEDIUM");

        tasks.add(t1);
        tasks.add(t2);
    }


    @GetMapping("/tasks")
    public String list(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/add")
    public String showForm(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks/add")
    public String save(
            @Valid @ModelAttribute("task") TaskItem task,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "task-form";
        }

        tasks.add(task);

        return "redirect:/tasks";
    }
}
