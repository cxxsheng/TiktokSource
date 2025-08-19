package com.alibaba.a.a.a;

import org.json.JSONObject;

/* loaded from: classes41.dex */
public class b extends d {
    public int a;
    public double b;

    public synchronized void a(double d) {
        this.b += d;
        this.a++;
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public synchronized void a(Object... objArr) {
        super.a(objArr);
        this.b = 0.0d;
        this.a = 0;
    }

    @Override // com.alibaba.a.a.a.d
    public synchronized JSONObject c() {
        JSONObject jSONObjectC;
        jSONObjectC = super.c();
        try {
            jSONObjectC.put("count", this.a);
            jSONObjectC.put("value", this.b);
        } catch (Exception unused) {
        }
        return jSONObjectC;
    }
}
