package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;

/* renamed from: X.0tOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668100tOv {
    public static final Keva LIZ = Keva.getRepo("feed_pip");
    public static final String LIZIZ = "key_switch";
    public static final String LIZJ = "fast_close";
    public static final String LIZLLL = "guide_close";
    public static final Keva LJ = Keva.getRepo("pip_keva");
    public static final String LJFF = "win_close";

    public static boolean LIZIZ() {
        if (BgPIPPlayOptConfig.LIZ()) {
            Keva keva = LJ;
            if (keva.getBoolean("first_from_old_key", true)) {
                if (Keva.getRepo("pad_pip_keva").getBoolean("pad_pip_enable_key", false)) {
                    keva.storeBoolean("pip_key_switch", true);
                    keva.storeBoolean("first_from_old_key", false);
                } else {
                    keva.storeBoolean("first_from_old_key", false);
                }
            }
            return keva.getBoolean("pip_key_switch", false);
        }
        return LIZ.getBoolean(LIZIZ, true);
    }

    public static void LIZ(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                Keva keva = LIZ;
                String str = LIZJ;
                keva.storeInt(str, keva.getInt(str, 0) + 1);
                return;
            }
            LIZ.storeInt(LIZJ, 0);
        }
    }
}
