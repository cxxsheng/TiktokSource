package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXZ {
    public static final boolean LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (Intrinsics.areEqual(obj, Boolean.FALSE) || (((obj instanceof Number) && ((Number) obj).doubleValue() == 0.0d) || (((obj instanceof CharSequence) && ((CharSequence) obj).length() == 0) || (obj instanceof C370390EXi)))) {
            return true;
        }
        return false;
    }
}
