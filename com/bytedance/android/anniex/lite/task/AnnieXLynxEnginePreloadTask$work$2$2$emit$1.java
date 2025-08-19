package com.bytedance.android.anniex.lite.task;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2$2", f = "AnnieXLynxEnginePreloadTask.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "emit", n = {"_model", "engine"}, s = {"L$0", "L$3"})
/* loaded from: classes26.dex */
public final class AnnieXLynxEnginePreloadTask$work$2$2$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnnieXLynxEnginePreloadTask$work$2.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnnieXLynxEnginePreloadTask$work$2$2$emit$1(AnnieXLynxEnginePreloadTask$work$2.AnonymousClass2<? super T> anonymousClass2, Continuation<? super AnnieXLynxEnginePreloadTask$work$2$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
