package com.bytedance.android.bst.impl.inner;

import X.C1F21;
import X.C2304101F0r;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class AlogUploadService$init$timerTask$1 extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AlogUploadService b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 27);
            TransmitHandler transmitHandler = ExtKt.LIZ;
            C2304101F0r c2304101F0r = C2304101F0r.LJ;
            C1F21 c1f21 = new C1F21(aLambdaS881S0100000_50);
            c2304101F0r.getClass();
            C2304101F0r.LIZIZ(c1f21);
        } finally {
            StackCarrier.restore(this);
        }
    }

    public AlogUploadService$init$timerTask$1(AlogUploadService alogUploadService) {
        this.b = alogUploadService;
    }
}
