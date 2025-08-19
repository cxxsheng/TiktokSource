package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I5N, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5N extends C0I4R {
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;

    @Override // X.C0I4R
    public final String LIZ() {
        return "mobile_get_sign_event";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZJ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long j = this.LJFF - this.LJ;
        if (j < 0) {
            j = -1;
        }
        jSONObject.put("duration", j);
        jSONObject.put("result", this.LIZIZ);
        jSONObject.put("errorMsg", this.LIZJ);
        jSONObject.put("data", this.LIZLLL);
        jSONObject.put("cdid", this.LJI);
        return jSONObject;
    }
}
