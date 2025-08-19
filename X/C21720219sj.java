package X;

import com.GlobalProxyLancet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.19sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21720219sj {
    public static volatile ExecutorC2015207oB LIZ = new ExecutorC2015207oB();
    public static volatile Executor LIZIZ;
    public static volatile ExecutorService LIZJ;

    public static void LIZ(C02K2 c02k2) {
        if (LIZJ == null) {
            synchronized (C21720219sj.class) {
                if (LIZJ == null) {
                    LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        LIZJ.execute(c02k2);
    }
}
