package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394110FQo extends C0FR2 {
    public long LIZJ;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C394110FQo(this.LIZJ);
    }

    public C394110FQo(long j) {
        this.LIZJ = j;
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.LIZJ = ((C394110FQo) c0fr2).LIZJ;
    }
}
