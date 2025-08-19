package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20302414Pj {
    public static InterfaceC20301914Pe LIZ;
    public static InterfaceC20302614Pl LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(String str) {
        if (!LIZJ) {
            return;
        }
        ConcurrentHashMap<String, C20301814Pd> concurrentHashMap = C20302314Pi.LIZ;
        if (concurrentHashMap.get(str) == null) {
            C20301814Pd c20301814Pd = new C20301814Pd(str);
            System.nanoTime();
            concurrentHashMap.put(str, c20301814Pd);
        }
    }

    public static void LIZIZ(String str) {
        final C20301814Pd c20301814PdRemove;
        if (LIZJ && (c20301814PdRemove = C20302314Pi.LIZ.remove(str)) != null) {
            System.nanoTime();
            C20302514Pk c20302514Pk = C20302514Pk.LIZIZ;
            Runnable runnable = new Runnable() { // from class: X.14Pg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (c20301814PdRemove) {
                        InterfaceC20301914Pe interfaceC20301914Pe = C20302414Pj.LIZ;
                        if (interfaceC20301914Pe != null) {
                            interfaceC20301914Pe.LIZ(c20301814PdRemove);
                        }
                    }
                }
            };
            c20302514Pk.getClass();
            if (C20302514Pk.LIZ == null) {
                C20302514Pk.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
            }
            ScheduledExecutorService scheduledExecutorService = C20302514Pk.LIZ;
            if (scheduledExecutorService == null) {
                Intrinsics.throwNpe();
            }
            scheduledExecutorService.submit(runnable);
        }
    }
}
