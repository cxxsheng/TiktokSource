package X;

import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1238040iDH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;

    public RunnableC1238040iDH(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final int i = this.a;
        iOExecutor.execute(new Runnable() { // from class: X.0iDI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
                LiveScenesInitManager.LIZIZ(i, null);
            }
        });
    }
}
