package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910670ZhG implements Runnable {
    public static final RunnableC910670ZhG a = new RunnableC910670ZhG();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C910620ZhB c910620ZhB = C910620ZhB.a;
        c910620ZhB.LJ("timeout");
        if (C910620ZhB.b.LIZJ() && !c910620ZhB.LIZLLL()) {
            C910620ZhB.s = Boolean.TRUE;
            C910620ZhB.LJFF();
        } else {
            c910620ZhB.LJII();
        }
    }
}
