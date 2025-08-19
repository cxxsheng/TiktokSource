package X;

import android.os.SystemClock;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5N, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5N {
    public volatile boolean LIZ;
    public final List<Runnable> LIZIZ = new ArrayList();
    public long LIZJ = -1;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final void LIZJ() {
        this.LIZ = true;
        this.LIZJ = SystemClock.uptimeMillis();
        System.currentTimeMillis();
        C1G59.LJIILIIL(C0GHI.LIZIZ, "ClickPublishWaiter start onStartObservers");
        if (true ^ this.LIZIZ.isEmpty()) {
            for (Runnable runnable : this.LIZIZ) {
                if (runnable != null) {
                    runnable.run();
                } else {
                    Throwable th = new Throwable();
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, "ClickPublishWaiter null observer");
                }
            }
        }
        C1G59.LJIILIIL(C0GHI.LIZIZ, "ClickPublishWaiter end onStartObservers");
    }

    public final void LIZIZ(final Function0<Unit> onStartObserver) {
        Intrinsics.checkNotNullParameter(onStartObserver, "onStartObserver");
        if (this.LIZ) {
            onStartObserver.invoke();
            return;
        }
        ((ArrayList) this.LIZIZ).add(new Runnable() { // from class: X.0Jbd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                onStartObserver.invoke();
            }
        });
    }
}
