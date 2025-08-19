package X;

import com.ss.android.excitingvideo.exception.NextRewardInfoException;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.18P5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18P5 implements INextRewardListener.IRewardInfoCallback {
    public final /* synthetic */ CancellableContinuation<INextRewardListener.ResultParams> LIZ;

    public C18P5(CancellableContinuationImpl cancellableContinuationImpl) {
        this.LIZ = cancellableContinuationImpl;
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRewardInfoCallback
    public final void onSuccess(INextRewardListener.ResultParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CancellableContinuation<INextRewardListener.ResultParams> cancellableContinuation = this.LIZ;
        Result.m1866constructorimpl(params);
        cancellableContinuation.resumeWith(params);
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRewardInfoCallback
    public final void onError(String errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        CancellableContinuation<INextRewardListener.ResultParams> cancellableContinuation = this.LIZ;
        Object objCreateFailure = ResultKt.createFailure(new NextRewardInfoException.RequestHostFinalRewardInfoError(errorCode, str));
        Result.m1866constructorimpl(objCreateFailure);
        cancellableContinuation.resumeWith(objCreateFailure);
    }
}
