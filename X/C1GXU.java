package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXU extends C1GYK {
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;
    public double LJ;
    public double LJFF;
    public double LJI;
    public double LJII;
    public double LJIIIIZZ;
    public double LJIIIZ;
    public double LJIIJ;
    public C2338201GXv LJIIJJI;
    public JSONObject LJIIL;
    public int LJIILIIL;
    public final long LJIILJJIL;

    public C1GXU() {
        super("performance");
        this.LJIILJJIL = System.currentTimeMillis();
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LIZ(jSONObject, this.LJIIL);
        C1GVX.LJII(jSONObject, "fp", Double.valueOf(this.LIZIZ));
        C1GVX.LJII(jSONObject, "fmp", Double.valueOf(this.LIZJ));
        C1GVX.LJII(jSONObject, "tti", Double.valueOf(this.LIZLLL));
        C1GVX.LJII(jSONObject, "Layout", Double.valueOf(this.LJ));
        C1GVX.LJII(jSONObject, "render_page", Double.valueOf(this.LJIIJ));
        C1GVX.LJII(jSONObject, "Diff_root_create", Double.valueOf(this.LJFF));
        C1GVX.LJII(jSONObject, "Diff_same_root", Double.valueOf(this.LJI));
        C1GVX.LJII(jSONObject, "tasm_binary_decode", Double.valueOf(this.LJIIIIZZ));
        C1GVX.LJII(jSONObject, "tasm_end_decode_finish_load_template", Double.valueOf(this.LJII));
        C1GVX.LJII(jSONObject, "tasm_finish_load_template", Double.valueOf(this.LJIIIZ));
        C1GVX.LJFF(jSONObject, "state", this.LJIILIIL);
        C1GVX.LJI(jSONObject, "report_ts", this.LJIILJJIL);
        C2338201GXv c2338201GXv = this.LJIIJJI;
        if (c2338201GXv != null) {
            c2338201GXv.LIZ(jSONObject);
        }
    }
}
