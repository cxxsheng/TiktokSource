package X;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Map;

/* renamed from: X.1BsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222871BsY {
    public final ArrayList<InterfaceC2223161Bt1> LIZ;
    public final ArrayList<InterfaceC2223151Bt0> LIZIZ;
    public final ArrayList<InterfaceC2223171Bt2> LIZJ;
    public final Map<Object, Integer> LIZLLL;

    public C2222871BsY() {
        ArrayList<InterfaceC2223161Bt1> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        arrayList.add(null);
        ArrayList<InterfaceC2223151Bt0> arrayList2 = new ArrayList<>();
        this.LIZIZ = arrayList2;
        arrayList2.add(null);
        ArrayList<InterfaceC2223171Bt2> arrayList3 = new ArrayList<>();
        this.LIZJ = arrayList3;
        arrayList3.add(null);
        this.LIZLLL = new Hashtable();
    }

    public final int LIZLLL(Object obj) {
        Integer num;
        if (obj == null || (num = (Integer) ((Hashtable) this.LIZLLL).get(obj)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final InterfaceC2223151Bt0 LJ(int i) {
        if (i >= 0 && i < this.LIZIZ.size()) {
            return this.LIZIZ.get(i);
        }
        return null;
    }

    public final InterfaceC2223161Bt1 LJFF(int i) {
        if (i >= 0 && i < this.LIZ.size()) {
            return this.LIZ.get(i);
        }
        return null;
    }

    public final int LIZ(InterfaceC2223171Bt2 interfaceC2223171Bt2) {
        if (interfaceC2223171Bt2 == null) {
            return 0;
        }
        int iLIZLLL = LIZLLL(interfaceC2223171Bt2);
        if (iLIZLLL != -1) {
            return iLIZLLL;
        }
        this.LIZJ.add(interfaceC2223171Bt2);
        int size = this.LIZJ.size() - 1;
        ((Hashtable) this.LIZLLL).put(interfaceC2223171Bt2, Integer.valueOf(size));
        return size;
    }

    public final int LIZIZ(InterfaceC2223151Bt0 interfaceC2223151Bt0) {
        if (interfaceC2223151Bt0 == null) {
            return 0;
        }
        int iLIZLLL = LIZLLL(interfaceC2223151Bt0);
        if (iLIZLLL != -1) {
            return iLIZLLL;
        }
        this.LIZIZ.add(interfaceC2223151Bt0);
        int size = this.LIZIZ.size() - 1;
        ((Hashtable) this.LIZLLL).put(interfaceC2223151Bt0, Integer.valueOf(size));
        return size;
    }

    public final int LIZJ(InterfaceC2223161Bt1 interfaceC2223161Bt1) {
        if (interfaceC2223161Bt1 == null) {
            return 0;
        }
        int iLIZLLL = LIZLLL(interfaceC2223161Bt1);
        if (iLIZLLL != -1) {
            return iLIZLLL;
        }
        this.LIZ.add(interfaceC2223161Bt1);
        int size = this.LIZ.size() - 1;
        ((Hashtable) this.LIZLLL).put(interfaceC2223161Bt1, Integer.valueOf(size));
        return size;
    }
}
