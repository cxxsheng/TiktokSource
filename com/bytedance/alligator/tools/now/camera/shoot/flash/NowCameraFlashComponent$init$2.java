package com.bytedance.alligator.tools.now.camera.shoot.flash;

import android.widget.ImageView;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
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

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent$init$2", f = "NowCameraFlashComponent.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class NowCameraFlashComponent$init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraFlashComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraFlashComponent$init$2(NowCameraFlashComponent nowCameraFlashComponent, Continuation<? super NowCameraFlashComponent$init$2> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraFlashComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraFlashComponent$init$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NowCameraRecorder nowCameraRecorder;
        StateFlow stateFlow;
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
            final NowCameraFlashComponent nowCameraFlashComponent = this.this$0;
            NowCameraController nowCameraController = nowCameraFlashComponent.LIZJ.x;
            if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null && (stateFlow = nowCameraRecorder.LJJ) != null) {
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0KwF
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean z;
                        if (obj2 == NowCameraFlashMode.Off) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ImageView imageView = nowCameraFlashComponent.LJ;
                        if (imageView != null) {
                            imageView.setSelected(!z);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
