package com.bytedance.android.anniex.lite.task;

import com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3", f = "AnnieXLynxModelPreloadTask.kt", i = {}, l = {55, 60}, m = "emit", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AnnieXLynxModelPreloadTask$work$2$3$emit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnnieXLynxModelPreloadTask$work$2.AnonymousClass3<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnnieXLynxModelPreloadTask$work$2$3$emit$1(AnnieXLynxModelPreloadTask$work$2.AnonymousClass3<? super T> anonymousClass3, Continuation<? super AnnieXLynxModelPreloadTask$work$2$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
