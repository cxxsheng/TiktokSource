package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.legoImp.task.LibrarianInitTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForLegouTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;

/* renamed from: X.01IQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IQ implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            new LibrarianInitTask().run(null);
            Lazy<Set<String>> lazy = PreloadInstanceForLegouTask.a;
            Iterator<T> it = PreloadInstanceForLegouTask.a.getValue().iterator();
            if (it.hasNext()) {
                throw null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.PreloadInstanceForLegouTask$realRun$preloadSoRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }
}
