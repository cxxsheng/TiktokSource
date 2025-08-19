package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548960qIl extends C1GYK {
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;

    public C1548960qIl() {
        super("fetchError");
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LJIIIIZZ(jSONObject, "method", this.LIZIZ);
        C1GVX.LJFF(jSONObject, "error_code", 0);
        C1GVX.LJIIIIZZ(jSONObject, "error_msg", this.LJI);
        C1GVX.LJIIIIZZ(jSONObject, "url", this.LIZJ);
        C1GVX.LJFF(jSONObject, "status_code", this.LIZLLL);
        C1GVX.LJFF(jSONObject, "request_error_code", this.LJ);
        C1GVX.LJIIIIZZ(jSONObject, "request_error_msg", this.LJFF);
        C1GVX.LJFF(jSONObject, "jsb_ret", 0);
        C1GVX.LJFF(jSONObject, "hit_prefetch", 0);
    }
}
