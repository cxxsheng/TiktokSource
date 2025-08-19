package X;

import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.PageSwipeDirection;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0V4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC796070V4o {
    public int LIZ = PageSwipeDirection.PAGE_SWIPE_DIRECTION_IDLE.getDirection();
    public int LIZIZ;
    public int LIZJ;

    public abstract void LIZ(int i);

    public abstract void LIZJ(float f, int i, int i2, int i3);

    public final void LIZIZ(float f, int i) {
        int direction;
        int i2 = i + 1;
        if (i != this.LIZIZ) {
            this.LIZIZ = i;
            this.LIZJ = 0;
            int direction2 = PageSwipeDirection.PAGE_SWIPE_DIRECTION_IDLE.getDirection();
            this.LIZ = direction2;
            LIZJ(f, i, i2, direction2);
            return;
        }
        if (this.LIZ == PageSwipeDirection.PAGE_SWIPE_DIRECTION_IDLE.getDirection()) {
            if (MathKt__MathJVMKt.roundToInt(f) == 0) {
                direction = PageSwipeDirection.PAGE_SWIPE_DIRECTION_LEFT.getDirection();
            } else {
                direction = PageSwipeDirection.PAGE_SWIPE_DIRECTION_RIGHT.getDirection();
            }
            this.LIZ = direction;
        }
        LIZJ(f, i, i2, this.LIZ);
    }
}
