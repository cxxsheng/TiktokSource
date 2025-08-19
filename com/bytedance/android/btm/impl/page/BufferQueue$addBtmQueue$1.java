package com.bytedance.android.btm.impl.page;

import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class BufferQueue$addBtmQueue$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BufferBtm a;

    public BufferQueue$addBtmQueue$1(BufferBtm bufferBtm) {
        this.a = bufferBtm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = BufferQueue.LIZ;
        LinkedBlockingQueue<BufferBtm> linkedBlockingQueue = BufferQueue.LJII;
        if (linkedBlockingQueue.contains(this.a)) {
            linkedBlockingQueue.remove(this.a);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1107, this.a.toString(), null, null, false, new ALambdaS934S0100000_50(this, 20), 28, null);
        }
    }
}
