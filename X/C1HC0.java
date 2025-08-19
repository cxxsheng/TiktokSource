package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HC0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HC0 {
    public static final C2357971HBw LIZ = new Scheduler() { // from class: X.1HBw
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.executeQuickly(runnable);
        }
    };
}
