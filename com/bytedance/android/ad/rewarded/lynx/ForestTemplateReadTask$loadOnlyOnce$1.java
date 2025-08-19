package com.bytedance.android.ad.rewarded.lynx;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ad.rewarded.lynx.ForestTemplateReadTask", f = "ForestTemplateReadTask.kt", i = {1, 1}, l = {126, 241, 157}, m = "loadOnlyOnce", n = {"this", "$this$withLock$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ForestTemplateReadTask$loadOnlyOnce$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ForestTemplateReadTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForestTemplateReadTask$loadOnlyOnce$1(ForestTemplateReadTask forestTemplateReadTask, Continuation<? super ForestTemplateReadTask$loadOnlyOnce$1> continuation) {
        super(continuation);
        this.this$0 = forestTemplateReadTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
