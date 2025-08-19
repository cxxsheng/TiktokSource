package com.alipay.sdk.m.p;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.o.a;
import com.alipay.sdk.m.u.m;
import com.alipay.sdk.m.u.n;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public abstract class e {
    public boolean a = true;
    public boolean b = true;

    public abstract JSONObject a();

    public String b() {
        return "4.9.0";
    }

    public abstract boolean c();

    public static JSONObject a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    public String a(com.alipay.sdk.m.s.a aVar, HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("params", jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static boolean a(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String strOptString = JSONObjectProtectorUtils.getJSONObject(jSONObject, "params").optString("public_key", null);
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            com.alipay.sdk.m.m.b.a(strOptString);
            z = true;
            return true;
        } catch (JSONException e) {
            com.alipay.sdk.m.u.e.a(e);
            return z;
        }
    }

    public static boolean a(a.b bVar) {
        return Boolean.valueOf(a(bVar, "msp-gzip")).booleanValue();
    }

    public String a(com.alipay.sdk.m.s.a aVar) {
        HashMap<String, String> map = new HashMap<>();
        map.put("device", Build.MODEL);
        map.put("namespace", "com.alipay.mobilecashier");
        map.put("api_name", "com.alipay.mcpay");
        map.put("api_version", b());
        return a(aVar, map, new HashMap<>());
    }

    public b a(com.alipay.sdk.m.s.a aVar, Context context) {
        return a(aVar, context, "");
    }

    public static String a(a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list);
    }

    public Map<String, String> a(boolean z, String str) {
        HashMap map = new HashMap();
        map.put("msp-gzip", String.valueOf(z));
        map.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
        map.put("content-type", "application/octet-stream");
        map.put("Version", "2.0");
        map.put("AppId", "TAOBAO");
        map.put("Msp-Param", a.a(str));
        map.put("des-mode", "CBC");
        return map;
    }

    public b a(com.alipay.sdk.m.s.a aVar, Context context, String str) {
        return a(aVar, context, str, m.b(context));
    }

    public String a(com.alipay.sdk.m.s.a aVar, String str, JSONObject jSONObject) throws JSONException {
        com.alipay.sdk.m.s.b bVarD = com.alipay.sdk.m.s.b.d();
        com.alipay.sdk.m.t.a aVarA = com.alipay.sdk.m.t.a.a(bVarD.b());
        JSONObject jSONObjectA = com.alipay.sdk.m.u.d.a(new JSONObject(), jSONObject);
        try {
            jSONObjectA.put("external_info", str);
            jSONObjectA.put("tid", aVarA.d());
            jSONObjectA.put("user_agent", bVarD.a().a(aVar, aVarA, c()));
            jSONObjectA.put("has_alipay", n.a(aVar, bVarD.b(), com.alipay.sdk.m.j.a.d, false));
            jSONObjectA.put("has_msp_app", n.h(bVarD.b()));
            jSONObjectA.put("app_key", "2014052600006128");
            jSONObjectA.put("utdid", bVarD.c());
            jSONObjectA.put("new_client_key", aVarA.c());
            jSONObjectA.put("pa", com.alipay.sdk.m.m.b.b(bVarD.b()));
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "BodyErr", th);
            com.alipay.sdk.m.u.e.a(th);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectA);
    }

    public b a(com.alipay.sdk.m.s.a aVar, Context context, String str, String str2) {
        return a(aVar, context, str, str2, true);
    }

    public b a(com.alipay.sdk.m.s.a aVar, Context context, String str, String str2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Packet: ");
        sb.append(str2);
        com.alipay.sdk.m.u.e.b("mspl", StringBuilderCache.release(sb));
        c cVar = new c(this.b);
        b bVar = new b(a(aVar), a(aVar, str, a()));
        Map<String, String> mapA = a(false, str);
        d dVarA = cVar.a(bVar, this.a, mapA.get("iSr"));
        a.b bVarA = com.alipay.sdk.m.o.a.a(context, new a.C0028a(str2, a(dVarA.b(), str), dVarA.a()));
        if (bVarA != null) {
            b bVarA2 = cVar.a(new d(a(bVarA), bVarA.c), mapA.get("iSr"));
            if (bVarA2 != null && a(bVarA2.b()) && z) {
                return a(aVar, context, str, str2, false);
            }
            return bVarA2;
        }
        throw new RuntimeException("Response is null.");
    }
}
