package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C394020FQf extends C0FRC implements InterfaceC385890Exs, C0FAI<Float> {
    public C394090FQm b;

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.b;
    }

    @Override // X.C0FAI
    public final C0FOO<Float> LIZ() {
        C388910F6o.LJIILIIL();
        return C385960Exz.LIZ;
    }

    @Override // X.InterfaceC385890Exs
    public final float LIZIZ() {
        return ((C394090FQm) SnapshotKt.LJIIZILJ(this.b, this)).LIZJ;
    }

    @Override // X.C0EV9
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public final Float getValue() {
        return Float.valueOf(LIZIZ());
    }

    public final String toString() {
        C394090FQm c394090FQm = (C394090FQm) SnapshotKt.LJ(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableFloatState(value=");
        sb.append(c394090FQm.LIZJ);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LJIJI(float f) {
        LJII(f);
    }

    public C394020FQf(float f) {
        this.b = new C394090FQm(f);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.b = (C394090FQm) c0fr2;
    }

    @Override // X.AnonymousClass0974
    public final /* bridge */ /* synthetic */ void setValue(Float f) {
        LJIJI(f.floatValue());
    }

    @Override // X.InterfaceC385890Exs
    public final void LJII(float f) {
        C0FR4 c0fr4LJFF;
        C394090FQm c394090FQm = (C394090FQm) SnapshotKt.LJ(this.b);
        if (c394090FQm.LIZJ != f) {
            C394090FQm c394090FQm2 = this.b;
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                ((C394090FQm) SnapshotKt.LJIIL(c394090FQm2, this, c0fr4LJFF, c394090FQm)).LIZJ = f;
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    @Override // X.C0FRC, X.C0FRD
    public final C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        Intrinsics.checkNotNull(c0fr22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        Intrinsics.checkNotNull(c0fr23, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((C394090FQm) c0fr22).LIZJ != ((C394090FQm) c0fr23).LIZJ) {
            return null;
        }
        return c0fr22;
    }
}
