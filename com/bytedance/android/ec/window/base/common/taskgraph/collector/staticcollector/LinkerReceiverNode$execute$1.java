package com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode", f = "LinkerReceiverNode.kt", i = {0, 0, 0, 0, 1}, l = {MotionEventCompat.AXIS_GENERIC_12, 26}, m = "execute$suspendImpl", n = {"$this", "input", "nodeContextMgr", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
/* loaded from: classes47.dex */
public final class LinkerReceiverNode$execute$1<T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LinkerReceiverNode<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkerReceiverNode$execute$1(LinkerReceiverNode<T> linkerReceiverNode, Continuation<? super LinkerReceiverNode$execute$1> continuation) {
        super(continuation);
        this.this$0 = linkerReceiverNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LinkerReceiverNode.LJI(this.this$0, null, null, this);
    }
}
