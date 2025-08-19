package X;

import org.json.JSONObject;

/* renamed from: X.0INl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469740INl {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;

    public final int LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                return -1;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optInt("sub_id");
        this.LIZIZ = jSONObject.optInt("language_id");
        jSONObject.optString("format");
        this.LIZJ = jSONObject.optString("version");
    }
}
