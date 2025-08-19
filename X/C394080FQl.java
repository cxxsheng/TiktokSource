package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394080FQl extends C0FR2 {
    public double LIZJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C394080FQl(this.LIZJ);
    }

    public C394080FQl(double d) {
        this.LIZJ = d;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        this.LIZJ = ((C394080FQl) c0fr2).LIZJ;
    }
}
