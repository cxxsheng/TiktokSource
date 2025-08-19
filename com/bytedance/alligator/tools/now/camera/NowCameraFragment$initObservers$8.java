package com.bytedance.alligator.tools.now.camera;

import android.widget.FrameLayout;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.ss.android.ugc.aweme.R;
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

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.NowCameraFragment$initObservers$8", f = "NowCameraFragment.kt", i = {}, l = {582}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class NowCameraFragment$initObservers$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraFragment$initObservers$8(NowCameraFragment nowCameraFragment, Continuation<? super NowCameraFragment$initObservers$8> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraFragment$initObservers$8(this.this$0, continuation);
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
            StateFlow<NowCameraFacing> stateFlow = this.this$0.xV().q;
            final NowCameraFragment nowCameraFragment = this.this$0;
            FlowCollector<? super NowCameraFacing> flowCollector = new FlowCollector() { // from class: X.0w7D
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    FrameLayout frameLayout;
                    FrameLayout frameLayout2;
                    NowCameraFacing nowCameraFacing = (NowCameraFacing) obj2;
                    if (nowCameraFragment.f5233t != null) {
                        return Unit.INSTANCE;
                    }
                    if (nowCameraFacing.isBack()) {
                        C1772220w6r c1772220w6r = nowCameraFragment.v;
                        if (c1772220w6r != null && (frameLayout2 = c1772220w6r.LJFF) != null) {
                            frameLayout2.setAccessibilityTraversalAfter(R.id._1x1_res_0x7f0ab588);
                        }
                    } else {
                        C1772220w6r c1772220w6r2 = nowCameraFragment.v;
                        if (c1772220w6r2 != null && (frameLayout = c1772220w6r2.LJFF) != null) {
                            frameLayout.setAccessibilityTraversalAfter(R.id.sfa);
                        }
                    }
                    return Unit.INSTANCE;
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
