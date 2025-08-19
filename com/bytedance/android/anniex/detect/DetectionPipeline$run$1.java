package com.bytedance.android.anniex.detect;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.DetectionPipeline", f = "DetectorConfig.kt", i = {0, 0}, l = {165, 171}, m = "run", n = {"this", "context"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class DetectionPipeline$run$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DetectionPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionPipeline$run$1(DetectionPipeline detectionPipeline, Continuation<? super DetectionPipeline$run$1> continuation) {
        super(continuation);
        this.this$0 = detectionPipeline;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
