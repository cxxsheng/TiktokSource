package X;

import com.bytedance.bpea.basics.Cert;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1242420iKL implements InterfaceC1244040iMx {
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;

    public abstract String LIZLLL(Cert cert);

    @Override // X.InterfaceC1244040iMx
    public final String LIZ(Cert cert) {
        String strLIZLLL = LIZLLL(cert);
        JSONObject jSONObject = this.LIZ;
        if (jSONObject != null) {
            return jSONObject.optString(strLIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC1244040iMx
    public final JSONArray LIZIZ(String str) {
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    @Override // X.InterfaceC1244040iMx
    public final String LIZJ(String str) {
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            return jSONObject.optString(str);
        }
        return null;
    }
}
