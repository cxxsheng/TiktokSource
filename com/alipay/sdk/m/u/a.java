package com.alipay.sdk.m.u;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.k.a;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class a {
    public static com.alipay.sdk.m.g.a a() {
        try {
            try {
                return com.alipay.sdk.m.h.a.a("NP", System.currentTimeMillis(), new com.alipay.sdk.m.h.c(com.alipay.sdk.m.s.b.d().c()), (short) a.c.a(com.alipay.sdk.m.s.b.d().b()), new com.alipay.sdk.m.h.f());
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return com.alipay.sdk.m.h.a.c();
        }
    }

    public static HashMap<String, String> a(com.alipay.sdk.m.s.a aVar) throws JSONException {
        Context applicationContext;
        String strA;
        String str;
        String str2;
        HashMap<String, String> map = new HashMap<>();
        try {
            com.alipay.sdk.m.g.a aVarA = a();
            JSONObject jSONObject = new JSONObject();
            if (aVar != null) {
                applicationContext = aVar.a();
            } else {
                applicationContext = null;
            }
            if (applicationContext == null) {
                applicationContext = com.alipay.sdk.m.s.b.d().b().getApplicationContext();
            }
            String strA2 = n.a(aVar, applicationContext);
            String strB = com.alipay.sdk.m.w.b.b(aVar, applicationContext);
            String strA3 = "";
            if (aVarA == null) {
                strA = "";
            } else {
                strA = aVarA.a();
            }
            jSONObject.put("ap_q", strA);
            if (aVar == null) {
                str = "";
            } else {
                str = aVar.d;
            }
            jSONObject.put("ap_link_token", str);
            jSONObject.put("u_pd", String.valueOf(n.g()));
            jSONObject.put("u_lk", String.valueOf(n.e(n.b())));
            if (aVar == null) {
                str2 = "_";
            } else {
                str2 = aVar.g;
            }
            jSONObject.put("u_pi", String.valueOf(str2));
            jSONObject.put("u_fu", strA2);
            jSONObject.put("u_oi", strB);
            map.put("ap_req", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            new StringBuilder();
            if (aVarA != null) {
                strA3 = aVarA.a();
            }
            com.alipay.sdk.m.k.a.a(aVar, "biz", "ap_q", O.C(strA3, "|", strA2));
            return map;
        } catch (Exception e) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "APMEx1", e);
            return map;
        }
    }

    public static void a(com.alipay.sdk.m.s.a aVar, HashMap<String, String> map) {
        JSONObject jSONObjectA = com.alipay.sdk.m.m.a.D().a();
        if (map != null && jSONObjectA != null) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "ap_r", jSONObjectA.optString("ap_r"));
            map.putAll(n.a(jSONObjectA));
        }
    }

    public static JSONObject a(com.alipay.sdk.m.s.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("ap_resp");
        try {
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return new JSONObject(strOptString);
        } catch (JSONException e) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "APMEx2", e);
            return null;
        }
    }

    public static void a(com.alipay.sdk.m.s.a aVar, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                jSONObject.putOpt("ap_args", jSONObject2);
            } catch (JSONException e) {
                com.alipay.sdk.m.k.a.a(aVar, "biz", "APMEx2", e);
            }
        }
    }
}
