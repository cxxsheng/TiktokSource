package androidx.compose.runtime.snapshots;

import X.C0FR4;
import X.C0FRD;
import X.C0FRI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;

/* loaded from: classes54.dex */
public final class NestedReadonlySnapshot extends C0FR4 {
    public final C0FR4 LJFF;
    public final Function1<Object, Unit> LJI;

    @Override // X.C0FR4
    public final boolean LJI() {
        return true;
    }

    @Override // X.C0FR4
    public final Function1<Object, Unit> LJIIIIZZ() {
        return null;
    }

    @Override // X.C0FR4
    public final void LJIIL() {
    }

    @Override // X.C0FR4
    public final Function1<Object, Unit> LJFF() {
        return this.LJI;
    }

    @Override // X.C0FR4
    public final void LJIIJ() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR4
    public final void LJIIJJI() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR4
    public final void LIZJ() {
        if (!this.LIZJ) {
            if (this.LIZIZ != this.LJFF.LIZLLL()) {
                LIZ();
            }
            this.LJFF.LJIIJJI();
            super.LIZJ();
        }
    }

    @Override // X.C0FR4
    public final void LJIILIIL(C0FRD c0frd) {
        Function1<SnapshotIdSet, Unit> function1 = SnapshotKt.LIZ;
        "Cannot modify a state object in a read-only snapshot".toString();
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // X.C0FR4
    public final C0FR4 LJIJI(Function1 function1) {
        return new NestedReadonlySnapshot(this.LIZIZ, this.LIZ, function1, this.LJFF);
    }

    public NestedReadonlySnapshot(int i, SnapshotIdSet snapshotIdSet, Function1<Object, Unit> function1, C0FR4 c0fr4) {
        super(i, snapshotIdSet);
        this.LJFF = c0fr4;
        c0fr4.LJIIJ();
        if (function1 != null) {
            Function1<Object, Unit> function1LJFF = c0fr4.LJFF();
            if (function1LJFF != null) {
                function1 = new ALambdaS481S0200000_8(function1, function1LJFF, (Function1<Object, Unit>) 27);
            }
        } else {
            function1 = c0fr4.LJFF();
        }
        this.LJI = function1;
    }
}
