package X;

import org.json.JSONObject;

/* renamed from: X.0ZUQ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUQ implements InterfaceC904650ZUe {
    public static volatile C0ZUQ a;

    public static InterfaceC904650ZUe LIZIZ() {
        if (a == null) {
            synchronized (C939470aRi.class) {
                if (a == null) {
                    a = new C0ZUQ();
                }
            }
        }
        return a;
    }

    @Override // X.InterfaceC904650ZUe
    public final void monitorStatus(String str, int i, JSONObject jSONObject) {
        if (C912940Zkv.LIZJ() != null) {
            C912940Zkv.LIZJ().monitorStatus(str, 1, jSONObject);
        }
    }
}
