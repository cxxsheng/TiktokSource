package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1EUL, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EUL implements ScaleGestureDetector.OnScaleGestureListener {
    public final float a;
    public final float b;
    public final ScaleGestureDetector c;
    public final C1EUO d;
    public VelocityTracker e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public int j = -1;
    public int k;
    public boolean l;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.l = true;
        return true;
    }

    public final float LIZ(MotionEvent motionEvent) {
        try {
            return MotionEventCompat.getX(motionEvent, this.k);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.pho1.sca22", "gact2x", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getX();
        }
    }

    public final float LIZIZ(MotionEvent motionEvent) {
        try {
            return MotionEventCompat.getY(motionEvent, this.k);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.pho1.sca22", "gact2y", "java/lang/Exception", ProfileManager.VERSION);
            return motionEvent.getY();
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
            this.d.LIZLLL(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }
        return false;
    }

    public C1EUL(Context context, C1EUO c1euo) {
        this.c = new ScaleGestureDetector(context, this);
        this.d = c1euo;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.a = viewConfiguration.getScaledTouchSlop();
    }
}
