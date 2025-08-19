package X;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0V2N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V2N {
    public static void LIZ(C0V2X c0v2x, JSONObject jSONObject) {
        if (jSONObject.has("error_code")) {
            c0v2x.LIZ = jSONObject.optInt("error_code", c0v2x.LIZ);
        } else if (jSONObject.has("code")) {
            c0v2x.LIZ = jSONObject.optInt("code", c0v2x.LIZ);
        }
        c0v2x.LIZIZ = jSONObject.optString(MiPushMessage.KEY_DESC);
        if (c0v2x.LIZ == 1075) {
            jSONObject.optLong("apply_time");
            c0v2x.getClass();
            jSONObject.optString("avatar_url");
            c0v2x.getClass();
            jSONObject.optString("nick_name");
            c0v2x.getClass();
            jSONObject.optString("token");
            c0v2x.getClass();
            jSONObject.optLong("cancel_time");
            c0v2x.getClass();
        }
    }

    public static void LIZJ(C0V1A c0v1a, JSONObject jSONObject) {
        if (jSONObject.has("error_code")) {
            c0v1a.LIZ = jSONObject.optInt("error_code", c0v1a.LIZ);
        } else if (jSONObject.has("code")) {
            c0v1a.LIZ = jSONObject.optInt("code", c0v1a.LIZ);
        }
        c0v1a.LIZIZ = jSONObject.optString(MiPushMessage.KEY_DESC);
        c0v1a.LIZJ = jSONObject.optString("captcha");
        jSONObject.optString("alert_text");
        if (c0v1a.LIZ == 1001 && (c0v1a instanceof C0VFW)) {
            jSONObject.optString("dialog_tips");
        }
        if (c0v1a.LIZ == 1057 && (c0v1a instanceof C0VFW)) {
            jSONObject.optString("dialog_tips");
            ((C0VFW) c0v1a).LJII = jSONObject.optString("next_url");
        }
        if (c0v1a.LIZ == 1057 && (c0v1a instanceof C794860Uzx)) {
            C794860Uzx c794860Uzx = (C794860Uzx) c0v1a;
            c794860Uzx.LJI = jSONObject.optString("dialog_tips");
            jSONObject.optString("next_url");
            c794860Uzx.getClass();
        }
        if (c0v1a.LIZ == 1075) {
            jSONObject.optLong("apply_time");
            jSONObject.optString("avatar_url");
            jSONObject.optString("nick_name");
            jSONObject.optString("token");
            jSONObject.optLong("cancel_time");
        }
    }

    public static C801200VOh LIZIZ(String str, String str2, String str3, String str4, String str5, Map map) {
        C801200VOh c801200VOh = new C801200VOh();
        if (!TextUtils.isEmpty(str)) {
            c801200VOh.LJ("platform", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            c801200VOh.LJ("access_token", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            c801200VOh.LJ("expires_in", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            c801200VOh.LJ("code", str4);
        }
        if (!TextUtils.isEmpty(null)) {
            c801200VOh.LJ("profile_key", null);
        }
        if (!TextUtils.isEmpty(str5)) {
            c801200VOh.LJ("platform_app_id", str5);
        }
        if (map != null && !map.isEmpty()) {
            for (String str6 : map.keySet()) {
                if (!TextUtils.isEmpty(str6)) {
                    c801200VOh.LJ(str6, (String) map.get(str6));
                }
            }
        }
        return c801200VOh;
    }
}
