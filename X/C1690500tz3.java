package X;

/* renamed from: X.0tz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690500tz3 implements InterfaceC1690510tz4 {
    @Override // X.InterfaceC1690510tz4
    public final boolean LIZ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return (z || z2 || z3 || z4 || !z5) ? false : true;
    }

    @Override // X.InterfaceC1690510tz4
    public final boolean LIZIZ(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        if (C018U.LIZ && z3) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z && !z2 && !z5 && z4) {
            return true;
        }
        return false;
    }
}
