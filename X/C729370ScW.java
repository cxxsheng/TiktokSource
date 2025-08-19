package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0ScW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729370ScW {
    public static int LIZ = CameraPositionSearchWaitTime.DEFAULT;

    public static float LIZ(int i) {
        float f;
        if (i < 0) {
            return 0.0f;
        }
        if (i > 200) {
            return LIZ / 100;
        }
        double d = 20;
        float fLog10 = (float) (Math.log10(10.0f) * d);
        if (i == 0) {
            return 0.0f;
        }
        if (i <= 100) {
            f = ((i / 100.0f) * 42.0f) - 42.0f;
        } else {
            f = ((i - 100) / 100.0f) * fLog10;
        }
        return (float) Math.pow(10.0d, f / d);
    }

    public static int LIZIZ(float f) {
        if (f <= 0.0f) {
            return 0;
        }
        float fLog10 = 20 * ((float) Math.log10(f));
        float fLog102 = (float) (20 * Math.log10(10.0f));
        if (fLog10 < -42.0f) {
            return 0;
        }
        if (fLog10 > fLog102) {
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        if (fLog10 <= 0.0f) {
            return Math.round(((fLog10 + 42.0f) / 42.0f) * 100.0f);
        }
        return Math.round((fLog10 / fLog102) * 100.0f) + 100;
    }
}
