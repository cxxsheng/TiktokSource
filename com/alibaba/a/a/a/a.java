package com.alibaba.a.a.a;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class a extends d {
    public int a;
    public int b;
    public Map<String, String> c;
    public Map<String, Integer> d;

    public synchronized void a() {
        this.a++;
    }

    public synchronized void a(String str, String str2) {
        Map<String, Integer> map;
        int iValueOf;
        if (com.alibaba.a.a.f.b.b(str)) {
            return;
        }
        if (this.c == null) {
            this.c = new HashMap();
        }
        if (this.d == null) {
            this.d = new HashMap();
        }
        if (com.alibaba.a.a.f.b.a(str2)) {
            this.c.put(str, str2.substring(0, str2.length() <= 100 ? str2.length() : 100));
        }
        if (this.d.containsKey(str)) {
            map = this.d;
            iValueOf = Integer.valueOf(map.get(str).intValue() + 1);
        } else {
            map = this.d;
            iValueOf = 1;
        }
        map.put(str, iValueOf);
    }

    public synchronized void b() {
        this.b++;
    }

    @Override // com.alibaba.a.a.a.d
    public synchronized JSONObject c() {
        JSONObject jSONObjectC;
        jSONObjectC = super.c();
        try {
            jSONObjectC.put("successCount", this.a);
            jSONObjectC.put("failCount", this.b);
            if (this.d != null) {
                JSONArray jSONArray = (JSONArray) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.d.class, new Object[0]);
                for (Map.Entry<String, Integer> entry : this.d.entrySet()) {
                    JSONObject jSONObject = (JSONObject) com.alibaba.a.a.c.a.a().a(com.alibaba.a.a.c.e.class, new Object[0]);
                    String key = entry.getKey();
                    jSONObject.put("errorCode", key);
                    jSONObject.put("errorCount", entry.getValue());
                    if (this.c.containsKey(key)) {
                        jSONObject.put("errorMsg", this.c.get(key));
                    }
                    jSONArray.put(jSONObject);
                }
                jSONObjectC.put("errors", jSONArray);
            }
        } catch (Exception unused) {
        }
        return jSONObjectC;
    }

    @Override // com.alibaba.a.a.a.d, com.alibaba.a.a.c.b
    public synchronized void d() {
        super.d();
        this.a = 0;
        this.b = 0;
        Map<String, String> map = this.c;
        if (map != null) {
            map.clear();
        }
        Map<String, Integer> map2 = this.d;
        if (map2 != null) {
            map2.clear();
        }
    }
}
