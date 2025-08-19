package X;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Map;

/* renamed from: X.0IO7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO7 {
    public final ArrayList<InterfaceC2292971EiK> LIZ;
    public final Map<Object, Integer> LIZIZ;

    public C0IO7() {
        ArrayList<InterfaceC2292971EiK> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        arrayList.add(null);
        this.LIZIZ = new Hashtable();
    }

    public final int LIZ(C2223291BtE c2223291BtE) {
        int iIntValue;
        if (c2223291BtE == null) {
            return 0;
        }
        Integer num = (Integer) ((Hashtable) this.LIZIZ).get(c2223291BtE);
        if (num != null && (iIntValue = num.intValue()) != -1) {
            return iIntValue;
        }
        this.LIZ.add(c2223291BtE);
        int size = this.LIZ.size() - 1;
        ((Hashtable) this.LIZIZ).put(c2223291BtE, Integer.valueOf(size));
        return size;
    }
}
