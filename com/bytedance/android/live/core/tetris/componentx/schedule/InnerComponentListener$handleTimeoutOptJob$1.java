package com.bytedance.android.live.core.tetris.componentx.schedule;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.live.core.tetris.componentx.schedule.InnerComponentListener$handleTimeoutOptJob$1", f = "InnerComponentListener.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InnerComponentListener$handleTimeoutOptJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CoroutineScope $scope;
    public final /* synthetic */ long $timeout;
    public int label;
    public final /* synthetic */ InnerComponentListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerComponentListener$handleTimeoutOptJob$1(long j, InnerComponentListener innerComponentListener, CoroutineScope coroutineScope, Continuation<? super InnerComponentListener$handleTimeoutOptJob$1> continuation) {
        super(2, continuation);
        this.$timeout = j;
        this.this$0 = innerComponentListener;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InnerComponentListener$handleTimeoutOptJob$1(this.$timeout, this.this$0, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long j = this.$timeout;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LJIIZILJ(true);
        CoroutineScopeKt.cancel$default(this.$scope, null, 1, null);
        return Unit.INSTANCE;
    }
}
