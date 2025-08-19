package com.bytedance.android.ad.rewarded.lynx;

import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1", f = "ForestTemplateReadTask.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateDataInfo>, Object> {
    public int label;
    public final /* synthetic */ ForestTemplateReadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1(ForestTemplateReadTask forestTemplateReadTask, Continuation<? super ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1> continuation) {
        super(2, continuation);
        this.this$0 = forestTemplateReadTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForestTemplateReadTask$executeAsync$1$loadedTemplateData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateDataInfo> continuation) {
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
            ForestTemplateReadTask forestTemplateReadTask = this.this$0;
            this.label = 1;
            obj = forestTemplateReadTask.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
