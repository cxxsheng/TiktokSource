package X;

import Y.ACallableS403S0100000_16;
import bolts.Task;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RY4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RY4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(List list, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Task taskCallInBackground = Task.callInBackground(new ACallableS403S0100000_16(list, 4));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
        taskCallInBackground.continueWith(new bolts.Continuation() { // from class: X.02dz
            @Override // bolts.Continuation
            public final Object then(Task task) {
                int iIntValue;
                Integer num;
                Continuation<Integer> continuation2 = safeContinuation;
                if (task != null && (num = (Integer) task.getResult()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 30;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Result.m1866constructorimpl(numValueOf);
                continuation2.resumeWith(numValueOf);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
