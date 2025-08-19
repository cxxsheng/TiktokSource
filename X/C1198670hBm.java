package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0hBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198670hBm {
    public static final C1198670hBm LIZ = new C1198670hBm();
    public static volatile ExecutorService LIZIZ;

    public static ExecutorService LIZ() {
        if (LIZIZ == null) {
            synchronized (C1198670hBm.class) {
                if (LIZIZ == null) {
                    LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        return LIZIZ;
    }
}
