package com.bytedance.android.anniex.detect.detection;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep", f = "PartialBlankDetectionStep.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_10, 119}, m = "execute", n = {"context", "resultDeferred", "start$iv"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes6.dex */
public final class PartialBlankDetectionStep$execute$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PartialBlankDetectionStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialBlankDetectionStep$execute$1(PartialBlankDetectionStep partialBlankDetectionStep, Continuation<? super PartialBlankDetectionStep$execute$1> continuation) {
        super(continuation);
        this.this$0 = partialBlankDetectionStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
