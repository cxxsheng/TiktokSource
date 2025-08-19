package com.bytedance.android.anniex.detect.snapshot;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.anniex.detect.snapshot.PixelCopyStep", f = "PixelCopyStep.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "execute", n = {"this", "captureLog"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class PixelCopyStep$execute$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PixelCopyStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelCopyStep$execute$1(PixelCopyStep pixelCopyStep, Continuation<? super PixelCopyStep$execute$1> continuation) {
        super(continuation);
        this.this$0 = pixelCopyStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
