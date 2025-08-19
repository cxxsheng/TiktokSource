package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287991EaI {
    public final int LIZ;
    public boolean LIZIZ;
    public PointF LIZJ;

    public C2287991EaI(Context context) {
        int scaledTouchSlop;
        if (context != null) {
            scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        } else {
            scaledTouchSlop = 8;
        }
        this.LIZ = scaledTouchSlop;
    }

    public final void LIZ(MotionEvent ev, LynxBaseUI baseUI) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(baseUI, "baseUI");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.LIZIZ = false;
                        this.LIZJ = null;
                        return;
                    }
                    return;
                }
                PointF pointF = this.LIZJ;
                if (pointF == null) {
                    return;
                }
                if (Math.abs(pointF.x - ev.getX()) <= this.LIZ && Math.abs(pointF.y - ev.getY()) <= this.LIZ) {
                    return;
                }
                this.LIZIZ = true;
                return;
            }
            if (!this.LIZIZ && baseUI.containsPoint(ev.getX(), ev.getY())) {
                C2287981EaH.LIZ(baseUI.hitTest(ev.getX(), ev.getY()));
            }
            this.LIZIZ = false;
            this.LIZJ = null;
            return;
        }
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZJ = new PointF(ev.getX(), ev.getY());
    }
}
