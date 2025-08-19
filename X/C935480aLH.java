package X;

import org.json.JSONObject;

/* renamed from: X.0aLH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935480aLH implements InterfaceC1288380jWT, InterfaceC1288390jWU {
    public final InterfaceC935650aLY LIZ;

    public C935480aLH(InterfaceC935650aLY interfaceC935650aLY) {
        this.LIZ = interfaceC935650aLY;
    }

    @Override // X.InterfaceC1288380jWT
    public final void LIZ(double d, JSONObject jSONObject) {
        InterfaceC935650aLY interfaceC935650aLY = this.LIZ;
        if (interfaceC935650aLY != null) {
            interfaceC935650aLY.LIZIZ(d, jSONObject);
        }
    }

    @Override // X.InterfaceC1288390jWU
    public final void LIZIZ(int i, long j, long j2) {
        InterfaceC935650aLY interfaceC935650aLY = this.LIZ;
        if (interfaceC935650aLY != null) {
            interfaceC935650aLY.LIZ(i, j, j2);
        }
    }
}
