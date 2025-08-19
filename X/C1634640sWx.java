package X;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634640sWx {
    public static final Object LIZ(InterfaceC1702406ep interfaceC1702406ep, ContinuationImpl continuationImpl) {
        Object value = interfaceC1702406ep.getValue();
        if (!interfaceC1702406ep.hasValue()) {
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
            interfaceC1702406ep.LIZIZ().LIZLLL(new InterfaceC1629370sOS<Object>() { // from class: X.0sWy
                @Override // X.InterfaceC1629370sOS
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // X.InterfaceC1629370sOS
                public final void onComplete() {
                    Continuation continuation = safeContinuation;
                    Object objCreateFailure = ResultKt.createFailure(new CancellationException("DataContext is cleared"));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation.resumeWith(objCreateFailure);
                }

                @Override // X.InterfaceC1629370sOS
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation continuation = safeContinuation;
                    Object objCreateFailure = ResultKt.createFailure(e);
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation.resumeWith(objCreateFailure);
                }

                @Override // X.InterfaceC1629370sOS
                public final void onSuccess(Object t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1635580sYT.LIZ(C1579790r6U.LIZIZ((AbstractC1443570nYm) t2), safeContinuation);
                }
            });
            value = safeContinuation.getOrThrow();
            if (value == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuationImpl);
            }
        }
        return value;
    }
}
