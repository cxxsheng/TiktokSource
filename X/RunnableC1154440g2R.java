package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.taskpage.newcontainer.LynxViewContainerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0g2R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1154440g2R implements Runnable {
    public static final RunnableC1154440g2R a = new RunnableC1154440g2R();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ALog.d("LynxViewContainerManager", "leavePageRunnable");
        LynxViewContainerManager.LJ();
    }
}
