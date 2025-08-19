package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.0iqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262440iqd {
    public final Map<String, C1262460iqf> LIZIZ = new ConcurrentHashMap();
    public final Map<String, InterfaceC1262480iqh> LIZJ = new ConcurrentHashMap();
    public final ScheduledExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(2);

    public static void LIZ(Throwable th, C1262450iqe c1262450iqe) {
        String str;
        if (c1262450iqe != null) {
            str = c1262450iqe.LIZ;
        } else {
            str = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task ");
        sb.append(str);
        sb.append(" execution failed: ");
        sb.append(th.getMessage());
        C1261240ioh.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
    }
}
