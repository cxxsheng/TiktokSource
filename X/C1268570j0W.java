package X;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* renamed from: X.0j0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268570j0W {
    public static float LIZIZ() {
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        if (jFreeMemory > 0) {
            return new BigDecimal(jFreeMemory).divide(new BigDecimal(Runtime.getRuntime().maxMemory()), 2, 4).floatValue();
        }
        return 0.0f;
    }

    public static float LIZ(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        return new BigDecimal(f).setScale(2, RoundingMode.HALF_UP).floatValue();
    }
}
