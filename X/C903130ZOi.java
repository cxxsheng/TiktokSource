package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903130ZOi {
    public static final C903130ZOi LIZ = new C903130ZOi();

    public final C903060ZOb LIZ(C903220ZOr c903220ZOr, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        if (c903220ZOr != null && c903220ZOr.LIZJ > 0) {
            try {
                int i5 = c903220ZOr.LIZ;
                SizeMode sizeMode = SizeMode.AUTO;
                if (i5 == sizeMode.ordinal() || c903220ZOr.LIZ == SizeMode.FIXED.ordinal()) {
                    int i6 = c903220ZOr.LIZ;
                    float f3 = 0.0f;
                    if (i6 == SizeMode.FIXED.ordinal()) {
                        float f4 = (i3 * 1.0f) / i4;
                        float f5 = i * 1.0f;
                        float f6 = i2 * 1.0f;
                        float fLIZJ = C1621630sBy.LIZJ(c903220ZOr.LIZJ) * 1.0f;
                        float fMin = Math.min(1.0f * f5, (f6 - fLIZJ) * f4);
                        float f7 = fMin / f4;
                        if (fMin < f5) {
                            f2 = (f5 - fMin) / 2;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f7 + fLIZJ < f6) {
                            f3 = ((f6 - f7) - fLIZJ) / 2;
                        }
                        return new C903060ZOb(f2, f3, fMin, f7, f2, f3 + f7, fMin, fLIZJ);
                    }
                    if (i6 != sizeMode.ordinal()) {
                        return null;
                    }
                    float f8 = (i3 * 1.0f) / i4;
                    float f9 = i * 1.0f;
                    float f10 = i2 * 1.0f;
                    float f11 = (c903220ZOr.LIZIZ * 1.0f) / c903220ZOr.LIZJ;
                    float fMin2 = Math.min(1.0f * f9, ((f8 * f11) / (f8 + f11)) * f10);
                    float f12 = fMin2 / f8;
                    float f13 = fMin2 / f11;
                    if (fMin2 < f9) {
                        f = (f9 - fMin2) / 2;
                    } else {
                        f = 0.0f;
                    }
                    if (f11 + f12 < f10) {
                        f3 = ((f10 - f12) - f13) / 2;
                    }
                    return new C903060ZOb(f, f3, fMin2, f12, f, f3 + f12, fMin2, f13);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.LandscapeLayoutCalculator", "cal2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
