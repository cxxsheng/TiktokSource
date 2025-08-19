package X;

import com.lynx.tasm.behavior.ExceptionHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractRunnableC1907000zcF implements Runnable {
    public CallbackRunnable _d_p;
    public final ExceptionHandler a;

    public abstract void LIZ();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LIZ();
        } catch (RuntimeException e) {
            this.a.handleException(e);
        }
    }

    public AbstractRunnableC1907000zcF(ExceptionHandler exceptionHandler) {
        this.a = exceptionHandler;
    }
}
