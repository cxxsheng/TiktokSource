package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A16, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A16 {
    public static volatile ExecutorService LIZ;
    public static TransmitThreadPoolExecutor LIZIZ;

    public static synchronized ExecutorService LIZIZ() {
        ExecutorService executorService;
        if (LIZ != null) {
            executorService = LIZ;
        } else {
            if (LIZIZ == null) {
                LIZIZ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
            }
            executorService = LIZIZ;
        }
        return executorService;
    }

    public static synchronized void LIZ(Runnable runnable) {
        LIZIZ().submit(runnable);
    }
}
