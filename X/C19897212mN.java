package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.12mN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19897212mN {
    public final ExecutorService LIZ;

    public C19897212mN(ExecutorService executorService) {
        this.LIZ = executorService;
    }

    public final void LIZ(final Runnable runnable) {
        ExecutorService executorService = this.LIZ;
        if (executorService != null) {
            executorService.execute(new Runnable(runnable) { // from class: X.12mM
                public static final Object b = new Object();
                public CallbackRunnable _d_p;
                public final Runnable a;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (b) {
                        Runnable runnable2 = this.a;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                }

                {
                    this.a = runnable;
                }
            });
        }
    }
}
