package X;

import android.os.Build;

/* renamed from: X.0Hqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457930Hqm {
    public static boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            if (i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            if (i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        int i = Build.VERSION.SDK_INT;
        if (i != 31 && i != 32) {
            if (i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }
}
