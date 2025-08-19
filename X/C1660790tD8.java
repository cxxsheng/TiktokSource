package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660790tD8 implements InterfaceC1662160tFL {
    public final Object LIZ;
    public final InterfaceC20076613aD LIZIZ;
    public final C1656850t6m LIZJ;

    @Override // X.InterfaceC1662160tFL
    public final InterfaceC20076613aD LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1662160tFL
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1662160tFL
    public final C1656850t6m getVideoConfig() {
        C1656850t6m c1656850t6m = this.LIZJ;
        if (c1656850t6m == null) {
            return new C1656850t6m();
        }
        return c1656850t6m;
    }

    public C1660790tD8(C2226908hE c2226908hE, InterfaceC20076613aD playRequest, C1656850t6m c1656850t6m) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        this.LIZ = c2226908hE;
        this.LIZIZ = playRequest;
        this.LIZJ = c1656850t6m;
    }
}
