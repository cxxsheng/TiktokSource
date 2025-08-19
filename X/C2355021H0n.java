package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1H0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355021H0n {
    public int LIZ = -1;
    public int LIZIZ;
    public final C2355051H0q LIZJ;
    public VelocityTracker LIZLLL;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final InterfaceC1665970tLU LJIIIZ;

    public final float LIZ(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.photoview.CustomGestureDetector", "gact2x", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getX();
        }
    }

    public final float LIZIZ(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.photoview.CustomGestureDetector", "gact2y", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getY();
        }
    }

    public final void LIZJ(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        int i = 0;
        if (action != 0) {
            boolean z = true;
            int i2 = 1;
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 6) {
                            int action2 = (motionEvent.getAction() & 65280) >> 8;
                            if (motionEvent.getPointerId(action2) == this.LIZ) {
                                if (action2 != 0) {
                                    i2 = 0;
                                }
                                this.LIZ = motionEvent.getPointerId(i2);
                                this.LJFF = motionEvent.getX(i2);
                                this.LJI = motionEvent.getY(i2);
                            }
                        }
                    } else {
                        this.LIZ = -1;
                        VelocityTracker velocityTracker = this.LIZLLL;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.LIZLLL = null;
                        }
                    }
                } else {
                    float fLIZ = LIZ(motionEvent);
                    float fLIZIZ = LIZIZ(motionEvent);
                    float f = fLIZ - this.LJFF;
                    float f2 = fLIZIZ - this.LJI;
                    if (!this.LJ) {
                        if (Math.sqrt((f * f) + (f2 * f2)) < this.LJII) {
                            z = false;
                        }
                        this.LJ = z;
                    }
                    if (this.LJ) {
                        this.LJIIIZ.LJIILJJIL(motionEvent, f, f2);
                        this.LJFF = fLIZ;
                        this.LJI = fLIZIZ;
                        VelocityTracker velocityTracker2 = this.LIZLLL;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                this.LIZ = -1;
                if (this.LJ && this.LIZLLL != null) {
                    this.LJFF = LIZ(motionEvent);
                    this.LJI = LIZIZ(motionEvent);
                    this.LIZLLL.addMovement(motionEvent);
                    this.LIZLLL.computeCurrentVelocity(1000);
                    float xVelocity = this.LIZLLL.getXVelocity();
                    float yVelocity = this.LIZLLL.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.LJIIIIZZ) {
                        this.LJIIIZ.LJIIL(this.LJFF, this.LJI, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker3 = this.LIZLLL;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.LIZLLL = null;
                }
            }
        } else {
            this.LIZ = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.LIZLLL = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.LJFF = LIZ(motionEvent);
            this.LJI = LIZIZ(motionEvent);
            this.LJ = false;
        }
        int i3 = this.LIZ;
        if (i3 != -1) {
            i = i3;
        }
        this.LIZIZ = motionEvent.findPointerIndex(i);
    }

    public C2355021H0n(Context context, C2355091H0u c2355091H0u) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LJIIIIZZ = viewConfiguration.getScaledMinimumFlingVelocity();
        this.LJII = viewConfiguration.getScaledTouchSlop();
        this.LJIIIZ = c2355091H0u;
        this.LIZJ = new C2355051H0q(context, new InterfaceC2355071H0s() { // from class: X.1H0o
            public float LIZ;
            public float LIZIZ;

            @Override // X.InterfaceC2355071H0s
            public final void LJFF(C2355051H0q c2355051H0q) {
                this.LIZJ.LJIIIZ.LJFF(c2355051H0q);
            }

            @Override // X.InterfaceC2355071H0s
            public final void LJI(C2355051H0q c2355051H0q) {
                this.LIZ = c2355051H0q.LIZIZ;
                this.LIZIZ = c2355051H0q.LIZJ;
                this.LIZJ.LJIIIZ.LJI(c2355051H0q);
            }

            @Override // X.InterfaceC2355071H0s
            public final boolean LIZ(C2355051H0q c2355051H0q) {
                float fLIZ = c2355051H0q.LIZ();
                if (!Float.isNaN(fLIZ) && !Float.isInfinite(fLIZ)) {
                    if (fLIZ >= 0.0f) {
                        InterfaceC1665970tLU interfaceC1665970tLU = this.LIZJ.LJIIIZ;
                        float f = c2355051H0q.LIZIZ;
                        float f2 = c2355051H0q.LIZJ;
                        interfaceC1665970tLU.LJIIIIZZ(fLIZ, f, f2, f - this.LIZ, f2 - this.LIZIZ);
                        this.LIZ = c2355051H0q.LIZIZ;
                        this.LIZIZ = c2355051H0q.LIZJ;
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
    }
}
