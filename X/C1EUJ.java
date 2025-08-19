package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1EUJ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EUJ implements GestureDetector.OnDoubleTapListener {
    public C1EUK a;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public C1EUJ(C1EUK c1euk) {
        this.a = c1euk;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C1EUK c1euk = this.a;
        if (c1euk == null || c1euk.LJII() == null) {
            return false;
        }
        this.a.getClass();
        this.a.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        C1EUK c1euk = this.a;
        if (c1euk == null) {
            return false;
        }
        try {
            float fLJIIIIZZ = c1euk.LJIIIIZZ();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            C1EUK c1euk2 = this.a;
            float f = c1euk2.e;
            if (fLJIIIIZZ < f) {
                c1euk2.LJIIIZ(f, x, y, true);
                return true;
            }
            if (fLJIIIIZZ >= f) {
                float f2 = c1euk2.f;
                if (fLJIIIIZZ < f2) {
                    c1euk2.LJIIIZ(f2, x, y, true);
                    return true;
                }
            }
            c1euk2.LJIIIZ(c1euk2.d, x, y, true);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.pho1.def33", "odou1tap", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }
}
