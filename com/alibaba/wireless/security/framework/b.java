package com.alibaba.wireless.security.framework;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class b {
    public static String b = "version";
    public static String c = "lib_dep_version";
    public static String d = "lib_dep_arch";
    public static String e = "target_plugin";
    public JSONObject a;
    public int g;
    public boolean f = true;
    public boolean h = true;
    public String i = "";
    public boolean j = true;
    public String k = "";

    public b(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public static b a(File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                String strA = com.alibaba.wireless.security.framework.utils.b.a(file);
                if (strA != null && strA.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strA);
                    if ("1.0".equals(JSONObjectProtectorUtils.getString(jSONObject, b))) {
                        return new b(jSONObject);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public String a(String str) {
        try {
            return JSONObjectProtectorUtils.getString(a(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    public JSONObject a() {
        return this.a;
    }

    public int b() throws NumberFormatException {
        int i;
        if (this.f) {
            try {
                i = Integer.parseInt(JSONObjectProtectorUtils.getString(a(), c));
            } catch (Exception unused) {
                i = 0;
            }
            this.g = i;
            this.f = false;
        }
        return this.g;
    }

    public String c() {
        String string;
        if (this.h) {
            try {
                string = JSONObjectProtectorUtils.getString(a(), d);
            } catch (Exception unused) {
                string = "";
            }
            this.i = string;
            this.h = false;
        }
        return this.i;
    }

    public String d() {
        String string;
        if (this.j) {
            try {
                string = JSONObjectProtectorUtils.getString(a(), e);
            } catch (Exception unused) {
                string = "";
            }
            this.k = string;
            this.j = false;
        }
        return this.k;
    }
}
