package X;

import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1238070iDK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;

    public RunnableC1238070iDK(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
        LiveScenesInitManager.LIZIZ(this.a, null);
    }
}
