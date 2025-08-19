package com.alibaba.a.a.a;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public abstract class d implements com.alibaba.a.a.c.b {
    public String e;
    public String f;
    public String g;
    public int h;

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        Object obj;
        this.h = ((Integer) objArr[0]).intValue();
        this.e = (String) objArr[1];
        this.f = (String) objArr[2];
        if (objArr.length <= 3 || (obj = objArr[3]) == null) {
            return;
        }
        this.g = (String) obj;
    }

    public JSONObject c() throws JSONException {
        JSONObject jSONObject = (JSONObject) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.e.class, new Object[0]);
        try {
            jSONObject.put("page", this.e);
            jSONObject.put("monitorPoint", this.f);
            String str = this.g;
            if (str != null) {
                jSONObject.put("arg", str);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        this.h = 0;
        this.e = null;
        this.f = null;
        this.g = null;
    }
}
