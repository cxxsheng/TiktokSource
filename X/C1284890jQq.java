package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284890jQq implements InterfaceRunnableC1286260jT3 {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AsyncTaskType a;
    public final /* synthetic */ Runnable b;

    @Override // X.InterfaceRunnableC1286260jT3
    public final AsyncTaskType getTaskType() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.AsyncTaskUtil$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1286230jT0.LIZ.LIZ(th, "APM_INNER_ERROR_async_task");
        }
    }

    public C1284890jQq(AsyncTaskType asyncTaskType, Runnable runnable, String str) {
        this.a = asyncTaskType;
        this.b = runnable;
    }
}
