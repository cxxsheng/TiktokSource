package X;

import java.util.Locale;

/* renamed from: X.0QY6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QY6 {
    public static String LIZ(int i) {
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = i2 / 60;
        int i5 = i4 / 60;
        int i6 = i4 % 60;
        if (i5 == 0) {
            return String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i3));
        }
        return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i3));
    }

    public static String LIZIZ(int i, boolean z) {
        int iRound = Math.round(i / 1000.0f);
        int i2 = iRound % 60;
        int i3 = iRound / 60;
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        if (z) {
            return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i2));
        }
        if (i4 == 0) {
            return String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i5), Integer.valueOf(i2));
        }
        return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i2));
    }
}
