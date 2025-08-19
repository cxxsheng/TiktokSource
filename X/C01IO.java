package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForLegouTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01IO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IO implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Iterator<T> it = PreloadInstanceForLegouTask.d.getValue().iterator();
            if (!it.hasNext()) {
                Iterator<T> it2 = PreloadInstanceForLegouTask.c.getValue().iterator();
                if (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Intrinsics.checkNotNull(null);
                    ((Number) pair.getSecond()).intValue();
                    throw null;
                }
                return;
            }
            Pair pair2 = (Pair) it.next();
            Intrinsics.checkNotNull(null);
            ((Number) pair2.getSecond()).intValue();
            throw null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.PreloadInstanceForLegouTask$realRun$preloadSettingsRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }
}
