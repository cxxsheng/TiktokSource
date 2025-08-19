package X;

import android.content.Context;

/* renamed from: X.1HfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2367691HfY {
    public static boolean LIZ = false;
    public static int LIZIZ = 2;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;

    public static boolean LIZIZ() {
        if (!LJ) {
            if (C2368421Hgj.LIZJ.LJI && LIZ) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LIZ(Context context) {
        if (!LJFF && context != null) {
            if (context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
                float f = context.getResources().getDisplayMetrics().density;
                if (f < 2.0f && f > 0.01f) {
                    LJ = true;
                }
                LJFF = true;
            }
            boolean z = C2368421Hgj.LIZ;
        }
    }
}
