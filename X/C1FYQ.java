package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYQ, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FYQ extends C1FYL {
    public final float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FYQ(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJI = ViewConfiguration.get(context).getScaledEdgeSlop();
    }

    @Override // X.C1FYL
    public void LJ(MotionEvent curr) {
        float x;
        float y;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LJ(curr);
        MotionEvent motionEvent = this.LIZIZ;
        Intrinsics.checkNotNull(motionEvent);
        float x2 = motionEvent.getX(0);
        float y2 = motionEvent.getY(0);
        if (motionEvent.getPointerCount() >= 2) {
            x = motionEvent.getX(1);
            y = motionEvent.getY(1);
        } else {
            x = 0.0f;
            y = 0.0f;
        }
        this.LJII = x - x2;
        this.LJIIIIZZ = y - y2;
        float x3 = curr.getX(0);
        float y3 = curr.getY(0);
        if (curr.getPointerCount() >= 2) {
            x = curr.getX(1);
            y = curr.getY(1);
        }
        this.LJIIIZ = x - x3;
        this.LJIIJ = y - y3;
    }

    public final boolean LJFF(MotionEvent event) {
        float x;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        float f = this.LIZ.getResources().getDisplayMetrics().widthPixels;
        float f2 = this.LJI;
        float f3 = f - f2;
        float f4 = r1.heightPixels - f2;
        float f5 = this.LJIIJJI;
        float f6 = f2 - f5;
        float f7 = f3 + f5;
        float f8 = f4 + f5;
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        float x2 = event.getX() - event.getRawX();
        float y = 0.0f;
        if (1 < event.getPointerCount()) {
            x = event.getX(1) - x2;
        } else {
            x = 0.0f;
        }
        float y2 = event.getY() - event.getRawY();
        if (1 < event.getPointerCount()) {
            y = event.getY(1) - y2;
        }
        if (rawX >= f6 && rawY >= f6 && rawX <= f7 && rawY <= f8) {
            z = false;
        } else {
            z = true;
        }
        if (x >= f6 && y >= f6 && x <= f7 && y <= f8) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            return z2 ? true : true;
        }
        if (z2) {
            return true;
        }
        return false;
    }
}
