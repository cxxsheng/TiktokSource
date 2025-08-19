package X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9E, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O9E implements RecyclerView.OnItemTouchListener {
    public VelocityTracker a;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void LIZ() {
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker != null) {
            velocityTracker.clear();
            VelocityTracker velocityTracker2 = this.a;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.a = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        Math.log(((-((int) e.getX())) / 100.0d) + 1.0d);
        int action = e.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    LIZ();
                    return;
                }
            } else {
                return;
            }
        }
        LIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        int x = (int) e.getX();
        int y = (int) e.getY();
        int action = e.getAction();
        if (action != 0) {
            if (action != 2) {
                LIZ();
            } else {
                if (this.a == null) {
                    this.a = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.a;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(e);
                }
                VelocityTracker velocityTracker2 = this.a;
                if (velocityTracker2 != null) {
                    velocityTracker2.computeCurrentVelocity(1000);
                    int iAbs = (int) Math.abs(velocityTracker2.getXVelocity());
                    int iAbs2 = (int) Math.abs(velocityTracker2.getYVelocity());
                    int iAbs3 = Math.abs(x);
                    int iAbs4 = Math.abs(y);
                    if (Math.abs(iAbs) < 500 || iAbs <= iAbs2) {
                        if (iAbs3 <= iAbs4 || iAbs3 <= 0) {
                            return false;
                        }
                        throw null;
                    }
                    throw null;
                }
            }
            return false;
        }
        throw null;
    }
}
