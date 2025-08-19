package com.bytedance.alligator.tools.now.camera.shoot;

import X.C1771850w6G;
import X.C370600EYd;
import Y.AConsumerS122S0100000_35;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel$switchCamera$1", f = "NowShootViewModel.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowShootViewModel$switchCamera$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $currentFacingBack;
    public int label;
    public final /* synthetic */ NowShootViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowShootViewModel$switchCamera$1(NowShootViewModel nowShootViewModel, boolean z, Continuation<? super NowShootViewModel$switchCamera$1> continuation) {
        super(2, continuation);
        this.this$0 = nowShootViewModel;
        this.$currentFacingBack = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NowShootViewModel$switchCamera$1(this.this$0, this.$currentFacingBack, continuation);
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
            this.this$0.Yk1(true);
            MutableSharedFlow<C370600EYd<Boolean>> mutableSharedFlow = this.this$0.n;
            C370600EYd<Boolean> c370600EYd = new C370600EYd<>(Boxing.boxBoolean(!this.$currentFacingBack));
            this.label = 1;
            if (mutableSharedFlow.emit(c370600EYd, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NowShootViewModel nowShootViewModel = this.this$0;
        nowShootViewModel.getClass();
        C1771850w6G.LJIIIZ("switchCamera shotScreenAndBlur start");
        NowCameraAndroidSettings.LIZ.getClass();
        Disposable disposableSubscribe = nowShootViewModel.ll1(NowCameraAndroidSettings.LIZ().LJIIIIZZ()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(nowShootViewModel, 69), 3), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(12), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        nowShootViewModel.b.add(disposableSubscribe);
        return Unit.INSTANCE;
    }
}
