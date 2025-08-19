package X;

import android.view.Window;
import com.bytedance.android.livesdk.utils.OrientationUtils;

/* renamed from: X.0BP5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BP5 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Integer num, Integer num2) {
        if (!((Boolean) C0Q6W.m4.getValue(null, C0Q6W.LIZ[503])).booleanValue()) {
            return false;
        }
        if (num == null || (num.intValue() != 24 && num.intValue() != 23)) {
            if (num2 == null) {
                return false;
            }
            if (num2.intValue() != 14 && num2.intValue() != 13) {
                return false;
            }
        }
        return true;
    }

    public static void LIZIZ(Window window, int i, int i2) {
        int i3;
        int iLIZJ = 0;
        if ((i2 & 2) != 0) {
            i3 = 5;
        } else {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            iLIZJ = C1621630sBy.LIZJ(375.0f);
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if (window != null && OrientationUtils.LJIIL()) {
            window.setGravity(i3);
            window.setLayout(iLIZJ, i);
        }
    }
}
