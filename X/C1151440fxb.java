package X;

import org.json.JSONObject;

/* renamed from: X.0fxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151440fxb implements InterfaceC1161750gEE {
    public final /* synthetic */ C1151110fx4 LIZ;

    @Override // X.InterfaceC1161750gEE
    public final void LIZIZ(int i) {
    }

    public C1151440fxb(C1151110fx4 c1151110fx4) {
        this.LIZ = c1151110fx4;
    }

    @Override // X.InterfaceC1161750gEE
    public final void LIZ(int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        this.LIZ.LIZ(1, jSONObject, "success");
    }
}
