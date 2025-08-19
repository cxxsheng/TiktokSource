package X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.07iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1978007iB {
    public final HashMap<Integer, Integer> LIZ = new HashMap<>();
    public final HashMap<Integer, Integer> LIZIZ = new HashMap<>();
    public final HashMap<Integer, Integer> LIZJ = new HashMap<>();

    public static int LIZ(Map map) {
        int iIntValue;
        int iIntValue2;
        HashMap map2 = (HashMap) map;
        Iterator it = map2.keySet().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue3 = ((Number) it.next()).intValue();
            Integer num = (Integer) map2.get(Integer.valueOf(iIntValue3));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            i += iIntValue;
            Integer num2 = (Integer) map2.get(Integer.valueOf(iIntValue3));
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            i2 += iIntValue3 * iIntValue2;
        }
        if (i == 0) {
            return 0;
        }
        return i2 / i;
    }
}
