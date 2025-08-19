package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.03Ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C841303Ai {
    public final Map<Integer, Integer> LIZ = new HashMap();

    public final int[] LIZ() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry entry : ((HashMap) this.LIZ).entrySet()) {
            if (((Integer) entry.getValue()).intValue() > iIntValue) {
                iIntValue = ((Integer) entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (((Integer) entry.getValue()).intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return C841403Aj.LIZ(arrayList);
    }

    public final void LIZIZ(int i) {
        Integer num = (Integer) ((HashMap) this.LIZ).get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        Integer numValueOf = Integer.valueOf(num.intValue() + 1);
        ((HashMap) this.LIZ).put(Integer.valueOf(i), numValueOf);
    }
}
