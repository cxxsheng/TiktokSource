package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.fx;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes41.dex */
public final class fw {
    public static fw a;
    public ExecutorService b;
    public ConcurrentHashMap<fx, Future<?>> c = new ConcurrentHashMap<>();
    public fx.a d = new fx.a() { // from class: com.amap.api.mapcore2d.fw.1
        @Override // com.amap.api.mapcore2d.fx.a
        public void a(fx fxVar) {
        }

        @Override // com.amap.api.mapcore2d.fx.a
        public void b(fx fxVar) {
            fw.this.a(fxVar, false);
        }
    };

    public static fw a(int i) {
        return new fw(i);
    }

    public fw(int i) {
        try {
            this.b = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        } catch (Throwable th) {
            Cdo.c(th, "TPool", "ThreadPool");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(fx fxVar, boolean z) {
        try {
            Future<?> futureRemove = this.c.remove(fxVar);
            if (z && futureRemove != null) {
                futureRemove.cancel(true);
            }
        } finally {
        }
    }
}
