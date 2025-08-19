package com.alibaba.a.b.d;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: com.alibaba.a.b.d.a$a, reason: collision with other inner class name */
    public static class C0013a {
        public static C0013a c = new C0013a();
        public boolean a;
        public String b;

        public boolean a() {
            return "E0102".equalsIgnoreCase(this.b);
        }

        public boolean b() {
            return "E0111".equalsIgnoreCase(this.b) || "E0112".equalsIgnoreCase(this.b);
        }
    }

    public static C0013a a(String str) {
        C0013a c0013a = new C0013a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("success")) {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "success");
                if (!TextUtils.isEmpty(string) && string.equals("success")) {
                    c0013a.a = true;
                }
            }
            if (jSONObject.has("ret")) {
                c0013a.b = JSONObjectProtectorUtils.getString(jSONObject, "ret");
                return c0013a;
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return c0013a;
    }
}
