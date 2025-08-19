package X;

import org.json.JSONObject;

/* renamed from: X.11NE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NE {
    public static final JSONObject LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject("download_info");
        }
        return null;
    }

    public static final JSONObject LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectLIZIZ;
        if (jSONObject != null && (jSONObjectLIZIZ = LIZIZ(jSONObject)) != null) {
            return jSONObjectLIZIZ.optJSONObject("ad_info");
        }
        return null;
    }
}
