package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public class eg {
    public static final eg a = new eg();
    public static final ThreadFactory d = new b();
    public final Map<String, ei> b = new HashMap();
    public final Map<String, a> c = new HashMap();
    public ExecutorService e = null;

    public static eg b() {
        return a;
    }

    public ExecutorService a() {
        try {
            ExecutorService executorService = this.e;
            if (executorService == null || executorService.isShutdown()) {
                this.e = new TransmitThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), d);
            }
        } catch (Throwable unused) {
        }
        return this.e;
    }

    public class a {
        public volatile boolean a;
        public volatile boolean b;

        public a() {
        }
    }

    /* loaded from: classes3.dex */
    public static class b implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amapD#");
            sb.append(this.a.getAndIncrement());
            return new TransmitThread(runnable, StringBuilderCache.release(sb));
        }
    }

    private boolean b(da daVar) {
        if (daVar != null && !TextUtils.isEmpty(daVar.b()) && !TextUtils.isEmpty(daVar.a())) {
            return true;
        }
        return false;
    }

    public a a(da daVar) {
        synchronized (this.c) {
            if (!b(daVar)) {
                return null;
            }
            String strA = daVar.a();
            a aVar = this.c.get(strA);
            if (aVar == null) {
                try {
                    a aVar2 = new a();
                    try {
                        this.c.put(strA, aVar2);
                    } catch (Throwable unused) {
                    }
                    aVar = aVar2;
                } catch (Throwable unused2) {
                }
            }
            return aVar;
        }
    }

    public ei a(Context context, da daVar) {
        ei eiVar;
        if (b(daVar) && context != null) {
            String strA = daVar.a();
            synchronized (this.b) {
                eiVar = this.b.get(strA);
                if (eiVar == null) {
                    try {
                        ek ekVar = new ek(context.getApplicationContext(), daVar, true);
                        try {
                            this.b.put(strA, ekVar);
                            ec.a(context, daVar);
                        } catch (Throwable unused) {
                        }
                        eiVar = ekVar;
                    } catch (Throwable unused2) {
                    }
                }
            }
            return eiVar;
        }
        return null;
    }
}
