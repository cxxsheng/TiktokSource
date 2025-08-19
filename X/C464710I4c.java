package X;

import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464710I4c extends C0I4R {
    public long LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    @Override // X.C0I4R
    public final String LIZ() {
        return "uaid_monitor";
    }

    public final void LJ() {
        this.LJIIJ = System.currentTimeMillis();
    }

    public final void LJFF() {
        this.LIZJ = System.currentTimeMillis();
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long j = this.LJIIJ - this.LJIIIZ;
        long j2 = this.LJIIIIZZ - this.LJII;
        long j3 = this.LIZJ - this.LIZIZ;
        long jAbs = Math.abs(j);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (jAbs >= timeUnit.toMillis(30L)) {
            j = 0;
        }
        if (Math.abs(j2) >= timeUnit.toMillis(30L)) {
            j2 = 0;
        }
        if (Math.abs(j3) >= timeUnit.toMillis(30L)) {
            j3 = 0;
        }
        jSONObject.put("result_get_token", this.LJIIJJI);
        jSONObject.put("result_report_server", this.LJIIL);
        jSONObject.put("error_get_token", this.LJFF);
        jSONObject.put("error_report_server", this.LJI);
        jSONObject.put("duration", j3);
        jSONObject.put("duration_get_token", j2);
        jSONObject.put("duration_report_server", j);
        jSONObject.put("is_freq_controlled", this.LJIILIIL);
        jSONObject.put("network_type", this.LJ);
        jSONObject.put("carrier", this.LIZLLL);
        jSONObject.put("slot_id", C444830HPq.LIZ());
        return jSONObject;
    }
}
