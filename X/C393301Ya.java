package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("lottie_async_draw_black_list")
/* renamed from: X.01Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393301Ya {
    public static long LIZ;
    public static C02A1 LIZIZ;

    public static C02A1 LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZ;
        if (j == 0 || jCurrentTimeMillis - j >= 120000) {
            LIZIZ = (C02A1) SettingsManager.getInstance().getValueSafely("lottie_async_draw_black_list", C02A1.class, null);
            LIZ = System.currentTimeMillis();
        }
        return LIZIZ;
    }
}
