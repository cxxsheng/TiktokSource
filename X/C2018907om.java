package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018907om {
    public static boolean LIZ(List list, List list2) {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty() || list.size() != list2.size()) {
            return false;
        }
        boolean z = list instanceof Collection;
        if (!z || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() > 0) {
                    if (!z || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((Number) it2.next()).longValue() < 0) {
                                return false;
                            }
                        }
                    }
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            int iIntValue = ((Number) it3.next()).intValue();
                            if (iIntValue < 0 || iIntValue >= 256) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
