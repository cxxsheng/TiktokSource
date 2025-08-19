package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946840adb {
    public static final int LIZ;
    public static final int LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ >= 2) {
            return true;
        }
        return false;
    }

    static {
        Integer value = C946890adg.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.intValue();
        Integer value2 = C946880adf.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.intValue();
    }
}
