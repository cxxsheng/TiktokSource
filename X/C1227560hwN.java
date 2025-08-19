package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;

/* renamed from: X.0hwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227560hwN {
    public static boolean LIZ;
    public static final RunnableC1227570hwO LIZIZ = RunnableC1227570hwO.a;

    public static void LIZ() {
        if (!LIZ) {
            return;
        }
        ThreadUtils.LIZ(LIZIZ);
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("sc_video_launch");
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.stop();
        }
        LIZ = false;
    }
}
