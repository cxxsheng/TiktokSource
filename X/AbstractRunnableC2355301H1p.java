package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;
import pl.droidsonroids.gif.GifDrawable;

/* renamed from: X.1H1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractRunnableC2355301H1p implements Runnable {
    public CallbackRunnable _d_p;
    public final GifDrawable a;

    public abstract void LIZ();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.a.g.LJIIL()) {
                LIZ();
            }
        } catch (Throwable th) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(ThreadMethodProxy.currentThread(), th);
            }
            throw th;
        }
    }

    public AbstractRunnableC2355301H1p(GifDrawable gifDrawable) {
        this.a = gifDrawable;
    }
}
