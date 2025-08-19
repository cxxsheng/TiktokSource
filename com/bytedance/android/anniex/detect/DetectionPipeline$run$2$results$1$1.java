package com.bytedance.android.anniex.detect;

import X.C0IUD;
import X.C0LTV;
import X.C0LTX;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.DetectionPipeline$run$2$results$1$1", f = "DetectorConfig.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectionPipeline$run$2$results$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends C0LTV, ? extends C0IUD>>, Object> {
    public final /* synthetic */ C0LTX $context;
    public final /* synthetic */ C0LTV $step;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionPipeline$run$2$results$1$1(C0LTV c0ltv, C0LTX c0ltx, Continuation<? super DetectionPipeline$run$2$results$1$1> continuation) {
        super(2, continuation);
        this.$step = c0ltv;
        this.$context = c0ltx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectionPipeline$run$2$results$1$1(this.$step, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends C0LTV, ? extends C0IUD>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0LTV c0ltv = this.$step;
            C0LTX c0ltx = this.$context;
            this.L$0 = c0ltv;
            this.label = 1;
            obj = c0ltv.LIZ(c0ltx, this);
            obj2 = c0ltv;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return TuplesKt.to(obj2, obj);
    }
}
