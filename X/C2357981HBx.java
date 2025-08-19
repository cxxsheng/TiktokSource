package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* renamed from: X.1HBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357981HBx {
    public static final C2357961HBv LIZ = new Scheduler() { // from class: X.1HBv
        @Override // com.bytedance.bdp.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.executeQuickly(runnable);
        }
    };
}
