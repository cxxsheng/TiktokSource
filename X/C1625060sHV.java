package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625060sHV {
    public static final boolean LIZ(Integer num) {
        if (num != null && num.intValue() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Long l) {
        if (l != null && l.longValue() != 0) {
            return false;
        }
        return true;
    }

    public static final String LIZJ(Boolean bool, Object obj, Object obj2) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return String.valueOf(obj);
        }
        return String.valueOf(obj2);
    }
}
