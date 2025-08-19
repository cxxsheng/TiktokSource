package X;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1G81, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G81 {
    public static ExecutorService LIZ;

    public static ExecutorService LIZ() {
        if (LIZ == null) {
            synchronized (C1G81.class) {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        return LIZ;
    }
}
