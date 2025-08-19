package X;

import android.os.Build;

/* renamed from: X.02cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C667602cJ {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean LIZ() {
        if (LIZJ && !LIZLLL) {
            return true;
        }
        return false;
    }

    static {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (24 <= i && i <= 30) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        LIZLLL = false;
    }
}
