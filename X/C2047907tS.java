package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("favorite_fans_like_snackbar_show_gap")
/* renamed from: X.07tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047907tS {
    public static final C2047907tS LIZ = new C2047907tS();
    public static final C2047807tR LIZIZ;

    static {
        C2047807tR c2047807tR = new C2047807tR(1.0d, 1.0d);
        C2047807tR c2047807tR2 = (C2047807tR) SettingsManager.getInstance().getValueSafely("favorite_fans_like_snackbar_show_gap", C2047807tR.class, c2047807tR);
        if (c2047807tR2 != null) {
            c2047807tR = c2047807tR2;
        }
        LIZIZ = c2047807tR;
    }
}
