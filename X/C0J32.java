package X;

import org.json.JSONObject;

/* renamed from: X.0J32, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J32 {
    public static boolean LIZ() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mg_ad_fallback");
        if (jSONObjectLIZIZ == null || jSONObjectLIZIZ.optInt("banner_ad_fallback", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mg_ad_fallback");
        if (jSONObjectLIZIZ == null || jSONObjectLIZIZ.optInt("interstitial_ad_fallback", 0) != 1) {
            return false;
        }
        return true;
    }
}
