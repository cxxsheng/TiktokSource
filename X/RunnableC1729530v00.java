package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0v00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1729530v00 implements Runnable {
    public static final RunnableC1729530v00 a = new RunnableC1729530v00();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (ComponentCallbacks2C1729540v01.a) {
            ComponentCallbacks2C1729540v01.b.clear();
        }
    }
}
