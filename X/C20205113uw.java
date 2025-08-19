package X;

import com.bytedance.keva.Keva;

/* renamed from: X.13uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20205113uw {
    public static final Keva LIZ = Keva.getRepo("c2_card_click_guide_repo");

    public static boolean LIZ() {
        Keva keva = LIZ;
        int i = keva.getInt("c2_card_click_guide_show_times", 0);
        long j = keva.getLong("c2_card_click_guide_last_show_time", 0L);
        if (i >= 2 || System.currentTimeMillis() - j <= 86400000) {
            return false;
        }
        return true;
    }
}
