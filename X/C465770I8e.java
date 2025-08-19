package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465770I8e extends AbstractC453210HjA {
    public final C466050I9g LJ;
    public final C0IBU LJFF;

    @Override // X.AbstractC453210HjA
    public final void LIZIZ(JSONObject jSONObject) {
        jSONObject.remove("carrier");
        jSONObject.remove("mcc_mnc");
        jSONObject.remove("clientudid");
        jSONObject.remove("openudid");
    }

    @Override // X.AbstractC453210HjA
    public final boolean LIZ(JSONObject jSONObject) throws JSONException {
        C440250H8a.LJIIIIZZ("carrier", C453410HjU.LIZJ(this.LJ), jSONObject);
        C440250H8a.LJIIIIZZ("mcc_mnc", this.LJ.LJJIZ.LIZ.LJJJ.getNetworkOperator(), jSONObject);
        C0I99 c0i99 = (C0I99) C465940I8v.LIZ(C0I99.class, String.valueOf(this.LJ.LIZ));
        C440250H8a.LJIIIIZZ("clientudid", c0i99.LIZJ(), jSONObject);
        if (!this.LJFF.a) {
            C440250H8a.LJIIIIZZ("openudid", c0i99.getOpenUdid(), jSONObject);
            return true;
        }
        return true;
    }

    public C465770I8e(C0IBU c0ibu, C466050I9g c466050I9g) {
        super(false, true);
        this.LJ = c466050I9g;
        this.LJFF = c0ibu;
    }
}
