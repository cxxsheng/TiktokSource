package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I5P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5P extends C0I4R {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    @Override // X.C0I4R
    public final String LIZ() {
        return "mobile_init_event";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZJ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("operatorName", this.LIZLLL);
        jSONObject.put("networkType", this.LIZJ);
        jSONObject.put("cdid", this.LIZIZ);
        return jSONObject;
    }
}
