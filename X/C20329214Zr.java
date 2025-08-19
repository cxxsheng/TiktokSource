package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20329214Zr implements InterfaceC20328814Zn {
    public static final C20328914Zo LIZ = new C14T7<InterfaceC20328814Zn>() { // from class: X.14Zo
        @Override // X.C14T7
        public final InterfaceC20328814Zn LIZ(Object[] objArr) {
            return new C20329214Zr();
        }
    };

    public static InterfaceC20328814Zn LIZJ() {
        return LIZ.LIZIZ(new Object[0]);
    }

    @Override // X.InterfaceC20328814Zn
    public final void LIZ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1756960viF.LIZ(z ? 1 : 0, "login", jSONObject);
        C20331914aI.LIZ("sync_account_status", jSONObject, null, null);
    }

    @Override // X.InterfaceC20328814Zn
    public final void ensureNotReachHere(Throwable th, String str) {
        C20331914aI.LIZLLL(th, str);
    }

    @Override // X.InterfaceC20328814Zn
    public final void LIZIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1756960viF.LIZJ("config", str, jSONObject);
        C1756960viF.LIZJ("error", str2, jSONObject);
        C20331914aI.LIZ("sync_config", jSONObject, null, null);
    }
}
