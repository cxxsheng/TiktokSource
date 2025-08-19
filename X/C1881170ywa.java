package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881170ywa {
    public static final String LIZ(float f) {
        String str = String.format("%.6f", Arrays.copyOf(new Object[]{Double.valueOf(Math.rint(f * 1.0E7d) / 1.0E7f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
