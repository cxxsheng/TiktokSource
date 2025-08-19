package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394070FQk<T> extends C0FR2 {
    public T LIZJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C394070FQk(this.LIZJ);
    }

    public C394070FQk(T t2) {
        this.LIZJ = t2;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.LIZJ = ((C394070FQk) c0fr2).LIZJ;
    }
}
