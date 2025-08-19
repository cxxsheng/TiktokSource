package X;

import Y.AConsumerS100S0100000_13;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0Lad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549840Lad extends UseCase<C551810Ldo, BaseResponse> {
    @Override // com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase
    public final Object LIZ(C551810Ldo c551810Ldo, Continuation<? super BaseResponse> continuation) {
        C557600Ln9.LIZIZ();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ChatThemeNetApi.LIZ.getClass();
        ChatThemeNetApi.Companion.LIZ().postThemeConfig(c551810Ldo).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 390), 52), new AConsumerS100S0100000_13((Function1) new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 204), 52));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
