package X;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.095u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23583095u {
    public static String LIZ(double d, boolean z) {
        if (z) {
            return "10000.0";
        }
        String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
