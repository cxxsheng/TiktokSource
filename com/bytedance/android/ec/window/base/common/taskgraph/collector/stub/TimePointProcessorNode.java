package com.bytedance.android.ec.window.base.common.taskgraph.collector.stub;

import X.C1G3A;
import X.C1G3D;
import X.C1G3J;
import com.GlobalProxyLancet;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TimePointProcessorNode<IN, OUT> extends C1G3D<IN, OUT> {
    public final C1G3J<IN, OUT> LJII;
    public final C1G3A<IN, OUT> LJIIIIZZ;
    public final AtomicReference<OUT> LJIIIZ;
    public final Semaphore LJIIJ;

    public TimePointProcessorNode() {
        throw null;
    }

    public final void LJI() {
        C1G3A<IN, OUT> c1g3a = this.LJIIIIZZ;
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 34);
        c1g3a.getClass();
        c1g3a.b = aLambdaS934S0100000_50;
        c1g3a.c.release();
    }

    public TimePointProcessorNode(C1G3J timePointNodeId) {
        C1G3A<IN, OUT> c1g3a = new C1G3A<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        Intrinsics.checkNotNullParameter(timePointNodeId, "timePointNodeId");
        super(timePointNodeId, c1g3a, null);
        this.LJII = timePointNodeId;
        this.LJIIIIZZ = c1g3a;
        this.LJIIIZ = new AtomicReference<>();
        this.LJIIJ = new Semaphore(0);
    }
}
