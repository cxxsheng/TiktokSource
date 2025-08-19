package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357951HBu {
    public static final C2357941HBt LIZ = new Scheduler() { // from class: X.1HBt
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.executeQuickly(runnable);
        }
    };
}
