package X;

import com.minigame.merge.miniapp.launchschedule.UrgentUITaskExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC496520JSl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UrgentUITaskExecutor a;

    public RunnableC496520JSl(UrgentUITaskExecutor urgentUITaskExecutor) {
        this.a = urgentUITaskExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            Runnable runnablePoll = this.a.mUrgentUIQueue.poll();
            Runnable runnable = runnablePoll;
            if (runnablePoll != null) {
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                return;
            }
        }
    }
}
