package X;

/* renamed from: X.0z93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888900z93 {
    public static final int LIZ;
    public static volatile C1888750z8o LIZIZ;
    public static final int MAX_BITMAP_TOTAL_SIZE;

    public static C1888750z8o get() {
        if (LIZIZ == null) {
            synchronized (C1888900z93.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1888750z8o(LIZ, MAX_BITMAP_TOTAL_SIZE);
                }
            }
        }
        return LIZIZ;
    }

    static {
        int i;
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin > 16777216) {
            i = (iMin / 4) * 3;
        } else {
            i = iMin / 2;
        }
        MAX_BITMAP_TOTAL_SIZE = i;
        LIZ = 384;
    }
}
