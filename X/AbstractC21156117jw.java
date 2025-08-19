package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21156117jw {
    public InterfaceC21156717k2 LIZ;

    public abstract long LIZIZ();

    public abstract String LIZLLL();

    public abstract int LJ();

    public abstract String LJFF();

    public abstract long LJI();

    public abstract int LJII();

    public final InterfaceC21156717k2 LIZJ() {
        InterfaceC21156717k2 interfaceC21156717k2 = this.LIZ;
        if (interfaceC21156717k2 == null) {
            return C21165017lN.LIZIZ;
        }
        return interfaceC21156717k2;
    }

    public final int LJIIIIZZ() {
        return LJ() + LJII();
    }

    public final void LIZ(InterfaceC21156717k2 dealSet) {
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        if (this.LIZ == null) {
            this.LIZ = dealSet;
        } else {
            "DealSet is already set.".toString();
            throw new IllegalStateException("DealSet is already set.");
        }
    }
}
