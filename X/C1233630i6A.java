package X;

import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233630i6A extends AbstractC1233440i5r {
    public static final C1233630i6A LIZ = new C1233630i6A();

    @Override // X.AbstractC1233440i5r
    public final Object LIZIZ(C1233670i6E c1233670i6E, List list) {
        Integer num;
        C1233470i5u c1233470i5uLIZJ;
        C1233470i5u c1233470i5u = null;
        if (list.size() == 3 && (list.get(2) instanceof Integer)) {
            Object obj = list.get(2);
            if (obj != null) {
                num = (Integer) obj;
                Object obj2 = list.get(1);
                if (obj2 instanceof C1233470i5u) {
                    c1233470i5uLIZJ = C1233660i6D.LIZ(c1233670i6E, (C1233470i5u) obj2);
                } else if (obj2 instanceof String) {
                    c1233470i5uLIZJ = C1233660i6D.LIZJ(c1233670i6E, (String) obj2);
                } else {
                    c1233470i5uLIZJ = c1233670i6E.LIZIZ;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        } else {
            if (list.size() != 2 || !(list.get(1) instanceof Integer)) {
                return null;
            }
            Object obj3 = list.get(1);
            if (obj3 != null) {
                num = (Integer) obj3;
                c1233470i5uLIZJ = c1233670i6E.LIZIZ;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
        }
        if (c1233470i5uLIZJ != null) {
            c1233470i5u = c1233470i5uLIZJ.LIZLLL;
        }
        int i = 0;
        C1233470i5u c1233470i5u2 = c1233470i5uLIZJ;
        while (c1233470i5u != null && Intrinsics.compare(i, num.intValue()) < 0) {
            if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZ)) {
                break;
            }
            i++;
            c1233470i5u2 = c1233470i5u;
            c1233470i5u = c1233470i5u.LIZLLL;
        }
        c1233470i5u = c1233470i5u2;
        return C1233660i6D.LIZIZ(c1233470i5u, c1233470i5uLIZJ, c1233670i6E);
    }
}
