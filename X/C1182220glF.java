package X;

import org.json.JSONObject;

/* renamed from: X.0glF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182220glF implements InterfaceC1194430h4w {
    public final /* synthetic */ InterfaceC1182300glN LIZ;

    @Override // X.InterfaceC1194430h4w
    public final void LIZ(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1194430h4w
    public final void onFailed() {
    }

    public C1182220glF(InterfaceC1182300glN interfaceC1182300glN) {
        this.LIZ = interfaceC1182300glN;
    }

    @Override // X.InterfaceC1194430h4w
    public final void onSuccess(JSONObject jSONObject) {
        int iOptInt;
        if (jSONObject != null) {
            InterfaceC1182300glN interfaceC1182300glN = this.LIZ;
            if (jSONObject.optInt("code") == 0 && jSONObject.optInt("loadmore") == 1 && 10 <= (iOptInt = jSONObject.optInt("items")) && iOptInt < 21) {
                interfaceC1182300glN.LIZ(iOptInt, jSONObject.optInt("total_card_num", -1));
            }
        }
    }
}
