package X;

import Y.AConsumerS100S0100000_13;
import com.ss.android.ugc.aweme.payment.util.PaymentCommonExtKt$await$2$disposable$1;
import com.ss.android.ugc.aweme.payment.util.PaymentCommonExtKt$await$2$disposable$2;
import io.reactivex.Observable;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0LXE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXE {
    public static final Object LIZ(Observable observable, ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(observable.subscribe(new AConsumerS100S0100000_13((Function1) new PaymentCommonExtKt$await$2$disposable$1(cancellableContinuationImpl), 94), new AConsumerS100S0100000_13((Function1) new PaymentCommonExtKt$await$2$disposable$2(cancellableContinuationImpl), 94)), 625));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }
}
