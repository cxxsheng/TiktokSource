package X;

import org.json.JSONObject;

/* renamed from: X.0pn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529300pn3 {
    public final String LIZ;

    public C1529300pn3(JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            jSONObject.optString("development");
            jSONObject.optString("production");
            strOptString = jSONObject.optString("module");
        } else {
            strOptString = null;
        }
        this.LIZ = strOptString;
    }
}
