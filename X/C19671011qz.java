package X;

import android.graphics.Color;
import androidx.core.view.ViewCompat;

/* renamed from: X.11qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19671011qz {
    public static float[] LIZIZ(int i) {
        int i2;
        int i3;
        float f;
        float f2;
        float[] fArr = new float[3];
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (iRed > iGreen) {
            i2 = iRed;
        } else {
            i2 = iGreen;
        }
        if (iBlue > i2) {
            i2 = iBlue;
        }
        if (iRed < iGreen) {
            i3 = iRed;
        } else {
            i3 = iGreen;
        }
        if (iBlue < i3) {
            i3 = iBlue;
        }
        float f3 = i2;
        float f4 = f3 / 255.0f;
        float f5 = 0.0f;
        if (i2 != 0) {
            f = (i2 - i3) / f3;
            if (f != 0.0f) {
                float f6 = i2 - i3;
                float f7 = (i2 - iRed) / f6;
                float f8 = (i2 - iGreen) / f6;
                float f9 = (i2 - iBlue) / f6;
                if (iRed == i2) {
                    f2 = f9 - f8;
                } else if (iGreen == i2) {
                    f2 = (f7 + 2.0f) - f9;
                } else {
                    f2 = (f8 + 4.0f) - f7;
                }
                float f10 = f2 / 6.0f;
                f5 = f10 < 0.0f ? f10 + 1.0f : f10;
            }
        } else {
            f = 0.0f;
        }
        fArr[0] = f5;
        fArr[1] = f;
        fArr[2] = f4;
        return fArr;
    }

    public static int LIZ(float f, float f2, float f3) {
        int i;
        int i2;
        int i3;
        if (f2 == 0.0f) {
            i = (int) ((f3 * 255.0f) + 0.5f);
        } else {
            float fFloor = (f - ((float) Math.floor(f))) * 6.0f;
            float fFloor2 = fFloor - ((float) Math.floor(fFloor));
            float f4 = (1.0f - f2) * f3;
            float f5 = (1.0f - (f2 * fFloor2)) * f3;
            float f6 = (1.0f - (f2 * (1.0f - fFloor2))) * f3;
            int i4 = (int) fFloor;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 != 5) {
                                    i = 0;
                                } else {
                                    i = (int) ((f3 * 255.0f) + 0.5f);
                                    i2 = (int) ((f4 * 255.0f) + 0.5f);
                                    i3 = (int) ((f5 * 255.0f) + 0.5f);
                                }
                            } else {
                                i = (int) ((f6 * 255.0f) + 0.5f);
                                i2 = (int) ((f4 * 255.0f) + 0.5f);
                            }
                        } else {
                            i = (int) ((f4 * 255.0f) + 0.5f);
                            i2 = (int) ((f5 * 255.0f) + 0.5f);
                        }
                        i3 = (int) ((f3 * 255.0f) + 0.5f);
                    } else {
                        i = (int) ((f4 * 255.0f) + 0.5f);
                        i2 = (int) ((f3 * 255.0f) + 0.5f);
                        i3 = (int) ((f6 * 255.0f) + 0.5f);
                    }
                    return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
                }
                i = (int) ((f5 * 255.0f) + 0.5f);
                i2 = (int) ((f3 * 255.0f) + 0.5f);
            } else {
                i = (int) ((f3 * 255.0f) + 0.5f);
                i2 = (int) ((f6 * 255.0f) + 0.5f);
            }
            i3 = (int) ((f4 * 255.0f) + 0.5f);
            return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
        }
        i2 = i;
        i3 = i;
        return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | (i3 << 0);
    }
}
