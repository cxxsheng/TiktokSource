package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.02D4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02D4 {
    public static final int LIZ(List<Integer> list) {
        Integer num;
        Integer next;
        if (list.isEmpty()) {
            return 1;
        }
        Iterator<Integer> it = list.iterator();
        while (true) {
            num = null;
            if (it.hasNext()) {
                next = it.next();
                if (next.intValue() == 8) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Integer num2 = next;
        if (num2 != null) {
            num2.intValue();
            return 8;
        }
        for (Integer num3 : list) {
            int iIntValue = num3.intValue();
            if (iIntValue == 2 || iIntValue == 32 || iIntValue == 1) {
                num = num3;
                break;
            }
        }
        Integer num4 = num;
        if (num4 != null) {
            num4.intValue();
            return 2;
        }
        return 16;
    }
}
