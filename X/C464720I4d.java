package X;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464720I4d extends C0I4R {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Exception LJIILIIL;
    public boolean LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;

    @Override // X.C0I4R
    public final String LIZ() {
        return "loader_monitor";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        String stackTraceString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_ds0", this.LIZJ);
        jSONObject.put("has_dhr0", this.LIZIZ);
        jSONObject.put("has_dmiid", this.LIZLLL);
        jSONObject.put("has_dxm_device_status", this.LJ);
        jSONObject.put("duration_ds0", this.LJI);
        jSONObject.put("duration_dhr0", this.LJFF);
        jSONObject.put("duration_dmiid", this.LJII);
        jSONObject.put("duration_dxm_device_status", this.LJIIIIZZ);
        jSONObject.put("error_ds0", this.LJIIJ);
        jSONObject.put("error_dhr0", this.LJIIIZ);
        jSONObject.put("error_dmiid", this.LJIIJJI);
        jSONObject.put("error_dxm_device_status", this.LJIIL);
        Exception exc = this.LJIILIIL;
        if (exc != null) {
            stackTraceString = Log.getStackTraceString(exc);
        } else {
            stackTraceString = "";
        }
        jSONObject.put("collect_error", stackTraceString);
        jSONObject.put("duration", this.LJIILLIIL - this.LJIILL);
        jSONObject.put("result", this.LJIILJJIL);
        return jSONObject;
    }
}
