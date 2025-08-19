package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UY7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY7 {
    public static boolean LIZ(C0UY5 element, AnonymousClass0330 taskCondition) {
        List<C0UY5> listLIZIZ;
        List<C0UY5> listLIZIZ2;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(taskCondition, "taskCondition");
        String strLIZJ = element.LIZJ();
        if (strLIZJ != null) {
            int iHashCode = strLIZJ.hashCode();
            if (iHashCode != 3555) {
                if (iHashCode != 96727) {
                    if (iHashCode == 3076010 && strLIZJ.equals("data")) {
                        return taskCondition.LIZ(element.LIZ());
                    }
                    return false;
                }
                if (strLIZJ.equals("and") && (listLIZIZ2 = element.LIZIZ()) != null) {
                    if (!(listLIZIZ2 instanceof Collection) || !listLIZIZ2.isEmpty()) {
                        Iterator<T> it = listLIZIZ2.iterator();
                        while (it.hasNext()) {
                            if (!LIZ((C0UY5) it.next(), taskCondition)) {
                                return false;
                            }
                        }
                        return true;
                    }
                    return true;
                }
                return false;
            }
            if (strLIZJ.equals("or") && (listLIZIZ = element.LIZIZ()) != null) {
                if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                    return false;
                }
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    if (LIZ((C0UY5) it2.next(), taskCondition)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
