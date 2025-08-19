package com.bytedance.android.anniex.lite.flow.base;

import X.AbstractC1527950pks;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.base.BaseAnnieXDispatchManager$releaseTask$1", f = "BaseAnnieXDispatchManager.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BaseAnnieXDispatchManager$releaseTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AbstractC1527950pks this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAnnieXDispatchManager$releaseTask$1(AbstractC1527950pks abstractC1527950pks, Continuation<? super BaseAnnieXDispatchManager$releaseTask$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractC1527950pks;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseAnnieXDispatchManager$releaseTask$1(this.this$0, continuation);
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
            long jAnnieXFlowReleaseInternal = IConditionCallKt.annieXFlowReleaseInternal();
            this.label = 1;
            if (DelayKt.delay(jAnnieXFlowReleaseInternal, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LIZIZ();
        return Unit.INSTANCE;
    }
}
