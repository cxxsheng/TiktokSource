package X;

import com.bytedance.common.graphics.GraphicsMonitor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288430jWY {
    public static boolean LIZ;
    public static ScheduledFuture<?> LIZIZ;
    public static final RunnableC1288440jWZ LIZJ = RunnableC1288440jWZ.a;

    public static double LIZ() {
        ScheduledFuture<?> scheduledFuture = LIZIZ;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (!LIZ) {
            GraphicsMonitor.init();
            GraphicsMonitor.start();
            LIZ = true;
        }
        LIZIZ = C20010613Bd.LIZ().schedule(LIZJ, 180000L, TimeUnit.MILLISECONDS);
        return GraphicsMonitor.getByteGpu();
    }
}
