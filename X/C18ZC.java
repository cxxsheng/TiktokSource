package X;

import org.json.JSONObject;

/* renamed from: X.18ZC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZC {
    public String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    public static C18ZC LIZ(JSONObject jSONObject) {
        C18ZC c18zc = new C18ZC();
        if (jSONObject != null) {
            c18zc.LIZ = jSONObject.optString("countdown_unit", "");
            c18zc.LIZIZ = jSONObject.optInt("height_extra_size");
            c18zc.LIZJ = jSONObject.optInt("width_extra_size");
            c18zc.LJFF = jSONObject.optString("text_color");
            c18zc.LJI = jSONObject.optString("background_color");
            c18zc.LJII = jSONObject.optString("text");
            boolean z = true;
            if (jSONObject.optInt("countdown_enable", 0) != 1) {
                z = false;
            }
            c18zc.LJIIIIZZ = z;
            c18zc.LJIIIZ = jSONObject.optInt("show_skip_seconds", 0);
            jSONObject.optString("border_color", "");
            Math.max(jSONObject.optDouble("border_width", 0.5d), 0.0d);
            c18zc.LJIIJ = jSONObject.optInt("skip_action", 0);
            c18zc.LIZLLL = jSONObject.optInt("fake_click_width_size", 0);
            c18zc.LJ = jSONObject.optInt("fake_click_height_size", 0);
        }
        return c18zc;
    }
}
