package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394100FQn extends C0FR2 {
    public int LIZJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C394100FQn(this.LIZJ);
    }

    public C394100FQn(int i) {
        this.LIZJ = i;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.LIZJ = ((C394100FQn) c0fr2).LIZJ;
    }
}
