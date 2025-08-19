package X;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;

/* renamed from: X.0SD7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD7 implements InterfaceC1777660wFd, InterfaceC1777670wFe {
    public final /* synthetic */ Continuation<Unit> a;

    @Override // X.InterfaceC1777660wFd
    public final void LJFF() {
        Continuation<Unit> continuation = this.a;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    @Override // X.InterfaceC1777670wFe
    public final void LJLJLLL() {
        Continuation<Unit> continuation = this.a;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
    }

    public C0SD7(SafeContinuation safeContinuation) {
        this.a = safeContinuation;
    }
}
