package com.alibaba.a.a.g;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class k implements com.alibaba.a.a.c.b {
    public Map<i, com.alibaba.a.a.a.d> a = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Multi-variable type inference failed */
    public com.alibaba.a.a.a.d a(Integer num, String str, String str2, String str3, Class<? extends com.alibaba.a.a.a.d> cls) throws IllegalAccessException, InstantiationException {
        Object objA;
        boolean z;
        com.alibaba.a.a.a.d dVar;
        if (num.intValue() == com.alibaba.a.a.a.f.STAT.a()) {
            objA = j.a().a(str, str2);
            z = false;
        } else {
            objA = com.alibaba.a.a.c.a.a().a(i.class, str, str2, str3);
            z = true;
        }
        if (objA == null) {
            return null;
        }
        if (this.a.containsKey(objA)) {
            com.alibaba.a.a.a.d dVar2 = this.a.get(objA);
            if (z) {
                com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) objA);
            }
            return dVar2;
        }
        synchronized (k.class) {
            dVar = (com.alibaba.a.a.a.d) com.alibaba.a.a.c.a.a().a(cls, num, str, str2, str3);
            this.a.put(objA, dVar);
        }
        return dVar;
    }

    public List<com.alibaba.a.a.a.d> a() {
        return new ArrayList(this.a.values());
    }

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        if (this.a == null) {
            this.a = Collections.synchronizedMap(new HashMap());
        }
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        Iterator<com.alibaba.a.a.a.d> it = this.a.values().iterator();
        while (it.hasNext()) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) it.next());
        }
        this.a.clear();
    }
}
