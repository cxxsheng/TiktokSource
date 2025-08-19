package com.bytedance.android.ad.rewarded.draw;

import X.C19813012Xd;
import X.InterfaceC19874012id;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.android.ad.rewarded.draw.InnerDrawCompleteListenerImpl$onClose$1", f = "InnerDrawCompleteListenerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes35.dex */
public final class InnerDrawCompleteListenerImpl$onClose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InnerDrawCompleteListenerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerDrawCompleteListenerImpl$onClose$1(InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl, Continuation<? super InnerDrawCompleteListenerImpl$onClose$1> continuation) {
        super(2, continuation);
        this.this$0 = innerDrawCompleteListenerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InnerDrawCompleteListenerImpl$onClose$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl = this.this$0;
            List<Deferred<?>> list = innerDrawCompleteListenerImpl.LIZIZ;
            innerDrawCompleteListenerImpl.getClass();
            ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new InnerDrawCompleteListenerImpl$safelyAwaitAll$1(list, null), 1, null)).booleanValue();
            InterfaceC19874012id drawRewardAdShowListener = this.this$0.LIZ.getDrawRewardAdShowListener();
            if (drawRewardAdShowListener != null) {
                InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl2 = this.this$0;
                drawRewardAdShowListener.LIZ(new C19813012Xd(innerDrawCompleteListenerImpl2.LIZLLL, innerDrawCompleteListenerImpl2.LJ));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
