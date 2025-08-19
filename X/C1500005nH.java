package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1500005nH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j <= 0) {
            return "0 B";
        }
        String[] strArr = {"B", "KB", "MB", "GB"};
        double d = j;
        int i = 0;
        while (d >= 1024.0d && i < 3) {
            d /= 1024;
            i++;
        }
        String str = String.format("%.1f %s", Arrays.copyOf(new Object[]{Double.valueOf(d), strArr[i]}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
