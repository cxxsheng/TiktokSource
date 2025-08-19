package com.bytedance.alligator.tools.now.camera.shoot;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView$initObservers$8", f = "NowCameraShootView.kt", i = {}, l = {609}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NowCameraShootView$initObservers$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraShootView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraShootView$initObservers$8(NowCameraShootView nowCameraShootView, Continuation<? super NowCameraShootView$initObservers$8> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraShootView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraShootView$initObservers$8(this.this$0, continuation);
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
            NowShootViewModel nowShootViewModel = this.this$0.d;
            if (nowShootViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                nowShootViewModel = null;
            }
            SharedFlow sharedFlow = nowShootViewModel.v;
            final NowCameraShootView nowCameraShootView = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0w4a
                /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                    /*
                        Method dump skipped, instructions count: 329
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1770810w4a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
