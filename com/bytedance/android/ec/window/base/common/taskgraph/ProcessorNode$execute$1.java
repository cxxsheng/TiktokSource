package com.bytedance.android.ec.window.base.common.taskgraph;

import X.C1G3D;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode", f = "ProcessorNode.kt", i = {0, 0, 0, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_13, IMOptSubThreadExperiment.ALL_OPEN}, m = "execute$suspendImpl", n = {"$this", "preNode", "nodeContextMgr", "$this", "t"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes47.dex */
public final class ProcessorNode$execute$1<IN, OUT> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1G3D<IN, OUT> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessorNode$execute$1(C1G3D<IN, OUT> c1g3d, Continuation<? super ProcessorNode$execute$1> continuation) {
        super(continuation);
        this.this$0 = c1g3d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C1G3D.LJ(null, this.this$0, null, null, this);
    }
}
