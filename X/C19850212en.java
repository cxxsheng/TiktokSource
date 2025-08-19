package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19850212en {
    public static TransmitThreadPoolExecutor LIZIZ;
    public final ExecutorService LIZ = LIZ();

    public static ExecutorService LIZ() {
        if (LIZIZ == null) {
            synchronized (C19850212en.class) {
                if (LIZIZ == null) {
                    TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(6, 6, 60L, TimeUnit.SECONDS, new PriorityBlockingQueue(), new SimpleThreadFactory("downloader"));
                    LIZIZ = transmitThreadPoolExecutor;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                    } catch (ClassCastException unused) {
                    }
                }
            }
        }
        return LIZIZ;
    }
}
