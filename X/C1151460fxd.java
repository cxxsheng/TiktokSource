package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151460fxd implements InterfaceC1161750gEE {
    public final /* synthetic */ JSONObject LIZ;

    @Override // X.InterfaceC1161750gEE
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1161750gEE
    public final void LIZIZ(int i) {
    }

    public C1151460fxd(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void LIZJ(int i, JSONObject jSONObject) throws JSONException {
        this.LIZ.putOpt("contacts", jSONObject);
        this.LIZ.putOpt("status", Integer.valueOf(i));
    }
}
