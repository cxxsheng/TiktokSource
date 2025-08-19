package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C394030FQg extends C0FRC implements C0F0E, C0FAI<Long> {
    public C394110FQo b;

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.b;
    }

    @Override // X.C0FAI
    public final C0FOO<Long> LIZ() {
        C388910F6o.LJIILIIL();
        return C385960Exz.LIZ;
    }

    @Override // X.C0F0F
    public final long LIZJ() {
        return ((C394110FQo) SnapshotKt.LJIIZILJ(this.b, this)).LIZJ;
    }

    @Override // X.C0EV9
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public final Long getValue() {
        return Long.valueOf(LIZJ());
    }

    public final String toString() {
        C394110FQo c394110FQo = (C394110FQo) SnapshotKt.LJ(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableLongState(value=");
        sb.append(c394110FQo.LIZJ);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LJIJI(long j) {
        LJIIIZ(j);
    }

    public C394030FQg(long j) {
        this.b = new C394110FQo(j);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.b = (C394110FQo) c0fr2;
    }

    @Override // X.AnonymousClass0974
    public final /* bridge */ /* synthetic */ void setValue(Long l) {
        LJIJI(l.longValue());
    }

    @Override // X.C0F0E
    public final void LJIIIZ(long j) {
        C0FR4 c0fr4LJFF;
        C394110FQo c394110FQo = (C394110FQo) SnapshotKt.LJ(this.b);
        if (c394110FQo.LIZJ != j) {
            C394110FQo c394110FQo2 = this.b;
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                ((C394110FQo) SnapshotKt.LJIIL(c394110FQo2, this, c0fr4LJFF, c394110FQo)).LIZJ = j;
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    @Override // X.C0FRC, X.C0FRD
    public final C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        Intrinsics.checkNotNull(c0fr22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        Intrinsics.checkNotNull(c0fr23, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((C394110FQo) c0fr22).LIZJ != ((C394110FQo) c0fr23).LIZJ) {
            return null;
        }
        return c0fr22;
    }
}
