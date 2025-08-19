package com.bytedance.android.ec.sdk.plugin.initializer;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer", f = "PluginBizInitializer.kt", i = {0}, l = {132}, m = "init", n = {"$this$forEach$iv"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class LocalConstConfigInitializer$init$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalConstConfigInitializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalConstConfigInitializer$init$1(LocalConstConfigInitializer localConstConfigInitializer, Continuation<? super LocalConstConfigInitializer$init$1> continuation) {
        super(continuation);
        this.this$0 = localConstConfigInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
