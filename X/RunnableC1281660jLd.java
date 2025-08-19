package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1281660jLd implements Runnable, Disposable {
    public CallbackRunnable _d_p;
    public final Handler a;
    public final Runnable b;
    public final boolean c;
    public volatile boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.c) {
            QmiHandler.removeCallbacks2(this.a, this);
        }
        this.d = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.jed.arc.in.SmartHandlerScheduler$ScheduledRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            RxJavaPlugins.LIZJ(th);
        }
    }

    public RunnableC1281660jLd(Handler handler, Runnable delegate, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = handler;
        this.b = delegate;
        this.c = z;
    }
}
