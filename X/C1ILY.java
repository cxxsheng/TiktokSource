package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ILY, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILY<K, V> extends C0FR2 {
    public InterfaceC212591181i<K, ? extends V> LIZJ;
    public int LIZLLL;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C1ILY(this.LIZJ);
    }

    public C1ILY(InterfaceC212591181i<K, ? extends V> interfaceC212591181i) {
        this.LIZJ = interfaceC212591181i;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        C1ILY c1ily = (C1ILY) c0fr2;
        synchronized (C0FRI.LIZ) {
            this.LIZJ = c1ily.LIZJ;
            this.LIZLLL = c1ily.LIZLLL;
        }
    }
}
