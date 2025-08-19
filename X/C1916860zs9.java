package X;

/* renamed from: X.0zs9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916860zs9 {
    public static int LIZ;

    public static void LIZ() {
        if (!C181400g5.LIZ() && !C181500g6.LIZ()) {
            return;
        }
        int i = LIZ;
        if (i > 0) {
            LIZ = i - 1;
        }
        if (LIZ == 0) {
            if (C181400g5.LIZ()) {
                C1916850zs8.LIZIZ("OptManager");
            }
            if (C181500g6.LIZ()) {
                C1917040zsR.LIZ();
            }
        }
    }

    public static void LIZIZ() {
        if (!C181400g5.LIZ() && !C181500g6.LIZ()) {
            return;
        }
        if (LIZ == 0) {
            if (C181400g5.LIZ()) {
                C1916850zs8.LIZ("OptManager");
            }
            if (C181500g6.LIZ()) {
                C1917040zsR.LIZIZ(2000L);
            }
        }
        LIZ++;
    }
}
