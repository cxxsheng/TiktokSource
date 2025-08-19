package X;

import org.json.JSONObject;

/* renamed from: X.11Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19534611Ob {
    public static boolean LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info")) != null && jSONObjectOptJSONObject.optJSONObject("ad_info") != null) {
            return true;
        }
        return false;
    }
}
