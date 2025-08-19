package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public abstract class ee implements Runnable {
    public CallbackRunnable _d_p;
    public a e;

    public interface a {
        void a(ee eeVar);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (!Thread.interrupted() && (aVar = this.e) != null) {
                aVar.a(this);
            }
        } catch (Throwable th) {
            cl.c(th, "ThreadTask", "run");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
