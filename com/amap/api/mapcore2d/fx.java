package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public abstract class fx implements Runnable {
    public CallbackRunnable _d_p;
    public a d;

    public interface a {
        void a(fx fxVar);

        void b(fx fxVar);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(this);
            }
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (!Thread.interrupted() && (aVar = this.d) != null) {
                aVar.b(this);
            }
        } catch (Throwable th) {
            Cdo.c(th, "ThreadTask", "run");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
