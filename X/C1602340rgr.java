package X;

/* renamed from: X.0rgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602340rgr {
    public static float LIZ(C1602350rgs c1602350rgs) {
        if (c1602350rgs.LIZ() >= 20.0f && c1602350rgs.LIZ() <= 100.0f) {
            return c1602350rgs.LIZ();
        }
        return 80.0f;
    }

    public static float LIZIZ(C1602350rgs c1602350rgs) {
        int iLIZIZ = c1602350rgs.LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                if (iLIZIZ != 2) {
                    if (iLIZIZ != 3) {
                        if (iLIZIZ == 4) {
                            return 1.4f;
                        }
                        return 1.0f;
                    }
                    return 1.2f;
                }
                return 1.0f;
            }
            return 0.9f;
        }
        return 0.8f;
    }

    public static float LIZJ(C1602350rgs c1602350rgs) {
        int iLIZJ = c1602350rgs.LIZJ();
        if (iLIZJ != 0) {
            if (iLIZJ != 1) {
                if (iLIZJ != 2) {
                    if (iLIZJ != 3) {
                        if (iLIZJ == 4) {
                            return 1.4f;
                        }
                        return 1.0f;
                    }
                    return 1.2f;
                }
                return 1.0f;
            }
            return 0.8f;
        }
        return 0.6f;
    }
}
