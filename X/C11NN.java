package X;

import org.json.JSONObject;

/* renamed from: X.11NN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NN {
    public static boolean LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info")) != null && jSONObjectOptJSONObject.optJSONObject("ad_info") != null) {
            return true;
        }
        return false;
    }
}
