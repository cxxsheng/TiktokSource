package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public final class cl extends ci implements Thread.UncaughtExceptionHandler {
    public static WeakReference<Context> f;
    public Context d;
    public static Set<Integer> e = Collections.synchronizedSet(new HashSet());
    public static final ThreadFactory g = new ThreadFactory() { // from class: com.amap.api.col.s.cl.2
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "pama#" + this.a.getAndIncrement()) { // from class: com.amap.api.col.s.cl.2.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_amap_api_col_s_cl$2$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void com_amap_api_col_s_cl$2$1_fork_by_async_run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    };

    public static synchronized cl c() {
        return (cl) ci.a;
    }

    public static void b() {
        WeakReference<Context> weakReference = f;
        if (weakReference != null && weakReference.get() != null) {
            cj.a(f.get());
            return;
        }
        ci ciVar = ci.a;
        if (ciVar != null) {
            ciVar.a();
        }
    }

    @Override // com.amap.api.col.s.ci
    public final void a() {
        cj.a(this.d);
    }

    public cl(Context context) {
        this.d = context;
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

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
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

    public static synchronized cl a(Context context, bv bvVar) {
        if (bvVar != null) {
            if (bvVar.b() != null && !"".equals(bvVar.b())) {
                try {
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (!e.add(Integer.valueOf(bvVar.hashCode()))) {
                    return (cl) ci.a;
                }
                ci ciVar = ci.a;
                if (ciVar == null) {
                    ci.a = new cl(context);
                } else {
                    ciVar.c = false;
                }
                ci ciVar2 = ci.a;
                ciVar2.a(bvVar, ciVar2.c);
                return (cl) ci.a;
            }
            throw new bj("sdk name is invalid");
        }
        throw new bj("sdk info is null");
    }

    @Override // com.amap.api.col.s.ci
    public final void a(final bv bvVar, final boolean z) {
        try {
            ed.a().b(new ee() { // from class: com.amap.api.col.s.cl.1
                public CallbackRunnable _d_p;

                @Override // com.amap.api.col.s.ee
                public final void a() {
                    try {
                        synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                            cj.a(bvVar);
                        }
                        if (z) {
                            cm.a(cl.this.d);
                        }
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void b(bv bvVar, String str, String str2) {
        try {
            ci ciVar = ci.a;
            if (ciVar != null) {
                ciVar.a(bvVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void a(bv bvVar, String str, bj bjVar) {
        a(bvVar, str, bjVar.c(), bjVar.d(), bjVar.e(), bjVar.b());
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            ci ciVar = ci.a;
            if (ciVar != null) {
                ciVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.col.s.ci
    public final void a(bv bvVar, String str, String str2) {
        cm.a(bvVar, this.d, str2, str);
    }

    @Override // com.amap.api.col.s.ci
    public final void a(Throwable th, int i, String str, String str2) {
        cm.a(this.d, th, i, str, str2);
    }

    public static void a(bv bvVar, String str, String str2, String str3, String str4) {
        a(bvVar, str, str2, str3, "", str4);
    }

    public static void a(bv bvVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (ci.a != null) {
                ci.a.a(bvVar, O.C("path:", str, ",type:", str2, ",gsid:", str3, ",csid:", str4, ",code:", str5), "networkError");
            }
        } catch (Throwable unused) {
        }
    }
}
