package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC568690MCa implements Runnable, Disposable {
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
            CatcherTrace.reportThrowable(th, "c.b.a.l.sc.api.ut.opt12", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            RxJavaPlugins.LIZJ(th);
        }
    }

    public RunnableC568690MCa(Handler handler, Runnable delegate) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = handler;
        this.b = delegate;
    }
}
