package X;

import org.json.JSONObject;

/* renamed from: X.0jKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281150jKo {
    public String LIZ;
    public JSONObject LIZIZ;

    public final JSONObject LIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject(this.LIZ);
        }
        return this.LIZIZ;
    }

    public C1281150jKo(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
