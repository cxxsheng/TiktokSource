package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470930ISa {
    public static final int LIZ(String rgba2Argb) {
        long j;
        Intrinsics.checkNotNullParameter(rgba2Argb, "$this$rgba2Argb");
        if (rgba2Argb.length() > 0 && rgba2Argb.charAt(0) == '#') {
            rgba2Argb = rgba2Argb.substring(1);
            Intrinsics.checkNotNullExpressionValue(rgba2Argb, "(this as java.lang.String).substring(startIndex)");
        }
        Long lLIZIZ = C0IOD.LIZIZ(16, rgba2Argb);
        if (lLIZIZ == null) {
            lLIZIZ = 0L;
        }
        Intrinsics.checkNotNullExpressionValue(lLIZIZ, "NumberUtils.strToLongOrNull(replace, 16) ?: 0");
        long jLongValue = lLIZIZ.longValue();
        if (rgba2Argb.length() == 8) {
            j = ((jLongValue & 255) << 24) | (jLongValue >> 8);
        } else {
            j = jLongValue | (-16777216);
        }
        return (int) j;
    }
}
