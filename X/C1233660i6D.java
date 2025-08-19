package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233660i6D {
    public static final C1233470i5u LIZ(C1233670i6E c1233670i6E, C1233470i5u c1233470i5u) {
        for (C1233470i5u c1233470i5u2 = c1233670i6E.LIZIZ; c1233470i5u2 != null && !Intrinsics.areEqual(c1233470i5u2, c1233670i6E.LIZ); c1233470i5u2 = c1233470i5u2.LIZLLL) {
            if (Intrinsics.areEqual(c1233470i5u2, c1233470i5u)) {
                return c1233470i5u;
            }
        }
        return null;
    }

    public static final C1233470i5u LIZJ(C1233670i6E c1233670i6E, String str) {
        for (C1233470i5u c1233470i5u = c1233670i6E.LIZIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LIZLLL) {
            if (Intrinsics.areEqual(str, c1233470i5u.LIZ())) {
                return c1233470i5u;
            }
            if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZ)) {
                return null;
            }
        }
        return null;
    }

    public static final C1233670i6E LIZIZ(C1233470i5u c1233470i5u, C1233470i5u c1233470i5u2, C1233670i6E c1233670i6E) {
        if (c1233470i5u != null && c1233470i5u2 != null) {
            return new C1233670i6E(c1233470i5u, c1233470i5u2, c1233670i6E.LIZJ, c1233670i6E, 32);
        }
        return null;
    }
}
