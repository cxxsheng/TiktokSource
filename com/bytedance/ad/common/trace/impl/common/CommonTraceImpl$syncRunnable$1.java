package com.bytedance.ad.common.trace.impl.common;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS853S0100000_22;

/* loaded from: classes16.dex */
public final class CommonTraceImpl$syncRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommonTraceImpl a;

    public CommonTraceImpl$syncRunnable$1(CommonTraceImpl commonTraceImpl) {
        this.a = commonTraceImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJII(new ALambdaS853S0100000_22(this, 3));
    }
}
