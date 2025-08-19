package X;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.18OA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OA {
    public final /* synthetic */ CancellableContinuation<C0CV9> LIZ;

    public final void LIZ() {
        CancellableContinuation<C0CV9> cancellableContinuation = this.LIZ;
        Result.m1866constructorimpl(null);
        cancellableContinuation.resumeWith(null);
    }

    public C18OA(CancellableContinuationImpl cancellableContinuationImpl) {
        this.LIZ = cancellableContinuationImpl;
    }

    public final void LIZIZ(C0CV9 finalRewardInfo) {
        Intrinsics.checkNotNullParameter(finalRewardInfo, "finalRewardInfo");
        CancellableContinuation<C0CV9> cancellableContinuation = this.LIZ;
        Result.m1866constructorimpl(finalRewardInfo);
        cancellableContinuation.resumeWith(finalRewardInfo);
    }
}
