package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVR extends C0DVU {
    public final C0DVT LIZJ;
    public PointF LIZLLL;
    public PointF LJ;
    public final PointF LJFF;

    public C0DVR(C0DVS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        this.LJFF = new PointF();
    }

    public static PointF LIZ(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        float f = pointerCount;
        return new PointF(x / f, y / f);
    }

    public final void LIZIZ(MotionEvent event) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(event, "event");
        MotionEvent motionEvent = this.LIZIZ;
        if (motionEvent != null) {
            this.LJ = LIZ(motionEvent);
            this.LIZLLL = LIZ(event);
            if (motionEvent.getPointerCount() != event.getPointerCount()) {
                z = true;
            } else {
                z = false;
            }
            PointF pointF = this.LJFF;
            float f5 = 0.0f;
            if (z) {
                f3 = 0.0f;
            } else {
                PointF pointF2 = this.LIZLLL;
                if (pointF2 != null) {
                    f = pointF2.x;
                } else {
                    f = 0.0f;
                }
                PointF pointF3 = this.LJ;
                if (pointF3 != null) {
                    f2 = pointF3.x;
                } else {
                    f2 = 0.0f;
                }
                f3 = f - f2;
            }
            pointF.x = f3;
            if (!z) {
                PointF pointF4 = this.LIZLLL;
                if (pointF4 != null) {
                    f4 = pointF4.y;
                } else {
                    f4 = 0.0f;
                }
                PointF pointF5 = this.LJ;
                if (pointF5 != null) {
                    f5 = pointF5.y;
                }
                f5 = f4 - f5;
            }
            pointF.y = f5;
        }
    }
}
