package com.bytedance.alligator.tools.now.camera.shoot.filter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent$attach$3", f = "NowCameraFilterComponent.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NowCameraFilterComponent$attach$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraFilterComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraFilterComponent$attach$3(NowCameraFilterComponent nowCameraFilterComponent, Continuation<? super NowCameraFilterComponent$attach$3> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraFilterComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraFilterComponent$attach$3(this.this$0, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final NowCameraFilterComponent nowCameraFilterComponent = this.this$0;
            SharedFlow<Unit> sharedFlow = nowCameraFilterComponent.b.s;
            FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0EgD
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first frame:");
                    sb.append(nowCameraFilterComponent.b.f5249m.getValue());
                    C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
                    nowCameraFilterComponent.LIZLLL(nowCameraFilterComponent.b.f5249m.getValue(), 1300L);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
