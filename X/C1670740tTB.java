package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0tTB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670740tTB {
    public final InterfaceC1670770tTE LIZ;
    public float LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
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

    public C1670740tTB(FragmentActivity fragmentActivity, C1670720tT9 c1670720tT9) {
        this.LIZ = c1670720tT9;
        this.LJIIIZ = ViewConfiguration.get(fragmentActivity).getScaledTouchSlop() * 2;
        fragmentActivity.getResources();
        this.LJIIJ = 1;
        int i = fragmentActivity.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.LIZLLL = true;
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = new GestureDetector(fragmentActivity, new GestureDetector.SimpleOnGestureListener() { // from class: X.0tTD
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
