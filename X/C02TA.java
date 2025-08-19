package X;

import android.os.Build;

/* renamed from: X.02TA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TA {
    public static boolean LIZ() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }
}
