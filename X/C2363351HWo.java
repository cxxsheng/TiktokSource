package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: X.1HWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363351HWo {
    public final InterfaceC2363411HWu LIZ;
    public float LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ = 1;
    public float LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;
    public GestureDetector LJIILJJIL;
    public boolean LJIILL;

    public final boolean LIZ() {
        if (this.LJIILIIL != 0) {
            return true;
        }
        return false;
    }

    public C2363351HWo(Context context, GestureDetectorOnGestureListenerC2363371HWq gestureDetectorOnGestureListenerC2363371HWq) {
        this.LIZ = gestureDetectorOnGestureListenerC2363371HWq;
        this.LJIIIZ = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.LIZLLL = true;
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1HWn
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onDoubleTap(MotionEvent motionEvent) {
                        this.a.LJIIJJI = motionEvent.getX();
                        this.a.LJIIL = motionEvent.getY();
                        this.a.LJIILIIL = 1;
                        return true;
                    }
                }, null);
            }
            if (i > 22) {
                this.LJ = true;
            }
        }
    }
}
