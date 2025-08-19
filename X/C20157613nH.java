package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20157613nH {
    public long LIZ;
    public float LIZIZ;
    public final RunnableC20158013nL LIZJ = new Runnable() { // from class: X.13nL
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ();
        }
    };
    public final /* synthetic */ C20157413nF LIZLLL;

    public final void LIZ() {
        if (C20151413mH.LIZIZ(this.LIZLLL.LJII)) {
            this.LIZIZ = -1.0f;
        } else if (this.LIZIZ != -1.0f) {
            try {
                this.LIZIZ += C20161313ns.LIZJ(this.LIZLLL.LJII);
                this.LIZ++;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.mon.pow5", "stcusta5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        HandlerC20157313nE handlerC20157313nE = this.LIZLLL.LIZLLL;
        if (handlerC20157313nE != null) {
            handlerC20157313nE.postDelayed(this.LIZJ, PageSessionHandleDelay.DEFAULT);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13nL] */
    public C20157613nH(C20157413nF c20157413nF) {
        this.LIZLLL = c20157413nF;
    }
}
