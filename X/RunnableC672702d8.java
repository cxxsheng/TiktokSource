package X;

import android.content.Context;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.02d8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC672702d8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        PerfLockBooster.doCPUScheduleOptimize(this.a, 19, 1, 0);
    }

    public RunnableC672702d8(Context context) {
        this.a = context;
    }
}
