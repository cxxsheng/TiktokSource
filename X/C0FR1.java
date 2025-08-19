package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FR1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FR1<T> extends C0FR2 {
    public InterfaceC394220FQz<? extends T> LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C0FR1(this.LIZJ);
    }

    public C0FR1(InterfaceC394220FQz<? extends T> interfaceC394220FQz) {
        this.LIZJ = interfaceC394220FQz;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        synchronized (C392870FLu.LIZ) {
            Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.LIZJ = ((C0FR1) c0fr2).LIZJ;
            this.LIZLLL = ((C0FR1) c0fr2).LIZLLL;
            this.LJ = ((C0FR1) c0fr2).LJ;
        }
    }
}
