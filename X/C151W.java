package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.151W, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151W {
    public static TransmitScheduledThreadPoolExecutor LIZ;

    public static void LIZIZ(final Function0 function0) {
        if (LIZ == null) {
            LuckyDogLogger.e("ThreadPoolUtils", "worker is null, make sure has init");
        }
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = LIZ;
        if (transmitScheduledThreadPoolExecutor != null) {
            transmitScheduledThreadPoolExecutor.submit(new Runnable() { // from class: X.08Dj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        function0.invoke();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.ut.ThreadPoolUtils$runOnWorkThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        LuckyDogLogger.e("ThreadPoolUtils", "ex = " + e);
                    }
                }
            });
        }
    }

    public static ScheduledFuture LIZ(long j, Runnable runnable) {
        if (LIZ == null) {
            LuckyDogLogger.e("ThreadPoolUtils", "worker is null, make sure has init");
        }
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = LIZ;
        if (transmitScheduledThreadPoolExecutor != null) {
            return transmitScheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.MILLISECONDS);
        }
        return null;
    }
}
