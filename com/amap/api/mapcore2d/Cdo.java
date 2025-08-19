package com.amap.api.mapcore2d;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.amap.api.mapcore2d.do, reason: invalid class name */
/* loaded from: classes41.dex */
public class Cdo extends dl implements Thread.UncaughtExceptionHandler {
    public static ExecutorService e;
    public static WeakReference<Context> g;
    public Context d;
    public List<a> i;
    public static Set<Integer> f = Collections.synchronizedSet(new HashSet());
    public static final ThreadFactory h = new ThreadFactory() { // from class: com.amap.api.mapcore2d.do.2
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pama#");
            sb.append(this.a.getAndIncrement());
            return new TransmitThread(runnable, StringBuilderCache.release(sb));
        }
    };

    /* renamed from: com.amap.api.mapcore2d.do$a */
    public interface a {
        void a(Thread thread, Throwable th);
    }

    public static synchronized Cdo e() {
        return (Cdo) dl.a;
    }

    public static void c() {
        WeakReference<Context> weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            dm.b(g.get());
            return;
        }
        dl dlVar = dl.a;
        if (dlVar != null) {
            dlVar.a();
        }
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a() {
        dm.b(this.d);
    }

    public static synchronized void b() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            ExecutorService executorService = e;
            if (executorService != null) {
                executorService.shutdown();
            }
            em.a();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            if (dl.a != null) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                dl dlVar = dl.a;
                if (defaultUncaughtExceptionHandler == dlVar && (uncaughtExceptionHandler = dlVar.b) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
            }
            dl.a = null;
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static synchronized ExecutorService d() {
        ExecutorService executorService;
        try {
            executorService = e;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (executorService == null || executorService.isShutdown()) {
            e = new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), h);
        }
        return e;
    }

    private void f() {
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public Cdo(Context context, da daVar) {
        this.d = context;
        f();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        a(thread, th);
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }

    public static synchronized Cdo a(Context context, da daVar) {
        if (daVar != null) {
            if (daVar.a() != null && !"".equals(daVar.a())) {
                try {
                    new dq().a(context);
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (!f.add(Integer.valueOf(daVar.hashCode()))) {
                    return (Cdo) dl.a;
                }
                dl dlVar = dl.a;
                if (dlVar == null) {
                    dl.a = new Cdo(context, daVar);
                } else {
                    dlVar.c = false;
                }
                dl dlVar2 = dl.a;
                dlVar2.a(context, daVar, dlVar2.c);
                return (Cdo) dl.a;
            }
            throw new cp("sdk name is invalid");
        }
        throw new cp("sdk info is null");
    }

    private void a(Thread thread, Throwable th) {
        for (int i = 0; i < this.i.size() && i < 10; i++) {
            try {
                a aVar = this.i.get(i);
                if (aVar != null) {
                    aVar.a(thread, th);
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    public static void b(da daVar, String str, String str2) {
        try {
            dl dlVar = dl.a;
            if (dlVar != null) {
                dlVar.a(daVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            dl dlVar = dl.a;
            if (dlVar != null) {
                dlVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(da daVar, String str, String str2) {
        dp.b(daVar, this.d, str2, str);
    }

    public void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void a(da daVar, String str, cp cpVar) {
        if (cpVar != null) {
            a(daVar, str, cpVar.c(), cpVar.d(), cpVar.b());
        }
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(final Context context, final da daVar, final boolean z) {
        try {
            ExecutorService executorServiceD = d();
            if (executorServiceD != null && !executorServiceD.isShutdown()) {
                executorServiceD.submit(new Runnable() { // from class: com.amap.api.mapcore2d.do.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                                new dy(context, true).a(daVar);
                            }
                            if (z) {
                                dp.a(Cdo.this.d);
                            }
                        } catch (Throwable th) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                });
            }
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(Throwable th, int i, String str, String str2) {
        dp.a(this.d, th, i, str, str2);
    }

    public static void a(da daVar, String str, String str2, String str3, String str4) {
        try {
            if (dl.a != null) {
                dl.a.a(daVar, O.C("path:", str, ",type:", str2, ",gsid:", str3, ",code:", str4), "networkError");
            }
        } catch (Throwable unused) {
        }
    }
}
