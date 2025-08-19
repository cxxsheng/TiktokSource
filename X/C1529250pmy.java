package X;

import org.json.JSONObject;

/* renamed from: X.0pmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529250pmy {
    public final String LIZ;

    public C1529250pmy(JSONObject jSONObject) {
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
