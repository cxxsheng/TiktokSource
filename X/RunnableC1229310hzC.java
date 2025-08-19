package X;

import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1229310hzC implements Runnable {
    public static final RunnableC1229310hzC a = new RunnableC1229310hzC();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (C1229320hzD.LIZ) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("sc_video_click");
            if (fpsMonitorLIZ != null) {
                fpsMonitorLIZ.stop();
            }
            C1229320hzD.LIZ = false;
        }
    }
}
