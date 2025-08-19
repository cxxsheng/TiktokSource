package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ay5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200821Ay5 {
    public static String LIZ;

    public static boolean LIZ(C2200711Axu c2200711Axu) {
        String strLIZ = c2200711Axu.LIZ();
        if (strLIZ.length() == 0 || Intrinsics.areEqual(strLIZ, LIZ)) {
            return false;
        }
        return true;
    }

    public static void LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LIZ = "";
        } else {
            LIZ = Keva.getRepo("order_info_cache_for_card_entry").getString(str, "");
        }
    }

    public static void LIZIZ(String str, C2200711Axu c2200711Axu) {
        String strLIZ;
        if (c2200711Axu != null && (strLIZ = c2200711Axu.LIZ()) != null && str != null && str.length() != 0) {
            LIZ = strLIZ;
            Keva.getRepo("order_info_cache_for_card_entry").storeString(str, strLIZ);
        }
    }
}
