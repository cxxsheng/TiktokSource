package X;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j >= 60000) {
            long j2 = j / 1000;
            long j3 = 60;
            String str = String.format(Locale.ENGLISH, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (j2 / j3)), Integer.valueOf((int) (j2 % j3))}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.ENGLISH, "%.1fs", Arrays.copyOf(new Object[]{Float.valueOf(j / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
