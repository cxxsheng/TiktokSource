package com.alibaba.a.a.a;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class h implements com.alibaba.a.a.c.b {
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public Map<String, String> f;

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        if (this.f == null) {
            this.f = new HashMap();
        }
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        this.a = null;
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = null;
        Map<String, String> map = this.f;
        if (map != null) {
            map.clear();
        }
    }
}
