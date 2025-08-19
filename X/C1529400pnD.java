package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529400pnD {
    public static boolean LIZ(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return Intrinsics.areEqual(bool2, Boolean.TRUE);
        }
        if (bool2 == null) {
            return Intrinsics.areEqual(bool, Boolean.TRUE);
        }
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool3) && Intrinsics.areEqual(bool2, bool3)) {
            return true;
        }
        return false;
    }
}
