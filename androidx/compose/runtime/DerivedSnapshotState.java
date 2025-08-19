package androidx.compose.runtime;

import X.C0F7U;
import X.C0FOM;
import X.C0FOO;
import X.C0FR2;
import X.C0FRC;
import X.C393980FQb;
import androidx.compose.runtime.snapshots.SnapshotKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DerivedSnapshotState<T> extends C0FRC implements C0FOM<T> {
    public final Function0<T> b;
    public final C0FOO<T> c;
    public C393980FQb<T> d = new C393980FQb<>();

    @Override // X.C0FOM
    public final C0FOO<T> LIZ() {
        return this.c;
    }

    @Override // X.C0FRD
    public final C0FR2 LJIILLIIL() {
        return this.d;
    }

    @Override // X.C0FOM
    public final C393980FQb LJIIJ() {
        return LJIJ((C393980FQb) SnapshotKt.LJ(this.d), SnapshotKt.LJFF(), false, this.b);
    }

    @Override // X.C0EV9
    public final T getValue() {
        Function1<Object, Unit> function1LJFF = SnapshotKt.LJFF().LJFF();
        if (function1LJFF != null) {
            function1LJFF.invoke(this);
        }
        return (T) LJIJ((C393980FQb) SnapshotKt.LJ(this.d), SnapshotKt.LJFF(), true, this.b).LJFF;
    }

    public final String toString() {
        String strValueOf;
        SnapshotKt.LJ(this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DerivedState(value=");
        C393980FQb c393980FQb = (C393980FQb) SnapshotKt.LJ(this.d);
        if (c393980FQb.LIZJ(this, SnapshotKt.LJFF())) {
            strValueOf = String.valueOf(c393980FQb.LJFF);
        } else {
            strValueOf = "<Not calculated>";
        }
        sb.append(strValueOf);
        sb.append(")@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0FRD
    public final void LJI(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.d = (C393980FQb) c0fr2;
    }

    public DerivedSnapshotState(C0F7U c0f7u, Function0 function0) {
        this.b = function0;
        this.c = c0f7u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C393980FQb<T> LJIJ(X.C393980FQb<T> r20, X.C0FR4 r21, boolean r22, kotlin.jvm.functions.Function0<? extends T> r23) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.LJIJ(X.0FQb, X.0FR4, boolean, kotlin.jvm.functions.Function0):X.0FQb");
    }
}
