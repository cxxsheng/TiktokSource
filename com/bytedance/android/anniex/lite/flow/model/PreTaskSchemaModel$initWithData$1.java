package com.bytedance.android.anniex.lite.flow.model;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.flow.model.PreTaskSchemaModel", f = "PreTaskSchemaModel.kt", i = {0, 0, 1, 1}, l = {28, 29, 30}, m = "initWithData", n = {"this", "input", "this", "input"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes26.dex */
public final class PreTaskSchemaModel$initWithData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreTaskSchemaModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreTaskSchemaModel$initWithData$1(PreTaskSchemaModel preTaskSchemaModel, Continuation<? super PreTaskSchemaModel$initWithData$1> continuation) {
        super(continuation);
        this.this$0 = preTaskSchemaModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
