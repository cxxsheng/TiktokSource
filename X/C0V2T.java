package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0V2T, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0V2T {
    public static final /* synthetic */ int LIZ = 0;

    public static C810030VjK LIZJ(JSONObject jSONObject, JSONObject jSONObject2) {
        C810030VjK c810030VjK = new C810030VjK(jSONObject, jSONObject2);
        c810030VjK.LIZ();
        return c810030VjK;
    }

    public static void LIZIZ(C0V2U c0v2u, JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("error_code")) {
                c0v2u.LIZ = jSONObject.optInt("error_code", c0v2u.LIZ);
            } else if (jSONObject.has("code")) {
                c0v2u.LIZ = jSONObject.optInt("code", c0v2u.LIZ);
            }
            c0v2u.LIZIZ = jSONObject.optString(MiPushMessage.KEY_DESC);
            String strOptString = jSONObject.optString("name");
            if ("connect_switch".equals(strOptString) || "connect_exist".equals(strOptString)) {
                c0v2u.LJFF = jSONObject.optString(MiPushMessage.KEY_DESC);
                c0v2u.LJI = jSONObject.optString("dialog_tips");
                c0v2u.LJII = jSONObject.optString("auth_token");
            }
            if (c0v2u.LIZ == 1075) {
                jSONObject.optLong("apply_time");
                c0v2u.getClass();
                jSONObject.optString("avatar_url");
                c0v2u.getClass();
                jSONObject.optString("nick_name");
                c0v2u.getClass();
                jSONObject.optString("token");
                c0v2u.getClass();
                jSONObject.optLong("cancel_time");
                c0v2u.getClass();
            }
            if (c0v2u.LIZ == 1041) {
                jSONObject.optString("screen_name");
                jSONObject.optString("avatar_url");
                jSONObject.optString("last_login_time");
                jSONObject.optString("mobile");
                jSONObject.optString("platform_screen_name_current");
                jSONObject.optString("platform_screen_name_conflict");
            }
        }
    }

    public static C795340V1t LIZ(C0V2U c0v2u, boolean z, int i) {
        C795340V1t c795340V1t = new C795340V1t(z, i);
        c795340V1t.error = c0v2u.LIZ;
        c795340V1t.errorMsg = c0v2u.LIZIZ;
        c795340V1t.LIZIZ = c0v2u.LJI;
        c795340V1t.LIZJ = c0v2u.LJII;
        c795340V1t.LIZ = c0v2u.LJ;
        return c795340V1t;
    }
}
