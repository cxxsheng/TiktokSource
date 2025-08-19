package X;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.plugin.mira.MomentListenerHelper$4;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Fjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2319451Fjw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2319431Fju a;

    @Override // java.lang.Runnable
    public final void run() {
        if (!C2319461Fjx.LIZ().LIZIZ) {
            C2319721FkN.LJI("trigger fetch plugin configs in idle for app is foreground now (Polling every 30 minutes)", true);
            this.a.getClass();
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new MomentListenerHelper$4());
            transaction.commit();
        } else {
            C2319721FkN.LJI("don't fetch plugin configs until app into foreground (Polling every 30 minutes)", true);
            this.a.LJ = true;
        }
        this.a.LIZ.postDelayed(this, 1800000L);
    }

    public RunnableC2319451Fjw(C2319431Fju c2319431Fju) {
        this.a = c2319431Fju;
    }
}
