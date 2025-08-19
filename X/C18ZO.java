package X;

import org.json.JSONObject;

/* renamed from: X.18ZO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZO {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public static C18ZO LIZ(JSONObject jSONObject) {
        C18ZO c18zo = new C18ZO();
        if (jSONObject != null) {
            c18zo.LIZ = jSONObject.optString("background_color");
            c18zo.LIZIZ = jSONObject.optInt("position");
            c18zo.LIZJ = jSONObject.optString("text_color");
            c18zo.LIZLLL = jSONObject.optString("text");
        }
        return c18zo;
    }
}
