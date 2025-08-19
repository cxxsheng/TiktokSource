package X;

import org.json.JSONObject;

/* renamed from: X.0pn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529290pn2 {
    public final String LIZ;
    public final String LIZIZ;

    public C1529290pn2(JSONObject jSONObject) {
        String strOptString;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = null;
        }
        this.LIZ = strOptString;
        if (jSONObject != null) {
            jSONObject.optString("development");
            jSONObject.optString("production");
            strOptString2 = jSONObject.optString("module");
        }
        this.LIZIZ = strOptString2;
    }
}
