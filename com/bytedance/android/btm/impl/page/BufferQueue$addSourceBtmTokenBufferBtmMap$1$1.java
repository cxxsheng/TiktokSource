package com.bytedance.android.btm.impl.page;

import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;

/* loaded from: classes47.dex */
public final class BufferQueue$addSourceBtmTokenBufferBtmMap$1$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ALambdaS174S1200000_50 a;

    public BufferQueue$addSourceBtmTokenBufferBtmMap$1$1(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        this.a = aLambdaS174S1200000_50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (BufferQueue.LJIIJ.containsKey(this.a.s0)) {
            BtmMonitor.LJFF(BtmMonitor.LIZJ, 2307, ((BufferBtm) this.a.l1).toString(), null, (PageInfo) this.a.l2, false, false, null, false, null, new ALambdaS934S0100000_50(this, 21), LivePhotoEditExperiments.DEFAULT);
        }
    }
}
