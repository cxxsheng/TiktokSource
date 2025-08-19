package X;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: X.0HO6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HO6 {
    public static boolean LIZ() {
        if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER)) {
            String str = Build.BRAND;
            if (!"oppo".equalsIgnoreCase(str) && !"realme".equalsIgnoreCase(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZJ() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZIZ() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("honor")) {
            String str2 = Build.MANUFACTURER;
            if ((TextUtils.isEmpty(str2) || !str2.toLowerCase().startsWith("honor")) && !"HONOR".equalsIgnoreCase(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
