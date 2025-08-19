package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYK, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYK extends C1FYL {
    public static final PointF LJIIJJI = new PointF();
    public final C1FYM LJI;
    public PointF LJII;
    public PointF LJIIIIZZ;
    public final PointF LJIIIZ;
    public PointF LJIIJ;

    public static PointF LJFF(MotionEvent motionEvent) {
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

    @Override // X.C1FYL
    public final void LJ(MotionEvent curr) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LJ(curr);
        MotionEvent motionEvent = this.LIZIZ;
        this.LJII = LJFF(curr);
        Intrinsics.checkNotNull(motionEvent);
        this.LJIIIIZZ = LJFF(motionEvent);
        if (motionEvent.getPointerCount() != curr.getPointerCount()) {
            pointF = LJIIJJI;
        } else {
            PointF pointF2 = this.LJII;
            Intrinsics.checkNotNull(pointF2);
            float f = pointF2.x;
            PointF pointF3 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(pointF3);
            float f2 = f - pointF3.x;
            PointF pointF4 = this.LJII;
            Intrinsics.checkNotNull(pointF4);
            float f3 = pointF4.y;
            PointF pointF5 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(pointF5);
            pointF = new PointF(f2, f3 - pointF5.y);
        }
        this.LJIIJ = pointF;
        PointF pointF6 = this.LJIIIZ;
        pointF6.x += pointF.x;
        pointF6.y += pointF.y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FYK(Context context, C1FYM mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LJI = mListener;
        this.LJIIIZ = new PointF();
        this.LJIIJ = new PointF();
    }

    @Override // X.C1FYL
    public final void LIZIZ(int i, MotionEvent event) {
        float x;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 0) {
            if (i == 2) {
                C1FYM c1fym = this.LJI;
                MotionEvent motionEvent = this.LIZIZ;
                float y = -1.0f;
                if (motionEvent == null) {
                    x = -1.0f;
                } else {
                    x = motionEvent.getX();
                }
                MotionEvent motionEvent2 = this.LIZIZ;
                if (motionEvent2 != null) {
                    y = motionEvent2.getY();
                }
                c1fym.onMoveBegin(this, x, y);
                this.LJFF = true;
                return;
            }
            return;
        }
        LIZLLL();
        PointF pointF = this.LJIIIZ;
        pointF.x = 0.0f;
        pointF.y = 0.0f;
        this.LIZIZ = MotionEvent.obtain(event);
        LJ(event);
    }

    @Override // X.C1FYL
    public final void LIZ(int i, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
            } else {
                if (this.LIZIZ == null) {
                    this.LIZIZ = MotionEvent.obtain(event);
                }
                LJ(event);
                if (this.LIZLLL / this.LJ <= 0.67f) {
                    return;
                }
                event.getPointerCount();
                if (!this.LJI.onMove(this)) {
                    return;
                }
                MotionEvent motionEvent = this.LIZIZ;
                Intrinsics.checkNotNull(motionEvent);
                motionEvent.recycle();
                this.LIZIZ = MotionEvent.obtain(event);
                return;
            }
        }
        this.LJI.onMoveEnd(this);
        LIZLLL();
    }
}
