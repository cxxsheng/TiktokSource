package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369818dJ {
    public final PointF LIZ = new PointF();
    public float LIZIZ;

    public final void onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1 && action != 2) {
                return;
            }
            double d = 2;
            this.LIZIZ += (float) Math.sqrt(((float) Math.pow(ev.getRawX() - this.LIZ.x, d)) + ((float) Math.pow(ev.getRawY() - this.LIZ.y, d)));
            this.LIZ.set(ev.getRawX(), ev.getRawY());
            return;
        }
        this.LIZ.set(ev.getRawX(), ev.getRawY());
    }
}
