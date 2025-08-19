package X;

import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233460i5t extends AbstractC1233440i5r {
    public static final C1233460i5t LIZ = new C1233460i5t();

    @Override // X.AbstractC1233440i5r
    public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
        if (list.size() == 2 && (list.get(1) instanceof String)) {
            Object obj = list.get(1);
            if (obj != null) {
                for (C1233470i5u c1233470i5u = c1233670i6E.LIZIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LIZLLL) {
                    if (Intrinsics.areEqual(c1233470i5u.LIZ(), obj)) {
                        return c1233470i5u;
                    }
                    if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZ)) {
                        return null;
                    }
                }
                return null;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        return c1233670i6E.LIZIZ;
    }
}
