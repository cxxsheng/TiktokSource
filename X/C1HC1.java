package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HC1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HC1 {
    public static final C2357991HBy LIZ = new Scheduler() { // from class: X.1HBy
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.runOnMain(runnable);
        }
    };
}
