package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* renamed from: X.0iCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractRunnableC1237530iCS<V> implements Runnable {
    public CallbackRunnable _d_p;
    public volatile int a = 0;
    public final Callable<V> b;

    public abstract void LIZ(Throwable th);

    public abstract void LIZIZ(V v);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a != 0) {
            return;
        }
        this.a = 1;
        try {
            LIZIZ(this.b.call());
            this.a = 2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.thr2.sy.com384", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(th);
            this.a = 3;
        }
    }

    public AbstractRunnableC1237530iCS(CallableC1803890wvw callableC1803890wvw) {
        this.b = callableC1803890wvw;
    }
}
