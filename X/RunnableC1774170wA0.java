package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1774170wA0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1774160w9z a;

    public RunnableC1774170wA0(C1774160w9z c1774160w9z) {
        this.a = c1774160w9z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJFF = true;
        QmiHandler.removeCallbacksAndMessages2(this.a.LIZ, null);
        this.a.LJ.close();
    }
}
