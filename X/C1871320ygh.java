package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871320ygh {
    public static boolean LIZ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if ((obj instanceof String) && (((CharSequence) obj).length() == 0 || Intrinsics.areEqual(obj, "false"))) {
            return false;
        }
        if ((obj instanceof Number) && ((Number) obj).doubleValue() == 0.0d) {
            return false;
        }
        return true;
    }
}
