package com.amap.api.mapcore2d;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class cs {
    public static int a = -1;
    public static String b = "";
    public static da c = null;
    public static String d = "http://apiinit.amap.com/v3/log/init";
    public static String e;

    public static String a() {
        return d;
    }

    public static void a(String str) {
        cq.a(str);
    }

    public static boolean a(byte[] bArr) {
        if (bArr == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(db.a(bArr));
            if (jSONObject.has("status")) {
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "status");
                if (i == 1) {
                    a = 1;
                } else if (i == 0) {
                    a = 0;
                }
            }
            if (jSONObject.has("info")) {
                b = JSONObjectProtectorUtils.getString(jSONObject, "info");
            }
            if (a == 1) {
                return true;
            }
            return false;
        } catch (JSONException e2) {
            dl.a(e2, "Auth", "lData");
            return false;
        } catch (Throwable th) {
            dl.a(th, "Auth", "lData");
            return false;
        }
    }

    public static Map<String, String> a(Context context) {
        HashMap map = new HashMap();
        try {
            map.put("resType", "json");
            map.put("encode", "UTF-8");
            String strA = ct.a();
            map.put("ts", strA);
            map.put("key", cq.f(context));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resType=json&encode=UTF-8&key=");
            sb.append(cq.f(context));
            map.put("scode", ct.a(context, strA, db.d(StringBuilderCache.release(sb))));
            return map;
        } catch (Throwable th) {
            dl.a(th, "Auth", "gParams");
            return map;
        }
    }

    public static synchronized boolean a(Context context, da daVar) {
        return a(context, daVar, false);
    }

    public static boolean a(Context context, da daVar, boolean z) {
        c = daVar;
        boolean zA = true;
        try {
            String strA = a();
            HashMap map = new HashMap();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Accept-Encoding", "gzip");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", c.d());
            map.put("X-INFO", ct.b(context));
            map.put("logversion", "2.1");
            map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", c.b(), c.a()));
            er erVarA = er.a();
            dc dcVar = new dc();
            dcVar.a(cy.a(context));
            dcVar.a(map);
            dcVar.b(a(context));
            dcVar.a(strA);
            zA = a(erVarA.b(dcVar));
            return zA;
        } catch (Throwable th) {
            dl.a(th, "Auth", "getAuth");
            return zA;
        }
    }
}
