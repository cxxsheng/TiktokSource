package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357801HBf {
    public static final C2357791HBe LIZ = new Scheduler() { // from class: X.1HBe
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.postLogicQuickly(runnable);
        }
    };
}
