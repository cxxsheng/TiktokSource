package com.bytedance.alligator.tools.now.camera.shoot.beauty;

import android.widget.ImageView;
import com.bytedance.alligator.tools.now.camera.shoot.beauty.NowCameraBeautyComponent;
import com.bytedance.alligator.tools.now.camera.shoot.beauty.NowCameraBeautyComponent$fetchData$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.beauty.NowCameraBeautyComponent$init$1", f = "NowCameraBeautyComponent.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class NowCameraBeautyComponent$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraBeautyComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraBeautyComponent$init$1(NowCameraBeautyComponent nowCameraBeautyComponent, Continuation<? super NowCameraBeautyComponent$init$1> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraBeautyComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraBeautyComponent$init$1(this.this$0, continuation);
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
            final NowCameraBeautyComponent nowCameraBeautyComponent = this.this$0;
            StateFlow<Boolean> stateFlow = nowCameraBeautyComponent.LIZJ.k;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0KwE
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String str;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    ImageView imageView = nowCameraBeautyComponent.LJI;
                    if (imageView != null) {
                        imageView.setSelected(zBooleanValue);
                    }
                    nowCameraBeautyComponent.LIZLLL(zBooleanValue);
                    if (zBooleanValue) {
                        str = "open";
                    } else {
                        str = "close";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("beauty module, click toggle to ");
                    sb.append(str);
                    C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
                    if (((ArrayList) nowCameraBeautyComponent.LIZJ.l).isEmpty() && zBooleanValue) {
                        NowCameraBeautyComponent nowCameraBeautyComponent2 = nowCameraBeautyComponent;
                        nowCameraBeautyComponent2.getClass();
                        C1771850w6G.LJIIIZ("beauty module, fetch start");
                        BuildersKt__Builders_commonKt.launch$default(nowCameraBeautyComponent2.LIZLLL, Dispatchers.getMain(), null, new NowCameraBeautyComponent$fetchData$1(nowCameraBeautyComponent2, null), 2, null);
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
