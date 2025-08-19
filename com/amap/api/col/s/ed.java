package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.amap.api.col.s.ec;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes41.dex */
public final class ed extends ef {
    public static ed c;

    public static ed a() {
        return c;
    }

    static {
        ec.a aVar = new ec.a();
        aVar.a("amap-global-threadPool");
        c = new ed(aVar.a());
    }

    public ed(ec ecVar) {
        try {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(ecVar.a(), ecVar.b(), ecVar.d(), TimeUnit.SECONDS, ecVar.c(), ecVar);
            this.a = transmitThreadPoolExecutor;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        } catch (Throwable th) {
            cl.c(th, "TPool", "ThreadPool");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
