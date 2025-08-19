package X;

import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FR4, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FR4 {
    public static final /* synthetic */ int LJ = 0;
    public SnapshotIdSet LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;

    public abstract Function1<Object, Unit> LJFF();

    public abstract boolean LJI();

    public int LJII() {
        return 0;
    }

    public abstract Function1<Object, Unit> LJIIIIZZ();

    public abstract void LJIIJ();

    public abstract void LJIIJJI();

    public abstract void LJIIL();

    public abstract void LJIILIIL(C0FRD c0frd);

    public abstract C0FR4 LJIJI(Function1<Object, Unit> function1);

    public int LIZLLL() {
        return this.LIZIZ;
    }

    public SnapshotIdSet LJ() {
        return this.LIZ;
    }

    public final void LIZ() {
        synchronized (SnapshotKt.LIZJ) {
            LIZIZ();
            LJIILJJIL();
        }
    }

    public void LIZIZ() {
        SnapshotKt.LIZLLL = SnapshotKt.LIZLLL.LIZLLL(LIZLLL());
    }

    public final C0FR4 LJIIIZ() {
        C0FOF<C0FR4> c0fof = SnapshotKt.LIZIZ;
        C0FR4 c0fr4LIZ = c0fof.LIZ();
        c0fof.LIZIZ(this);
        return c0fr4LIZ;
    }

    public void LJIILJJIL() {
        int i = this.LIZLLL;
        if (i >= 0) {
            SnapshotKt.LJIJ(i);
            this.LIZLLL = -1;
        }
    }

    public void LIZJ() {
        this.LIZJ = true;
        synchronized (SnapshotKt.LIZJ) {
            int i = this.LIZLLL;
            if (i >= 0) {
                SnapshotKt.LJIJ(i);
                this.LIZLLL = -1;
            }
        }
    }

    public void LJIILLIIL(int i) {
        this.LIZIZ = i;
    }

    public void LJIIZILJ(SnapshotIdSet snapshotIdSet) {
        this.LIZ = snapshotIdSet;
    }

    public static void LJIILL(C0FR4 c0fr4) {
        SnapshotKt.LIZIZ.LIZIZ(c0fr4);
    }

    public void LJIJ(int i) {
        "Updating write count is not supported for this snapshot".toString();
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public C0FR4(int i, SnapshotIdSet snapshotIdSet) {
        int iLIZ;
        int i2;
        int iLIZIZ;
        this.LIZ = snapshotIdSet;
        this.LIZIZ = i;
        if (i != 0) {
            SnapshotIdSet snapshotIdSetLJ = LJ();
            Function1<SnapshotIdSet, Unit> function1 = SnapshotKt.LIZ;
            int[] iArr = snapshotIdSetLJ.d;
            if (iArr != null) {
                i = iArr[0];
            } else {
                long j = snapshotIdSetLJ.b;
                if (j != 0) {
                    i2 = snapshotIdSetLJ.c;
                    iLIZIZ = C0FO0.LIZIZ(j);
                } else {
                    long j2 = snapshotIdSetLJ.a;
                    if (j2 != 0) {
                        i2 = snapshotIdSetLJ.c + 64;
                        iLIZIZ = C0FO0.LIZIZ(j2);
                    }
                }
                i = i2 + iLIZIZ;
            }
            synchronized (SnapshotKt.LIZJ) {
                iLIZ = SnapshotKt.LJFF.LIZ(i);
            }
        } else {
            iLIZ = -1;
        }
        this.LIZLLL = iLIZ;
    }
}
