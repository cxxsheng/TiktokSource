package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0z5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886910z5q {
    public static volatile ExecutorService LIZ;

    public static ExecutorService getIOExecutor() {
        if (LIZ == null) {
            synchronized (C1886910z5q.class) {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        return LIZ;
    }
}
