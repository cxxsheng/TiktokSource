package com.bytedance.android.accessibilityLib_Core.config.remote.step;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.config.remote.step.ParseStep", f = "ParseStep.kt", i = {0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "excute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ParseStep$excute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ParseStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParseStep$excute$1(ParseStep parseStep, Continuation<? super ParseStep$excute$1> continuation) {
        super(continuation);
        this.this$0 = parseStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
