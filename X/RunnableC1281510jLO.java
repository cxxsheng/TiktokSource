package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0jLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1281510jLO implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public final Handler a;
    public final Runnable b;
    public volatile boolean c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        QmiHandler.removeCallbacks2(this.a, this);
        this.c = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.sch5.liv538", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            RxJavaPlugins.LIZJ(th);
        }
    }

    public RunnableC1281510jLO(Handler handler, Runnable runnable) {
        this.a = handler;
        this.b = runnable;
    }
}
