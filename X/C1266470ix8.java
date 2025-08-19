package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0ix8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266470ix8 {
    public static final ConcurrentLinkedQueue<Runnable> LIZ = new ConcurrentLinkedQueue<>();

    public static void LIZ(Application application) {
        Runnable runnablePoll;
        if (C1265990iwM.LIZIZ == null) {
            synchronized (C1265990iwM.class) {
                if (C1265990iwM.LIZIZ == null) {
                    C1265990iwM.LIZIZ = new C1265990iwM(application);
                }
            }
        }
        while (true) {
            try {
                ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = LIZ;
                if (!concurrentLinkedQueue.isEmpty() && (runnablePoll = concurrentLinkedQueue.poll()) != null) {
                    runnablePoll.run();
                } else {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.ReparoNpth", "in", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
    }
}
