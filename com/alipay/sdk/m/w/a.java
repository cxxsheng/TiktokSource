package com.alipay.sdk.m.w;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.n;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class a {
    public static ConcurrentHashMap<Integer, Pair<Long, ?>> g;
    public static ExecutorService h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(16);

    /* renamed from: com.alipay.sdk.m.w.a$a, reason: collision with other inner class name */
    public interface InterfaceC0034a<T, R> {
        R a(T t2);
    }

    public static synchronized void a() {
        g = null;
    }

    public static Context a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getApplicationContext();
    }

    public static synchronized void a(int i, Object obj) {
        if (g == null) {
            g = new ConcurrentHashMap<>();
        }
        g.put(Integer.valueOf(i), new Pair<>(Long.valueOf(SystemClock.elapsedRealtime()), obj));
    }

    public static Pair<Boolean, ?> a(int i, TimeUnit timeUnit, long j) {
        ConcurrentHashMap<Integer, Pair<Long, ?>> concurrentHashMap = g;
        if (concurrentHashMap == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Pair<Long, ?> pair = concurrentHashMap.get(Integer.valueOf(i));
        if (pair == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Long l = (Long) pair.first;
        Object obj = pair.second;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() <= TimeUnit.MILLISECONDS.convert(j, timeUnit)) {
            return new Pair<>(Boolean.TRUE, obj);
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00bf: INVOKE (r5 I:com.alipay.sdk.m.s.a), (r4 I:java.lang.String), (r0 I:java.lang.String), (r6 I:java.lang.Throwable) STATIC call: com.alipay.sdk.m.k.a.a(com.alipay.sdk.m.s.a, java.lang.String, java.lang.String, java.lang.Throwable):void A[MD:(com.alipay.sdk.m.s.a, java.lang.String, java.lang.String, java.lang.Throwable):void (m)] (LINE:168165567), block:B:21:0x00a0 */
    public static <T> T a(int i, long j, TimeUnit timeUnit, InterfaceC0034a<Object, Boolean> interfaceC0034a, Callable<T> callable, boolean z, long j2, TimeUnit timeUnit2, com.alipay.sdk.m.s.a aVar, boolean z2) {
        com.alipay.sdk.m.s.a aVarA;
        T tCall;
        try {
            Pair<Boolean, ?> pairA = a(i, timeUnit, j);
            if (((Boolean) pairA.first).booleanValue() && interfaceC0034a.a(pairA.second).booleanValue()) {
                e.d("getC", i + " got " + pairA.second);
                return (T) pairA.second;
            }
            if (z2 && n.h()) {
                com.alipay.sdk.m.k.a.b(aVar, "biz", "ch_get_main", "" + i);
                e.d("getC", i + " skip");
                tCall = null;
            } else {
                if (z) {
                    tCall = h.submit(callable).get(j2, timeUnit2);
                } else {
                    tCall = callable.call();
                }
                a(i, tCall);
            }
            e.d("getC", i + " new " + tCall);
            return tCall;
        } catch (Throwable th) {
            e.a("CDT", "ch_get_e|" + i, th);
            com.alipay.sdk.m.k.a.a(aVarA, "biz", "ch_get_e|" + i, th);
            e.d("getC", i + " err");
            return null;
        }
    }
}
