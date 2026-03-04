package com.woodev.securecapita.repository;

import com.woodev.securecapita.domain.User;

import java.util.Collection;

public interface UserRepository<T extends User> {
    /* Basic CRUD Operations */
    T Create(T data);
    Collection<T> list(int page, int pageSize);
    T get(Long id);
    T update(T data);
    void delete(Long id);
}
