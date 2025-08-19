package com.bytedance.android.anniex.detect.detection;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PureColorDetectionStep", f = "PureColorDetectionStep.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "execute", n = {"context", "result", "start$iv"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes6.dex */
public final class PureColorDetectionStep$execute$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PureColorDetectionStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PureColorDetectionStep$execute$1(PureColorDetectionStep pureColorDetectionStep, Continuation<? super PureColorDetectionStep$execute$1> continuation) {
        super(continuation);
        this.this$0 = pureColorDetectionStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
