package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20155913n0 {
    public long LIZ;
    public float LIZIZ;
    public final RunnableC20156613n7 LIZJ = new Runnable() { // from class: X.13n7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZ();
        }
    };
    public final /* synthetic */ C20153113mY LIZLLL;

    public final void LIZ() {
        C20153113mY c20153113mY = this.LIZLLL;
        if (!c20153113mY.LJFF.LIZ) {
            return;
        }
        if (C20151413mH.LIZIZ(c20153113mY.LJI)) {
            this.LIZIZ = -1.0f;
        } else if (this.LIZIZ != -1.0f) {
            try {
                this.LIZIZ += C20161313ns.LIZJ(this.LIZLLL.LJI);
                this.LIZ++;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.app1.pow10", "stcusta5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C20153113mY c20153113mY2 = this.LIZLLL;
        c20153113mY2.LJ.postDelayed(this.LIZJ, c20153113mY2.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13n7] */
    public C20155913n0(C20153113mY c20153113mY) {
        this.LIZLLL = c20153113mY;
    }
}
