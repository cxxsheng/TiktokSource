package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C394060FQj extends C0FRC implements C0F3M, C0FAI<Integer> {
    public C394100FQn b;

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.b;
    }

    @Override // X.C0FAI
    public final C0FOO<Integer> LIZ() {
        C388910F6o.LJIILIIL();
        return C385960Exz.LIZ;
    }

    @Override // X.C0F3O
    public final int LJFF() {
        return ((C394100FQn) SnapshotKt.LJIIZILJ(this.b, this)).LIZJ;
    }

    @Override // X.C0EV9
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public final Integer getValue() {
        return Integer.valueOf(LJFF());
    }

    public final String toString() {
        C394100FQn c394100FQn = (C394100FQn) SnapshotKt.LJ(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableIntState(value=");
        sb.append(c394100FQn.LIZJ);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LJIJI(int i) {
        LJ(i);
    }

    public C394060FQj(int i) {
        this.b = new C394100FQn(i);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.b = (C394100FQn) c0fr2;
    }

    @Override // X.AnonymousClass0974
    public final /* bridge */ /* synthetic */ void setValue(Integer num) {
        LJIJI(num.intValue());
    }

    @Override // X.C0F3M
    public final void LJ(int i) {
        C0FR4 c0fr4LJFF;
        C394100FQn c394100FQn = (C394100FQn) SnapshotKt.LJ(this.b);
        if (c394100FQn.LIZJ != i) {
            C394100FQn c394100FQn2 = this.b;
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                ((C394100FQn) SnapshotKt.LJIIL(c394100FQn2, this, c0fr4LJFF, c394100FQn)).LIZJ = i;
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    @Override // X.C0FRC, X.C0FRD
    public final C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        Intrinsics.checkNotNull(c0fr22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        Intrinsics.checkNotNull(c0fr23, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((C394100FQn) c0fr22).LIZJ != ((C394100FQn) c0fr23).LIZJ) {
            return null;
        }
        return c0fr22;
    }
}
