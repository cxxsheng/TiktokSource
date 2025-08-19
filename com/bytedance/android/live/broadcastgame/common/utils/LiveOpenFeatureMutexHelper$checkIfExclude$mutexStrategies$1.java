package com.bytedance.android.live.broadcastgame.common.utils;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.live.broadcastgame.common.utils.LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1", f = "LiveOpenFeatureMutexHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Function0<? extends Boolean>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1(Continuation<? super LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1 liveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1 = new LiveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1(continuation);
        liveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1.L$0 = obj;
        return liveOpenFeatureMutexHelper$checkIfExclude$mutexStrategies$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(SequenceScope<? super Function0<? extends Boolean>> sequenceScope, Continuation<? super Unit> continuation) {
        return invoke2((SequenceScope<? super Function0<Boolean>>) sequenceScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(SequenceScope<? super Function0<Boolean>> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
