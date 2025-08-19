package X;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347160DcV {
    public static String LIZ(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(LIZIZ(j, 1))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(LIZIZ(j, 2))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static double LIZIZ(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(String.valueOf(d)).divide(new BigDecimal(String.valueOf(100.0d)), i, 4).doubleValue();
        }
        "The scale must be a positive integer or zero".toString();
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }
}
