package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0SsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC739280SsV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C739260SsT a;

    public RunnableC739280SsV(C739260SsT c739260SsT) {
        this.a = c739260SsT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C735700Smj c735700Smj;
        C739290SsW c739290SsW = this.a.LIZ;
        if (c739290SsW != null && (c735700Smj = c739290SsW.LIZIZ) != null) {
            c735700Smj.LIZIZ(0L);
        }
        this.a.LIZ = null;
    }
}
