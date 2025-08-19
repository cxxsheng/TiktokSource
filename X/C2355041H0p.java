package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1H0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355041H0p implements InterfaceC2355071H0s {
    public final float LIZ;
    public final float LIZIZ;
    public final C2355051H0q LIZJ;
    public final InterfaceC1665970tLU LIZLLL;
    public VelocityTracker LJ;
    public boolean LJFF;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ = -1;
    public int LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;

    @Override // X.InterfaceC2355071H0s
    public final void LJFF(C2355051H0q c2355051H0q) {
        this.LIZLLL.LJFF(c2355051H0q);
    }

    @Override // X.InterfaceC2355071H0s
    public final void LJI(C2355051H0q c2355051H0q) {
        this.LIZLLL.LJI(c2355051H0q);
    }

    public final float LIZIZ(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.LJIIIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.pho1.sca22", "gact2x", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getX();
        }
    }

    public final float LIZJ(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.LJIIIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.pho1.sca22", "gact2y", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getY();
        }
    }

    @Override // X.InterfaceC2355071H0s
    public final boolean LIZ(C2355051H0q c2355051H0q) {
        float fLIZ = c2355051H0q.LIZ();
        if (!Float.isNaN(fLIZ) && !Float.isInfinite(fLIZ)) {
            InterfaceC1665970tLU interfaceC1665970tLU = this.LIZLLL;
            float f = c2355051H0q.LIZIZ;
            float f2 = c2355051H0q.LIZJ;
            interfaceC1665970tLU.LJIIIIZZ(fLIZ, f, f2, f - this.LJIIJ, f2 - this.LJIIJJI);
            this.LJIIJ = c2355051H0q.LIZIZ;
            this.LJIIJJI = c2355051H0q.LIZJ;
            return true;
        }
        return false;
    }

    public C2355041H0p(Context context, InterfaceC1665970tLU interfaceC1665970tLU) {
        this.LIZJ = new C2355051H0q(context, this);
        this.LIZLLL = interfaceC1665970tLU;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LIZIZ = viewConfiguration.getScaledMinimumFlingVelocity();
        this.LIZ = viewConfiguration.getScaledTouchSlop();
    }
}
