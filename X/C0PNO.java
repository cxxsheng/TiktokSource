package X;

/* renamed from: X.0PNO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PNO {
    public static final boolean LIZ(C0PN8 c0pn8, C0PN8 c0pn82) {
        if (c0pn82 == null && c0pn8 == null) {
            return true;
        }
        if (c0pn82 != null && c0pn8 != null) {
            Double dLIZ = c0pn82.LIZ();
            Double dLIZIZ = c0pn82.LIZIZ();
            if (c0pn8.LIZ() != null && c0pn8.LIZIZ() != null && dLIZ != null && dLIZIZ != null && Math.abs(c0pn8.LIZ().doubleValue() - dLIZ.doubleValue()) <= 0.05000000074505806d && Math.abs(c0pn8.LIZIZ().doubleValue() - dLIZIZ.doubleValue()) <= 0.05000000074505806d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
