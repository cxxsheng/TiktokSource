package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0VZH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZH {
    public static JSONObject LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZ() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZIZ = C0VRX.LIZIZ();
        if (jSONObjectLIZIZ != null) {
            jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("xtoken_safe_use_config");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (LIZ != jSONObjectOptJSONObject) {
            LIZ = jSONObjectOptJSONObject;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settings=");
            sb.append(LIZ);
            C0VYC.LIZ("TokenUseSettingsManager", StringBuilderCache.release(sb));
            JSONObject jSONObject = LIZ;
            if (jSONObject != null) {
                LIZIZ = jSONObject.optBoolean("enable_http_forbid", false);
                LIZJ = LIZ.optBoolean("enable_http_request_track", false);
            } else {
                LIZIZ = false;
                LIZJ = false;
            }
        }
    }
}
