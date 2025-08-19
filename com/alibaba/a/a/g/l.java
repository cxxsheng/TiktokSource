package com.alibaba.a.a.g;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes41.dex */
public class l extends d {
    public static final Set<com.alibaba.a.b.e.a> b = new HashSet<com.alibaba.a.b.e.a>() { // from class: com.alibaba.a.a.g.l.1
        {
            add(com.alibaba.a.b.e.a.PAGE);
            add(com.alibaba.a.b.e.a.ARG1);
            add(com.alibaba.a.b.e.a.ARG2);
            add(com.alibaba.a.b.e.a.ARG3);
            add(com.alibaba.a.b.e.a.ARGS);
        }
    };

    @Override // com.alibaba.a.a.g.d, com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        super.a(objArr);
    }

    public Integer c() {
        int iA;
        String str;
        Map<String, String> map = this.a;
        if (map == null || (str = map.get(com.alibaba.a.b.e.a.EVENTID.toString())) == null) {
            iA = 0;
        } else {
            try {
                iA = com.alibaba.a.a.f.a.a(str);
            } catch (NumberFormatException unused) {
            }
        }
        return Integer.valueOf(iA);
    }

    @Override // com.alibaba.a.a.g.d, com.alibaba.a.a.c.b
    public void d() {
        super.d();
    }
}
