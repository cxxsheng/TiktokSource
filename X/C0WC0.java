package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WC0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WC0 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final C0WBV LIZLLL;

    public final void LIZ(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONObjectProtectorUtils.getInt(jSONObject, "JSSDK");
        this.LIZ = JSONObjectProtectorUtils.getString(jSONObject, "func");
        this.LIZIZ = JSONObjectProtectorUtils.getString(jSONObject, "params");
        JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
        this.LIZJ = JSONObjectProtectorUtils.getString(jSONObject, "__callback_id");
    }

    public C0WC0(C0WBV c0wbv, String str) {
        this.LIZLLL = c0wbv;
        try {
            LIZ(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.JsCallParser", "<i", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public final void LIZLLL(int i, JSONObject jSONObject) {
        C0WBV c0wbv = this.LIZLLL;
        if (c0wbv == null) {
            return;
        }
        try {
            c0wbv.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZJ(i, jSONObject, this)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.JsCallParser", "response", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static JSONObject LIZJ(int i, JSONObject jSONObject, C0WC0 c0wc0) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", i);
        jSONObject2.put("func", c0wc0.LIZ);
        jSONObject2.put("__msg_type", "callback");
        Object obj = jSONObject;
        if (jSONObject == null) {
            obj = "{}";
        }
        jSONObject2.put("data", obj);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("__params", jSONObject2);
        jSONObject3.put("__callback_id", c0wc0.LIZJ);
        return jSONObject3;
    }

    public static String LIZIZ(String str, JSONObject jSONObject, String str2) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("func", str);
            jSONObject2.put("__msg_type", "call");
            jSONObject2.put("data", jSONObject);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("__params", jSONObject2);
            jSONObject3.put("__callback_id", str2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.JsCallParser", "parseNativeCallJs", "org/json/JSONException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
            return null;
        }
    }
}
