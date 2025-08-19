package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXT extends C1GYK {
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIIZZ;

    public C1GXT() {
        super("blank");
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LJII(jSONObject, "effective_percentage", Float.valueOf(this.LIZIZ));
        C1GVX.LJFF(jSONObject, "view_height", this.LIZJ);
        C1GVX.LJFF(jSONObject, "view_width", this.LIZLLL);
        C1GVX.LJFF(jSONObject, "view_alpha", this.LJII);
        C1GVX.LJFF(jSONObject, "element_count", this.LJIIIIZZ);
        C1GVX.LJI(jSONObject, "collect_time", this.LJFF);
        C1GVX.LJI(jSONObject, "calculate_time", this.LJI);
        C1GVX.LJI(jSONObject, "cost_time", this.LJ);
        C1GVX.LJFF(jSONObject, "detect_type", 0);
    }
}
