package X;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454780Hlh extends AbstractC453210HjA {
    public final C466050I9g LJ;

    public C454780Hlh(C466050I9g c466050I9g) {
        super(true, true);
        this.LJ = c466050I9g;
    }

    @Override // X.AbstractC453210HjA
    public final void LIZIZ(JSONObject jSONObject) {
        jSONObject.remove("cdid");
    }

    @Override // X.AbstractC453210HjA
    public final boolean LIZ(JSONObject jSONObject) throws JSONException {
        String strLIZIZ = C454740Hld.LIZIZ(this.LJ);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            jSONObject.put("cdid", strLIZIZ);
            return true;
        }
        return false;
    }
}
