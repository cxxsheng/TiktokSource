package X;

import com.bytedance.keva.Keva;

/* renamed from: X.13og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20166313og {
    public static int LIZ = -1;

    public static boolean LIZ() {
        if (LIZ == -1) {
            LIZ = Keva.getRepo("offline_cache_wifi_flag").getBoolean("wifi_cache_auto", true) ? 1 : 0;
        }
        if (LIZ == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(boolean z) {
        Keva.getRepo("offline_cache_wifi_flag").storeBoolean("wifi_cache_auto", z);
        LIZ = z ? 1 : 0;
    }
}
