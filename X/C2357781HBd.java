package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357781HBd {
    public static final C2357761HBb LIZ = new Scheduler() { // from class: X.1HBb
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onIO();
            builder.nonCancel();
            builder.runnable(runnable);
            builder.start();
        }
    };
}
