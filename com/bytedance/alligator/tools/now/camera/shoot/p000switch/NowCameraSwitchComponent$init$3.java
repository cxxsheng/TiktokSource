package com.bytedance.alligator.tools.now.camera.shoot.p000switch;

import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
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
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.switch.NowCameraSwitchComponent$init$3", f = "NowCameraSwitchComponent.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class NowCameraSwitchComponent$init$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraSwitchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraSwitchComponent$init$3(NowCameraSwitchComponent nowCameraSwitchComponent, Continuation<? super NowCameraSwitchComponent$init$3> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraSwitchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraSwitchComponent$init$3(this.this$0, continuation);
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
            final NowCameraSwitchComponent nowCameraSwitchComponent = this.this$0;
            StateFlow<NowCameraFacing> stateFlow = nowCameraSwitchComponent.LIZJ.q;
            FlowCollector<? super NowCameraFacing> flowCollector = new FlowCollector() { // from class: X.0w5I
                /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
                    /*
                        r3 = this;
                        com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing r4 = (com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing) r4
                        com.bytedance.alligator.tools.now.camera.shoot.switch.NowCameraSwitchComponent r0 = r1
                        android.view.View r2 = r0.LJFF
                        if (r2 == 0) goto L28
                        com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel r1 = r0.LIZJ
                        r1.getClass()
                        java.lang.String r0 = "facing"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        boolean r0 = r4.isBack()
                        if (r0 == 0) goto L2b
                        java.util.List<java.lang.Float> r0 = r1.d
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        boolean r0 = r0.isEmpty()
                        r1 = 1
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L2b
                    L25:
                        X.C1772870w7u.LJIILIIL(r2, r1)
                    L28:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L2b:
                        r1 = 0
                        goto L25
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1771250w5I.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
