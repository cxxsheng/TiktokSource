package com.bytedance.android.live.room.discovery;

import Y.AActionS591S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.discovery.presenter.SoundCardModeManager;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import io.reactivex.disposables.Disposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget$onInit$1$2", f = "AnchorPerfMonitorWidget.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes25.dex */
public final class AnchorPerfMonitorWidget$onInit$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SoundCardModeManager $this_apply;
    public int label;
    public final /* synthetic */ AnchorPerfMonitorWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPerfMonitorWidget$onInit$1$2(SoundCardModeManager soundCardModeManager, AnchorPerfMonitorWidget anchorPerfMonitorWidget, Continuation<? super AnchorPerfMonitorWidget$onInit$1$2> continuation) {
        super(2, continuation);
        this.$this_apply = soundCardModeManager;
        this.this$0 = anchorPerfMonitorWidget;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnchorPerfMonitorWidget$onInit$1$2(this.$this_apply, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            UsbDeviceUtils usbDeviceUtils = UsbDeviceUtils.LIZ;
            this.label = 1;
            if (usbDeviceUtils.LIZLLL(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!this.$this_apply.LIZ()) {
            long jLIZIZ = this.this$0.u.LIZIZ() * 1000;
            AnchorPerfMonitorWidget anchorPerfMonitorWidget = this.this$0;
            Disposable disposableSubscribe = RxUtilKt.LIZJ(jLIZIZ, jLIZIZ).ignoreElements().subscribe(new AActionS591S0100000_30(this.this$0, 20));
            this.this$0.f6152m.add(disposableSubscribe);
            anchorPerfMonitorWidget.o = disposableSubscribe;
        }
        return Unit.INSTANCE;
    }
}
