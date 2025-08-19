package X;

import Y.ACallableS4S1201000_45;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Process;
import androidx.collection.RenamedLruCache;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.provider.FontRequest;
import androidx.core.util.Consumer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176931A1o {
    public static final RenamedLruCache<String, Typeface> LIZ = new RenamedLruCache<>(16);
    public static final TransmitThreadPoolExecutor LIZIZ;
    public static final Object LIZJ;
    public static final RenamedSimpleArrayMap<String, ArrayList<Consumer<C2176971A1s>>> LIZLLL;

    static {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: X.0Gx9
            public final String a = "fonts-androidx";
            public final int b = 10;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new TransmitThread(runnable, this.b, this.a) { // from class: X.0Gx8
                    public CallbackRunnable _d_p;
                    public final int u;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            Process.setThreadPriority(this.u);
                            super.run();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    {
                        this.u = i;
                    }
                };
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        LIZIZ = transmitThreadPoolExecutor;
        LIZJ = new Object();
        LIZLLL = new RenamedSimpleArrayMap<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0046, code lost:
    
        if (1 != 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2176971A1s LIZ(java.lang.String r8, android.content.Context r9, androidx.core.provider.FontRequest r10, int r11) throws android.content.res.Resources.NotFoundException {
        /*
            androidx.collection.RenamedLruCache<java.lang.String, android.graphics.Typeface> r0 = X.C2176931A1o.LIZ
            java.lang.Object r1 = r0.get(r8)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L10
            X.1A1s r0 = new X.1A1s
            r0.<init>(r1)
            return r0
        L10:
            r7 = 0
            androidx.core.provider.FontsContractCompat$FontFamilyResult r6 = X.C1A1Z.LIZIZ(r9, r7, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            int r0 = r6.getStatusCode()
            r5 = 1
            r4 = -3
            if (r0 == 0) goto L2a
            int r0 = r6.getStatusCode()
            if (r0 != r5) goto L41
            r5 = -2
        L24:
            X.1A1s r0 = new X.1A1s
            r0.<init>(r5)
            return r0
        L2a:
            androidx.core.provider.FontsContractCompat$FontInfo[] r3 = r6.getFonts()
            if (r3 == 0) goto L46
            int r0 = r3.length
            if (r0 == 0) goto L46
            int r2 = r3.length
            r1 = 0
        L35:
            if (r1 >= r2) goto L49
            r0 = r3[r1]
            int r5 = r0.getResultCode()
            if (r5 == 0) goto L43
            if (r5 >= 0) goto L24
        L41:
            r5 = -3
            goto L24
        L43:
            int r1 = r1 + 1
            goto L35
        L46:
            if (r5 == 0) goto L49
            goto L24
        L49:
            androidx.core.provider.FontsContractCompat$FontInfo[] r1 = r6.getFonts()
            X.1A1g r0 = X.C2176911A1m.LIZ
            android.graphics.Typeface r1 = r0.LIZIZ(r9, r7, r1, r11)
            if (r1 == 0) goto L60
            androidx.collection.RenamedLruCache<java.lang.String, android.graphics.Typeface> r0 = X.C2176931A1o.LIZ
            r0.put(r8, r1)
            X.1A1s r0 = new X.1A1s
            r0.<init>(r1)
            return r0
        L60:
            X.1A1s r0 = new X.1A1s
            r0.<init>(r4)
            return r0
        L66:
            X.1A1s r1 = new X.1A1s
            r0 = -1
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2176931A1o.LIZ(java.lang.String, android.content.Context, androidx.core.provider.FontRequest, int):X.1A1s");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1A1q] */
    public static Typeface LIZIZ(Context context, FontRequest fontRequest, int i, C0LWU c0lwu, final C2176941A1p c2176941A1p) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fontRequest.getId());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        final String strRelease = StringBuilderCache.release(sb);
        Typeface typeface = LIZ.get(strRelease);
        if (typeface != null) {
            c2176941A1p.LIZ(new C2176971A1s(typeface));
            return typeface;
        }
        Consumer<C2176971A1s> consumer = new Consumer<C2176971A1s>() { // from class: X.1A1r
            @Override // androidx.core.util.Consumer
            public final void accept(C2176971A1s c2176971A1s) {
                C2176971A1s c2176971A1s2 = c2176971A1s;
                if (c2176971A1s2 == null) {
                    c2176971A1s2 = new C2176971A1s(-3);
                }
                c2176941A1p.LIZ(c2176971A1s2);
            }
        };
        synchronized (LIZJ) {
            RenamedSimpleArrayMap<String, ArrayList<Consumer<C2176971A1s>>> renamedSimpleArrayMap = LIZLLL;
            ArrayList<Consumer<C2176971A1s>> arrayList = renamedSimpleArrayMap.get(strRelease);
            if (arrayList != null) {
                arrayList.add(consumer);
                return null;
            }
            ArrayList<Consumer<C2176971A1s>> arrayList2 = new ArrayList<>();
            arrayList2.add(consumer);
            renamedSimpleArrayMap.put(strRelease, arrayList2);
            final ACallableS4S1201000_45 aCallableS4S1201000_45 = new ACallableS4S1201000_45(strRelease, context, fontRequest, i, 1);
            Executor executor = c0lwu;
            if (c0lwu == null) {
                executor = LIZIZ;
            }
            final ?? r2 = new Consumer<C2176971A1s>() { // from class: X.1A1q
                @Override // androidx.core.util.Consumer
                public final void accept(C2176971A1s c2176971A1s) {
                    synchronized (C2176931A1o.LIZJ) {
                        RenamedSimpleArrayMap<String, ArrayList<Consumer<C2176971A1s>>> renamedSimpleArrayMap2 = C2176931A1o.LIZLLL;
                        ArrayList<Consumer<C2176971A1s>> arrayList3 = renamedSimpleArrayMap2.get(strRelease);
                        if (arrayList3 == null) {
                            return;
                        }
                        renamedSimpleArrayMap2.remove(strRelease);
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            arrayList3.get(i2).accept(c2176971A1s);
                        }
                    }
                }
            };
            final TransmitHandler transmitHandlerLIZ = C658202an.LIZ();
            executor.execute(new Runnable(transmitHandlerLIZ, aCallableS4S1201000_45, r2) { // from class: X.0rnp
                public CallbackRunnable _d_p;
                public final Callable<T> a;
                public final Consumer<T> b;
                public final Handler c;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    final T tCall;
                    try {
                        tCall = this.a.call();
                    } catch (Exception unused) {
                        tCall = null;
                    }
                    final Consumer<T> consumer2 = this.b;
                    this.c.post(new Runnable() { // from class: X.0r2Y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            consumer2.accept(tCall);
                        }
                    });
                }

                {
                    this.a = aCallableS4S1201000_45;
                    this.b = r2;
                    this.c = transmitHandlerLIZ;
                }
            });
            return null;
        }
    }
}
