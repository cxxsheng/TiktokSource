package com.alibaba.a.a.c;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public class a {
    public static a b = new a();
    public Map<Class<? extends b>, c<? extends b>> a = new HashMap();

    public static a a() {
        return b;
    }

    private synchronized <T extends b> c<T> a(Class<T> cls) {
        c<T> cVar;
        cVar = (c) this.a.get(cls);
        if (cVar == null) {
            cVar = new c<>();
            this.a.put(cls, cVar);
        }
        return cVar;
    }

    public <T extends b> T a(Class<T> cls, Object... objArr) throws IllegalAccessException, InstantiationException {
        T tNewInstance = (T) a(cls).a();
        if (tNewInstance == null) {
            try {
                tNewInstance = cls.newInstance();
                if (tNewInstance != null) {
                }
            } catch (Exception e) {
                com.alibaba.a.a.b.b.a(e);
            }
            return tNewInstance;
        }
        tNewInstance.a(objArr);
        return tNewInstance;
    }

    public <T extends b> void a(T t2) {
        if (t2 == null || (t2 instanceof e) || (t2 instanceof d)) {
            return;
        }
        a(t2.getClass()).a(t2);
    }
}
