package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.minigame.merge.appbase.base.thread.Scheduler;

/* renamed from: X.0IwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C486810IwG {
    public static final C486800IwF LIZ = new Scheduler() { // from class: X.0IwF
        @Override // com.bytedance.minigame.merge.appbase.base.thread.Scheduler
        public final void execute(Runnable runnable) {
            BdpPool.execute(BdpTask.TaskType.IO, runnable);
        }
    };
}
