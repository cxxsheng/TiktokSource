package X;

import android.graphics.Color;
import androidx.core.graphics.ColorUtils;

/* renamed from: X.1Bjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217421Bjl {
    public static int LIZJ(int i, int i2) {
        if (i < 1) {
            i = 1;
        }
        if (i2 < 1) {
            i2 = 1;
        }
        if (i >= 6 || i2 >= 6) {
            return 0;
        }
        return C2217571Bk0.LIZIZ[i - 1][i2 - 1].intValue();
    }

    public static final int LIZ(float f, int i, int i2) {
        if (i < 1) {
            i = 1;
        }
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = 0;
        if (i >= 6 || i2 >= 6) {
            return 0;
        }
        if (f == 1.0f) {
            Integer[][] numArr = C2217571Bk0.LIZ;
            return C2217571Bk0.LIZ[i - 1][i2 - 1].intValue();
        }
        Integer[][] numArr2 = C2217571Bk0.LIZ;
        int iIntValue = C2217571Bk0.LIZ[i - 1][i2 - 1].intValue();
        int iAlpha = (int) (Color.alpha(iIntValue) * f);
        if (iAlpha >= 0) {
            if (iAlpha > 255) {
                i3 = 255;
                iAlpha = i3;
            }
        } else {
            iAlpha = i3;
        }
        return ColorUtils.setAlphaComponent(iIntValue, iAlpha);
    }
}
