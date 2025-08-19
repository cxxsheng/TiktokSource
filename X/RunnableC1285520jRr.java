package X;

import com.bytedance.apm.thread.AsyncEventManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1285520jRr implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        final C1284640jQR c1284640jQRLIZJ = C1284640jQR.LIZJ();
        c1284640jQRLIZJ.getClass();
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jSF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1284640jQRLIZJ.LJIIIIZZ = false;
            }
        });
    }
}
