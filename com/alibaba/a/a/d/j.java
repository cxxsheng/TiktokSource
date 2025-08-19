package com.alibaba.a.a.d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class j {
    public static final String a = null;
    public static j c;
    public Map<com.alibaba.a.a.a.f, g> b = new HashMap();
    public int d;
    public String e;

    public j() {
        Map<com.alibaba.a.a.a.f, g> map;
        g gVar;
        for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
            if (fVar == com.alibaba.a.a.a.f.ALARM) {
                map = this.b;
                gVar = new f(fVar, fVar.g());
            } else {
                map = this.b;
                gVar = new g(fVar, fVar.g());
            }
            map.put(fVar, gVar);
        }
    }

    public static j a() {
        if (c == null) {
            synchronized (j.class) {
                if (c == null) {
                    c = new j();
                }
            }
        }
        return c;
    }

    public static boolean a(com.alibaba.a.a.a.f fVar, String str, String str2) {
        return a().b(fVar, str, str2, (Map<String, String>) null);
    }

    public static boolean a(com.alibaba.a.a.a.f fVar, String str, String str2, Map<String, String> map) {
        return a().b(fVar, str, str2, map);
    }

    public static boolean a(String str, String str2, Boolean bool, Map<String, String> map) {
        return a().b(str, str2, bool, map);
    }

    public void a(Context context) {
        b();
    }

    public void a(com.alibaba.a.a.a.f fVar, int i) {
        g gVar = this.b.get(fVar);
        if (gVar != null) {
            gVar.b(i);
        }
    }

    public void a(String str) {
        String str2;
        com.alibaba.a.b.d.i.a("SampleRules", "config:", str);
        synchronized (this) {
            if (com.alibaba.a.a.f.b.b(str) || ((str2 = this.e) != null && str2.equals(str))) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                for (com.alibaba.a.a.a.f fVar : com.alibaba.a.a.a.f.values()) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(fVar.toString());
                    g gVar = this.b.get(fVar);
                    if (jSONObjectOptJSONObject != null && gVar != null) {
                        com.alibaba.a.b.d.i.a(a, fVar, jSONObjectOptJSONObject);
                        gVar.b(jSONObjectOptJSONObject);
                    }
                }
                this.e = str;
            } catch (Throwable unused) {
            }
        }
    }

    public void b() {
        this.d = new Random(System.currentTimeMillis()).nextInt(10000);
    }

    public boolean b(com.alibaba.a.a.a.f fVar, String str, String str2, Map<String, String> map) {
        g gVar = this.b.get(fVar);
        if (gVar != null) {
            return gVar.a(this.d, str, str2, map);
        }
        return false;
    }

    public boolean b(String str, String str2, Boolean bool, Map<String, String> map) {
        g gVar = this.b.get(com.alibaba.a.a.a.f.ALARM);
        if (gVar == null || !(gVar instanceof f)) {
            return false;
        }
        return ((f) gVar).a(this.d, str, str2, bool, map);
    }
}
