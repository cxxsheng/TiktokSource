package com.bytedance.android.ad.preload.model.generic;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

@DebugMetadata(c = "com.bytedance.android.ad.preload.model.generic.GenericAdPreloadSessionConfig$2", f = "GenericAdPreloadSessionConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GenericAdPreloadSessionConfig$2 extends SuspendLambda implements Function1<Continuation<? super CompletableDeferred<Unit>>, Object> {
    public int label;

    public GenericAdPreloadSessionConfig$2(Continuation<? super GenericAdPreloadSessionConfig$2> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new GenericAdPreloadSessionConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CompletableDeferred<Unit>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Unit unit = Unit.INSTANCE;
            CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred(unit);
            CompletableDeferred.complete(unit);
            return CompletableDeferred;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
