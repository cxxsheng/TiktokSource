package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.amap.api.col.s.ee;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes41.dex */
public abstract class ef {
    public ThreadPoolExecutor a;
    public ConcurrentHashMap<ee, Future<?>> c = new ConcurrentHashMap<>();
    public ee.a b = new ee.a() { // from class: com.amap.api.col.s.ef.1
        @Override // com.amap.api.col.s.ee.a
        public final void a(ee eeVar) {
            ef.this.a(eeVar);
        }
    };

    private synchronized boolean c(ee eeVar) {
        boolean zContainsKey;
        try {
            zContainsKey = this.c.containsKey(eeVar);
        } catch (Throwable th) {
            cl.c(th, "TPool", "contain");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            zContainsKey = false;
        }
        return zContainsKey;
    }

    public final synchronized void a(ee eeVar) {
        try {
            this.c.remove(eeVar);
        } catch (Throwable th) {
            cl.c(th, "TPool", "removeQueue");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void b(ee eeVar) {
        ThreadPoolExecutor threadPoolExecutor;
        if (!c(eeVar) && (threadPoolExecutor = this.a) != null && !threadPoolExecutor.isShutdown()) {
            eeVar.e = this.b;
            try {
                Future<?> futureSubmit = this.a.submit(eeVar);
                if (futureSubmit == null) {
                    return;
                }
                a(eeVar, futureSubmit);
            } catch (RejectedExecutionException e) {
                cl.c(e, "TPool", "addTask");
            }
        }
    }

    private synchronized void a(ee eeVar, Future<?> future) {
        try {
            this.c.put(eeVar, future);
        } catch (Throwable th) {
            cl.c(th, "TPool", "addQueue");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
