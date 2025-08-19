package androidx.lifecycle;

import X.C23438090f;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.bytex.async.stack.CoroutineHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes45.dex */
public final class WithLifecycleStateKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.090f, androidx.lifecycle.LifecycleObserver] */
    public static final <R> Object suspendWithStateAtLeastUnchecked(final Lifecycle lifecycle, final Lifecycle.State state, boolean z, CoroutineDispatcher coroutineDispatcher, final Function0<? extends R> function0, Continuation<? super R> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final ?? r2 = new LifecycleEventObserver() { // from class: X.090f
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.Companion.upTo(state)) {
                    lifecycle.removeObserver(this);
                    Continuation continuation2 = cancellableContinuationImpl;
                    try {
                        objCreateFailure = function0.invoke();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    continuation2.resumeWith(objCreateFailure);
                    return;
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycle.removeObserver(this);
                    Continuation continuation3 = cancellableContinuationImpl;
                    Object objCreateFailure2 = ResultKt.createFailure(new LifecycleDestroyedException());
                    Result.m1866constructorimpl(objCreateFailure2);
                    continuation3.resumeWith(objCreateFailure2);
                }
            }
        };
        if (z) {
            CoroutineHook.dispatch(coroutineDispatcher, EmptyCoroutineContext.INSTANCE, new Runnable() { // from class: X.09Gy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.addObserver(r2);
                }
            });
        } else {
            lifecycle.addObserver(r2);
        }
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS227S0300000_4(coroutineDispatcher, lifecycle, (C23438090f) r2, 0));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
