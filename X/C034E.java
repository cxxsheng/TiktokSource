package X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034E {
    public static int LIZ(String str, List list, Map map) {
        int size;
        int i;
        boolean z;
        Object obj;
        int iIntValue;
        if (map == null || map.isEmpty()) {
            return 0;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 1;
        }
        int i2 = size - 1;
        int iIntValue2 = -1;
        if (list != null) {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), str)) {
                    break;
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        int i3 = i - 1;
        while (true) {
            if (i3 >= 0 && i3 <= i2) {
                z = true;
            } else {
                z = false;
            }
            Object obj2 = null;
            if (z) {
                if (list != null) {
                    obj2 = list.get(i3);
                }
                if (map.containsKey(obj2)) {
                    Integer num = (Integer) map.get(obj2);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    }
                    return iIntValue2 + 1;
                }
                i3--;
            } else {
                for (int i4 = i + 1; i4 >= 0 && i4 <= i2; i4++) {
                    if (list != null) {
                        obj = list.get(i4);
                    } else {
                        obj = null;
                    }
                    if (map.containsKey(obj)) {
                        Integer num2 = (Integer) map.get(obj);
                        if (num2 == null || (iIntValue = num2.intValue()) <= 0) {
                            return 0;
                        }
                        return iIntValue - 1;
                    }
                }
                if (list == null) {
                    return 0;
                }
                Iterator it2 = list.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    if (((String) it2.next()).length() <= 0) {
                        i5++;
                    } else {
                        return i5;
                    }
                }
                return -1;
            }
        }
    }
}
