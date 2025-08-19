package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312411FWq extends AbstractC2312421FWr {
    public static final PointF LJIIIZ = new PointF();
    public final InterfaceC2312431FWs LJFF;
    public PointF LJI;
    public PointF LJII;
    public final PointF LJIIIIZZ;

    public static PointF LIZJ(MotionEvent motionEvent) {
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

    public final void LIZLLL(MotionEvent curr) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(curr, "curr");
        MotionEvent motionEvent = this.LIZ;
        MotionEvent motionEvent2 = this.LIZIZ;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZIZ = null;
        }
        this.LIZIZ = MotionEvent.obtain(curr);
        curr.getEventTime();
        Intrinsics.checkNotNull(motionEvent);
        motionEvent.getEventTime();
        this.LIZJ = curr.getPressure(curr.getActionIndex());
        this.LIZLLL = motionEvent.getPressure(motionEvent.getActionIndex());
        MotionEvent motionEvent3 = this.LIZ;
        this.LJI = LIZJ(curr);
        Intrinsics.checkNotNull(motionEvent3);
        this.LJII = LIZJ(motionEvent3);
        if (motionEvent3.getPointerCount() != curr.getPointerCount()) {
            pointF = LJIIIZ;
        } else {
            PointF pointF2 = this.LJI;
            Intrinsics.checkNotNull(pointF2);
            float f = pointF2.x;
            PointF pointF3 = this.LJII;
            Intrinsics.checkNotNull(pointF3);
            float f2 = f - pointF3.x;
            PointF pointF4 = this.LJI;
            Intrinsics.checkNotNull(pointF4);
            float f3 = pointF4.y;
            PointF pointF5 = this.LJII;
            Intrinsics.checkNotNull(pointF5);
            pointF = new PointF(f2, f3 - pointF5.y);
        }
        PointF pointF6 = this.LJIIIIZZ;
        pointF6.x += pointF.x;
        pointF6.y += pointF.y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2312411FWq(Context context, C2312391FWo mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LJFF = mListener;
        this.LJIIIIZZ = new PointF();
        new PointF();
    }
}
