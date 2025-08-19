package X;

import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0FUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class RunnableC395080FUh implements Runnable {
    public static final RunnableC395080FUh a = new RunnableC395080FUh();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (commonSubscribePanelTask != null) {
            CommonSubscribePanelTaskManager.LIZ(commonSubscribePanelTask.LIZ, new C395010FUa(-2004, "面板任务超时", Integer.valueOf(commonSubscribePanelTask.hashCode()), true, null, 16));
        }
    }
}
