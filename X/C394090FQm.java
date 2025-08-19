package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394090FQm extends C0FR2 {
    public float LIZJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C394090FQm(this.LIZJ);
    }

    public C394090FQm(float f) {
        this.LIZJ = f;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.LIZJ = ((C394090FQm) c0fr2).LIZJ;
    }
}
