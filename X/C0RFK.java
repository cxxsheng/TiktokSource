package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFK {
    public static final C1391680mD5 LIZ(C1391680mD5 c1391680mD5, String id) {
        Intrinsics.checkNotNullParameter(c1391680mD5, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(c1391680mD5.LIZ.LIZIZ, id)) {
            return c1391680mD5;
        }
        if (c1391680mD5.LIZLLL.isEmpty()) {
            return null;
        }
        Iterator<T> it = c1391680mD5.LIZLLL.iterator();
        while (it.hasNext()) {
            C1391680mD5 c1391680mD5LIZ = LIZ((C1391680mD5) it.next(), id);
            if (c1391680mD5LIZ != null) {
                return c1391680mD5LIZ;
            }
        }
        return null;
    }
}
