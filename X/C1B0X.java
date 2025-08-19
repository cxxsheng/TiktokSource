package X;

import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointUpdate;

/* renamed from: X.1B0X, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0X {
    public static final int LIZ(BreakPointUpdate breakPointUpdate) {
        int i;
        if (breakPointUpdate == null) {
            return 1;
        }
        BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
        C1758760vl9 c1758760vl9LJFF = C1FFC.LIZIZ.LJFF(horizontalBreakPoint);
        int i2 = horizontalBreakPoint.LIZIZ.LIZ;
        if (c1758760vl9LJFF != null) {
            i = c1758760vl9LJFF.LIZIZ;
        } else {
            i = 1;
        }
        return Math.max(i2 / i, 1);
    }
}
