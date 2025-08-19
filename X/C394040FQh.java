package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C394040FQh<T> extends C0FRC implements C0FAI<T> {
    public final C0FOO<T> b;
    public C394070FQk<T> c;

    @Override // X.C0FAI
    public final C0FOO<T> LIZ() {
        return this.b;
    }

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.c;
    }

    @Override // X.AnonymousClass0974, X.C0EV9
    public final T getValue() {
        return ((C394070FQk) SnapshotKt.LJIIZILJ(this.c, this)).LIZJ;
    }

    public final String toString() {
        C394070FQk c394070FQk = (C394070FQk) SnapshotKt.LJ(this.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableState(value=");
        sb.append(c394070FQk.LIZJ);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.c = (C394070FQk) c0fr2;
    }

    @Override // X.AnonymousClass0974
    public final void setValue(T t2) {
        C0FR4 c0fr4LJFF;
        C394070FQk c394070FQk = (C394070FQk) SnapshotKt.LJ(this.c);
        if (!this.b.LIZIZ(c394070FQk.LIZJ, t2)) {
            C394070FQk<T> c394070FQk2 = this.c;
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                ((C394070FQk) SnapshotKt.LJIIL(c394070FQk2, this, c0fr4LJFF, c394070FQk)).LIZJ = t2;
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    public C394040FQh(T t2, C0FOO<T> c0foo) {
        this.b = c0foo;
        this.c = new C394070FQk<>(t2);
    }

    @Override // X.C0FRC, X.C0FRD
    public final C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        Intrinsics.checkNotNull(c0fr22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        Intrinsics.checkNotNull(c0fr23, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        if (!this.b.LIZIZ(((C394070FQk) c0fr22).LIZJ, ((C394070FQk) c0fr23).LIZJ)) {
            this.b.LIZ();
            return null;
        }
        return c0fr22;
    }
}
