package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2384891IHk extends AbstractC2384951IHq {
    public final float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2384891IHk(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIIZZ = ViewConfiguration.get(context).getScaledEdgeSlop();
    }

    @Override // X.AbstractC2384951IHq
    public void LIZIZ(MotionEvent curr) {
        float x;
        float y;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LIZIZ(curr);
        MotionEvent motionEvent = this.LIZLLL;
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
        this.LJIIIZ = x - x2;
        this.LJIIJ = y - y2;
        float x3 = curr.getX(0);
        float y3 = curr.getY(0);
        if (curr.getPointerCount() >= 2) {
            x = curr.getX(1);
            y = curr.getY(1);
        }
        this.LJIIJJI = x - x3;
        this.LJIIL = y - y3;
    }

    public final boolean LIZJ(MotionEvent event) {
        float x;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        float f = this.LIZ.getResources().getDisplayMetrics().widthPixels;
        float f2 = this.LJIIIIZZ;
        float f3 = f - f2;
        float f4 = r1.heightPixels - f2;
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        float x2 = event.getX() - event.getRawX();
        float y = 0.0f;
        if (1 < event.getPointerCount()) {
            x = event.getX(1) + x2;
        } else {
            x = 0.0f;
        }
        float y2 = event.getY() - event.getRawY();
        if (1 < event.getPointerCount()) {
            y = event.getY(1) + y2;
        }
        if (rawX >= f2 && rawY >= f2 && rawX <= f3 && rawY <= f4) {
            z = false;
        } else {
            z = true;
        }
        if (x >= f2 && y >= f2 && x <= f3 && y <= f4) {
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
