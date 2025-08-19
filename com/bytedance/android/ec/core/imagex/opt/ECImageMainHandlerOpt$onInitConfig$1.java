package com.bytedance.android.ec.core.imagex.opt;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt", f = "ECImageMainHandlerOpt.kt", i = {0, 0, 0, 0}, l = {49}, m = "onInitConfig", n = {"this", "emptyConfig", "rules", "retryKeys"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes32.dex */
public final class ECImageMainHandlerOpt$onInitConfig$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECImageMainHandlerOpt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECImageMainHandlerOpt$onInitConfig$1(ECImageMainHandlerOpt eCImageMainHandlerOpt, Continuation<? super ECImageMainHandlerOpt$onInitConfig$1> continuation) {
        super(continuation);
        this.this$0 = eCImageMainHandlerOpt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
