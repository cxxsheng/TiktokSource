package X;

import org.json.JSONObject;

/* renamed from: X.0gU3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171560gU3 {
    public static JSONObject LIZ;

    public static String LIZ() {
        String strOptString;
        JSONObject jSONObject = LIZ;
        if (jSONObject == null || (strOptString = jSONObject.optString("pitaya_upload_info", "")) == null) {
            return "";
        }
        return strOptString;
    }
}
