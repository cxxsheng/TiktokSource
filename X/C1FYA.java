package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.creativex.mediaimport.widget.gesture.scale.Vector2D;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYA {
    public final C1FYH LIZ;
    public boolean LIZIZ;
    public MotionEvent LIZJ;
    public MotionEvent LIZLLL;
    public final Vector2D LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;

    public final float LIZIZ() {
        if (this.LJIILIIL == -1.0f) {
            if (this.LJIIJJI == -1.0f) {
                float f = this.LJIIIZ;
                float f2 = this.LJIIJ;
                this.LJIIJJI = (float) Math.sqrt((f * f) + (f2 * f2));
            }
            float f3 = this.LJIIJJI;
            if (this.LJIIL == -1.0f) {
                float f4 = this.LJII;
                float f5 = this.LJIIIIZZ;
                this.LJIIL = (float) Math.sqrt((f4 * f4) + (f5 * f5));
            }
            this.LJIILIIL = f3 / this.LJIIL;
        }
        return this.LJIILIIL;
    }

    public final void LIZJ() {
        MotionEvent motionEvent = this.LIZJ;
        if (motionEvent != null) {
            Intrinsics.checkNotNull(motionEvent);
            motionEvent.recycle();
            this.LIZJ = null;
        }
        MotionEvent motionEvent2 = this.LIZLLL;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZLLL = null;
        }
        this.LIZIZ = false;
        this.LJIIZILJ = -1;
        this.LJIJ = -1;
        this.LJIILLIIL = false;
    }

    public C1FYA(C1FYE mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        this.LJ = new Vector2D();
    }

    public final void LIZLLL(MotionEvent motionEvent, View view) {
        MotionEvent motionEvent2 = this.LIZLLL;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
        }
        this.LIZLLL = MotionEvent.obtain(motionEvent);
        this.LJIIJJI = -1.0f;
        this.LJIIL = -1.0f;
        this.LJIILIIL = -1.0f;
        this.LJ.set(0.0f, 0.0f);
        MotionEvent motionEvent3 = this.LIZJ;
        Intrinsics.checkNotNull(motionEvent3);
        int iFindPointerIndex = motionEvent3.findPointerIndex(this.LJIIZILJ);
        int iFindPointerIndex2 = motionEvent3.findPointerIndex(this.LJIJ);
        int iFindPointerIndex3 = motionEvent.findPointerIndex(this.LJIIZILJ);
        int iFindPointerIndex4 = motionEvent.findPointerIndex(this.LJIJ);
        if (iFindPointerIndex >= 0 && iFindPointerIndex2 >= 0 && iFindPointerIndex3 >= 0 && iFindPointerIndex4 >= 0) {
            float x = motionEvent3.getX(iFindPointerIndex);
            float y = motionEvent3.getY(iFindPointerIndex);
            float x2 = motionEvent3.getX(iFindPointerIndex2);
            float y2 = motionEvent3.getY(iFindPointerIndex2);
            float x3 = motionEvent.getX(iFindPointerIndex3);
            float y3 = motionEvent.getY(iFindPointerIndex3);
            float x4 = motionEvent.getX(iFindPointerIndex4) - x3;
            float y4 = motionEvent.getY(iFindPointerIndex4) - y3;
            this.LJ.set(x4, y4);
            this.LJII = x2 - x;
            this.LJIIIIZZ = y2 - y;
            this.LJIIIZ = x4;
            this.LJIIJ = y4;
            this.LJFF = x3 + (x4 * 0.5f);
            this.LJI = y3 + (y4 * 0.5f);
            motionEvent.getEventTime();
            motionEvent3.getEventTime();
            this.LJIILJJIL = motionEvent.getPressure(iFindPointerIndex3) + motionEvent.getPressure(iFindPointerIndex4);
            this.LJIILL = motionEvent3.getPressure(iFindPointerIndex) + motionEvent3.getPressure(iFindPointerIndex2);
            return;
        }
        this.LJIILLIIL = true;
        if (this.LIZIZ) {
            this.LIZ.LIZJ(view, this);
        }
    }

    public static int LIZ(int i, int i2, MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (i3 != i2 && i3 != iFindPointerIndex) {
                return i3;
            }
        }
        return -1;
    }
}
