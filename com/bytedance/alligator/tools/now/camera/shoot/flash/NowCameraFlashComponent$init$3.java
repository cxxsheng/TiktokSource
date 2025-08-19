package com.bytedance.alligator.tools.now.camera.shoot.flash;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent;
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

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent$init$3", f = "NowCameraFlashComponent.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class NowCameraFlashComponent$init$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NowCameraFlashComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraFlashComponent$init$3(NowCameraFlashComponent nowCameraFlashComponent, Continuation<? super NowCameraFlashComponent$init$3> continuation) {
        super(2, continuation);
        this.this$0 = nowCameraFlashComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowCameraFlashComponent$init$3(this.this$0, continuation);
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
            final NowCameraFlashComponent nowCameraFlashComponent = this.this$0;
            StateFlow<NowCameraFacing> stateFlow = nowCameraFlashComponent.LIZJ.q;
            FlowCollector<? super NowCameraFacing> flowCollector = new FlowCollector() { // from class: X.0w5D
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Drawable drawableLIZLLL;
                    NowCameraFlashComponent nowCameraFlashComponent2 = nowCameraFlashComponent;
                    ImageView imageView = nowCameraFlashComponent2.LJ;
                    boolean z = nowCameraFlashComponent2.LJFF;
                    if (obj2 == NowCameraFacing.Rear) {
                        if (z) {
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f08572a);
                            }
                        } else if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f085729);
                        }
                    } else {
                        if (z) {
                            Context context = nowCameraFlashComponent2.LIZ;
                            drawableLIZLLL = C0X0R.LIZLLL(R.drawable.__res_0x7f081d3d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061b55), context);
                        } else {
                            Context context2 = nowCameraFlashComponent2.LIZ;
                            drawableLIZLLL = C0X0R.LIZLLL(R.drawable.__res_0x7f081de4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f061b55), context2);
                        }
                        if (imageView != null) {
                            imageView.setImageDrawable(drawableLIZLLL);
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
