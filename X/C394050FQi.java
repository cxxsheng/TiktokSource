package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C394050FQi extends C0FRC implements C0EV9, AnonymousClass0974, C0FAI<Double> {
    public C394080FQl b;

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.b;
    }

    @Override // X.C0FAI
    public final C0FOO<Double> LIZ() {
        C388910F6o.LJIILIIL();
        return C385960Exz.LIZ;
    }

    @Override // X.C0EV9
    public final Object getValue() {
        return Double.valueOf(((C394080FQl) SnapshotKt.LJIIZILJ(this.b, this)).LIZJ);
    }

    public final String toString() {
        C394080FQl c394080FQl = (C394080FQl) SnapshotKt.LJ(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableDoubleState(value=");
        sb.append(c394080FQl.LIZJ);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public C394050FQi(double d) {
        this.b = new C394080FQl(d);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        this.b = (C394080FQl) c0fr2;
    }

    @Override // X.AnonymousClass0974
    public final void setValue(Object obj) {
        C0FR4 c0fr4LJFF;
        double dDoubleValue = ((Number) obj).doubleValue();
        C394080FQl c394080FQl = (C394080FQl) SnapshotKt.LJ(this.b);
        if (c394080FQl.LIZJ != dDoubleValue) {
            C394080FQl c394080FQl2 = this.b;
            synchronized (SnapshotKt.LIZJ) {
                c0fr4LJFF = SnapshotKt.LJFF();
                ((C394080FQl) SnapshotKt.LJIIL(c394080FQl2, this, c0fr4LJFF, c394080FQl)).LIZJ = dDoubleValue;
            }
            SnapshotKt.LJIIJ(c0fr4LJFF, this);
        }
    }

    @Override // X.C0FRC, X.C0FRD
    public final C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        Intrinsics.checkNotNull(c0fr22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        Intrinsics.checkNotNull(c0fr23, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        if (((C394080FQl) c0fr22).LIZJ != ((C394080FQl) c0fr23).LIZJ) {
            return null;
        }
        return c0fr22;
    }
}
