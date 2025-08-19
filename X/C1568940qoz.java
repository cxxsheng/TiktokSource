package X;

import org.json.JSONObject;

/* renamed from: X.0qoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568940qoz implements C11UZ {
    public final InterfaceC537170KvI LIZ;

    @Override // X.C11UZ
    public final void onFailed() {
        InterfaceC537170KvI interfaceC537170KvI = this.LIZ;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onFailed(0, "empty");
        }
    }

    @Override // X.C11UZ
    public final void onSuccess() {
        InterfaceC537170KvI interfaceC537170KvI = this.LIZ;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onSuccess(null);
        }
    }

    public C1568940qoz(InterfaceC537170KvI interfaceC537170KvI) {
        this.LIZ = interfaceC537170KvI;
    }

    @Override // X.C11UZ
    public final void onRawSuccess(JSONObject jSONObject) {
        InterfaceC537170KvI interfaceC537170KvI = this.LIZ;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }
}
