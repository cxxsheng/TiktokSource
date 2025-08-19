package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0zT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1901300zT3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC1901300zT3(Function0 function0) {
        this.a = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.exe.MonitorExecutor$post$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }
}
