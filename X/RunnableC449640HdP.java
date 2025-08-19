package X;

import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.push.notification.NotificationShowMonitor;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC449640HdP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NotificationShowMonitor a;

    @Override // java.lang.Runnable
    public final void run() {
        if (!ToolUtils.LJJIFFI(C0HAY.LIZ)) {
            return;
        }
        C448290HbE c448290HbELIZ = C448290HbE.LIZ();
        if (c448290HbELIZ.LIZ) {
            this.a.monitorNotificationFromOthersApp();
            ActivityLifecycleObserver.getIns().addObserver(new C449610HdM(this, c448290HbELIZ));
        }
    }

    public RunnableC449640HdP(NotificationShowMonitor notificationShowMonitor) {
        this.a = notificationShowMonitor;
    }
}
