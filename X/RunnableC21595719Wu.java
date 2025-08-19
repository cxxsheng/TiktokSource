package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21595719Wu implements Runnable {
    public static final RunnableC21595719Wu a = new RunnableC21595719Wu();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = C21594919Wm.LIZIZ;
        Math.abs((System.currentTimeMillis() - C21594919Wm.LIZ) - 15000);
        C21594919Wm.LIZIZ(15000L);
        C21594919Wm.LIZ = System.currentTimeMillis();
        TransmitHandler transmitHandler2 = C21594919Wm.LIZIZ;
        RunnableC21595719Wu runnableC21595719Wu = C21594919Wm.LIZJ;
        QmiHandler.removeCallbacks2(transmitHandler2, runnableC21595719Wu);
        transmitHandler2.postDelayed(runnableC21595719Wu, 15000L);
    }
}
