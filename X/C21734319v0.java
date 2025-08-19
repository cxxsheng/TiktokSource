package X;

import android.os.Build;

/* renamed from: X.19v0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21734319v0 {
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
