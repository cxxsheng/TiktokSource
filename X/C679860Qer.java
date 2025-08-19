package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Qer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679860Qer {
    public volatile boolean LIZ;
    public final List<Runnable> LIZIZ = new ArrayList();

    public final void LIZ() {
        this.LIZ = true;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "CompilePrepareWaiter start onStartObservers");
        if (true ^ this.LIZIZ.isEmpty()) {
            for (Runnable runnable : this.LIZIZ) {
                if (runnable != null) {
                    runnable.run();
                } else {
                    Throwable th = new Throwable();
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, "CompilePrepareWaiter null observer");
                }
            }
        }
        C1G59.LJIILIIL(C0GHI.LIZIZ, "CompilePrepareWaiter end onStartObservers");
    }
}
