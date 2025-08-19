package com.bytedance.android.ec.core.arch.event;

import X.C2332908yK;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.bytedance.android.ec.core.arch.event.EventFunc$collect$1", f = "EventFunc.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EventFunc$collect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $block;
    public final /* synthetic */ C2332908yK $shareFlowWrapper;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventFunc$collect$1(C2332908yK c2332908yK, Function1<Object, Unit> function1, Continuation<? super EventFunc$collect$1> continuation) {
        super(2, continuation);
        this.$shareFlowWrapper = c2332908yK;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventFunc$collect$1(this.$shareFlowWrapper, this.$block, continuation);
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
            Object obj2 = this.$shareFlowWrapper.LIZLLL;
            if (obj2 != null) {
                C2332908yK c2332908yK = this.$shareFlowWrapper;
                Function1<Object, Unit> function1 = this.$block;
                c2332908yK.LIZLLL = null;
                function1.invoke(obj2);
            }
            MutableSharedFlow mutableSharedFlow = this.$shareFlowWrapper.LIZIZ;
            final Function1<Object, Unit> function12 = this.$block;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08yJ
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj3, Continuation<? super Unit> continuation) {
                    Function1<Object, Unit> function13 = function12;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type I of com.bytedance.android.ec.core.arch.event.EventFunc.collect");
                    function13.invoke(obj3);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
