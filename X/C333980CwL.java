package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333980CwL {
    public static boolean LIZ;

    public static void LIZIZ(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        C0D0X.LIZJ("pre_check", "failed", errorMessage, true, null);
    }

    public static void LIZ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("full_mode", z);
        C0D0X.LIZJ("page_create", "start", null, false, jSONObject);
    }

    public static void LIZJ(int i, String errorMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("statusCode", i);
        C0D0X.LIZJ("request", "failed", errorMessage, true, jSONObject);
    }
}
