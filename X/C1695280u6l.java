package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695280u6l extends AbstractC1695230u6g {
    public final C1695330u6q LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final String description() {
        return "iap";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        C1695350u6s c1695350u6s;
        C1695330u6q c1695330u6q = this.LIZIZ;
        if (c1695330u6q != null && (c1695350u6s = c1695330u6q.LJIJJLI) != null && c1695350u6s.LIZ) {
            return "success";
        }
        return "lock";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        if (Intrinsics.areEqual(LIZ(), "lock")) {
            return "lock";
        }
        return LJ(this.LIZIZ);
    }

    public C1695280u6l(C1695330u6q c1695330u6q, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = c1695330u6q;
    }
}
