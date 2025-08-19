package X;

import Y.ACallableS406S0100000_19;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC780560Uct implements Runnable {
    public CallbackRunnable _d_p;
    public final boolean a;
    public final Runnable b;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.a) {
            try {
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
                LegoExecutor.INSTANCE.getThreadLocalUtils().clearRunQueueActions(AppContextManager.INSTANCE.getApplicationContext());
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee16.wid16.wid17", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
                throw th;
            }
        }
        Task.call(new ACallableS406S0100000_19(this, 59), Task.UI_THREAD_EXECUTOR);
    }

    public RunnableC780560Uct(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a = z;
        this.b = runnable;
    }
}
