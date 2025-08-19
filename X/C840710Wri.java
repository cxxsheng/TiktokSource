package X;

import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840710Wri {
    public static final String LIZ(float f) {
        String str = new DecimalFormat("####.####").format(Float.valueOf(f));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
