package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303641EzX {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        C02ZI c02zi = C02ZI.LIZ;
        int i = 0;
        JSONObject[] jSONObjectArr = {this.LIZ, this.LIZIZ};
        c02zi.getClass();
        JSONObject jSONObject = new JSONObject();
        do {
            JSONObject jSONObject2 = jSONObjectArr[i];
            if (jSONObject2 != null) {
                C02ZI.LIZ.getClass();
                C02ZI.LIZ(jSONObject2, jSONObject);
            }
            i++;
        } while (i < 2);
        return jSONObject;
    }

    public C2303641EzX(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
    }

    public final void LIZIZ(Object obj, String str) throws JSONException {
        this.LIZIZ.putOpt(str, obj);
    }
}
