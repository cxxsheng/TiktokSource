package X;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FR7, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FR7 extends C0FR5 {
    public final C0FR5 LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;

    @Override // X.C0FR5, X.C0FR4
    public final void LJIIJ() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIIJJI() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIIL() {
        LJJIIJZLJL().LJIIL();
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LIZJ() {
        C0FR5 c0fr5;
        this.LIZJ = true;
        if (this.LJIIZILJ && (c0fr5 = this.LJIILL) != null) {
            c0fr5.LIZJ();
        }
    }

    @Override // X.C0FR4
    public final int LIZLLL() {
        return LJJIIJZLJL().LIZLLL();
    }

    @Override // X.C0FR4
    public final SnapshotIdSet LJ() {
        return LJJIIJZLJL().LJ();
    }

    @Override // X.C0FR5, X.C0FR4
    public final boolean LJI() {
        return LJJIIJZLJL().LJI();
    }

    @Override // X.C0FR5, X.C0FR4
    public final int LJII() {
        return LJJIIJZLJL().LJII();
    }

    @Override // X.C0FR5
    public final C0FRE LJIJJLI() {
        return LJJIIJZLJL().LJIJJLI();
    }

    @Override // X.C0FR5
    public final IdentityArraySet<C0FRD> LJIL() {
        return LJJIIJZLJL().LJIL();
    }

    public final C0FR5 LJJIIJZLJL() {
        C0FR5 c0fr5 = this.LJIILL;
        if (c0fr5 == null) {
            return SnapshotKt.LJIIIZ.get();
        }
        return c0fr5;
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIILIIL(C0FRD c0frd) {
        LJJIIJZLJL().LJIILIIL(c0frd);
    }

    @Override // X.C0FR4
    public final void LJIILLIIL(int i) {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR4
    public final void LJIIZILJ(SnapshotIdSet snapshotIdSet) {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIJ(int i) {
        LJJIIJZLJL().LJIJ(i);
    }

    @Override // X.C0FR5
    public final void LJJII(IdentityArraySet<C0FRD> identityArraySet) {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5, X.C0FR4
    public final C0FR4 LJIJI(Function1<Object, Unit> function1) {
        Function1<Object, Unit> function1LJI = SnapshotKt.LJI(function1, this.LJFF, true);
        if (!this.LJIILLIIL) {
            return SnapshotKt.LIZLLL(LJJIIJZLJL().LJIJI(null), function1LJI, true);
        }
        return LJJIIJZLJL().LJIJI(function1LJI);
    }

    @Override // X.C0FR5
    public final C0FR5 LJJIII(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        Function1<Object, Unit> function1LJI = SnapshotKt.LJI(function1, this.LJFF, true);
        Function1<Object, Unit> function1LJII = SnapshotKt.LJII(function12, this.LJI);
        if (!this.LJIILLIIL) {
            return new C0FR7(LJJIIJZLJL().LJJIII(null, function1LJII), function1LJI, function1LJII, false, true);
        }
        return LJJIIJZLJL().LJJIII(function1LJI, function1LJII);
    }

    public C0FR7(C0FR5 c0fr5, Function1<Object, Unit> function1, Function1<Object, Unit> function12, boolean z, boolean z2) {
        Function1<Object, Unit> function13;
        Function1<Object, Unit> function14;
        super(0, SnapshotIdSet.e, SnapshotKt.LJI(function1, (c0fr5 == null || (function14 = c0fr5.LJFF) == null) ? SnapshotKt.LJIIIZ.get().LJFF : function14, z), SnapshotKt.LJII(function12, (c0fr5 == null || (function13 = c0fr5.LJI) == null) ? SnapshotKt.LJIIIZ.get().LJI : function13));
        this.LJIILL = c0fr5;
        this.LJIILLIIL = z;
        this.LJIIZILJ = z2;
    }
}
