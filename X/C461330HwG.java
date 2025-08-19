package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461330HwG {
    public static JSONObject LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        C461510HwY.LIZIZ("TokenCheckUtils", "checkAppSettingsConfig() on call;");
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject == null) {
                jSONObject2.put("app_settings_config_is_empty", true);
                jSONObject2.put("enable_apply_token", false);
                jSONObject2.put("enable_refresh_act_id", false);
                return jSONObject2;
            }
            jSONObject2.put("app_settings_config_is_empty", false);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("luckyunion_account_sdk")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("passport_data")) != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("enable_apply_token", false);
                boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("enable_refresh_act_id", false);
                jSONObject2.put("enable_apply_token", zOptBoolean);
                jSONObject2.put("enable_refresh_act_id", zOptBoolean2);
                return jSONObject2;
            }
            jSONObject2.put("enable_apply_token", false);
            jSONObject2.put("enable_refresh_act_id", false);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.ut.TokenCheckUtils", "checkAppSettingsConfig", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenCheckUtils", th.getLocalizedMessage());
            return jSONObject2;
        }
    }
}
