package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1HrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374891HrA implements InterfaceC2374831Hr4 {
    public final InterfaceC2374831Hr4[] a;
    public final boolean b;

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.a != null) {
            if (this.b) {
                str = "[";
            } else {
                str = "(";
            }
            sb.append(str);
            for (InterfaceC2374831Hr4 interfaceC2374831Hr4 : this.a) {
                sb.append(interfaceC2374831Hr4);
            }
            if (this.b) {
                str2 = "]";
            } else {
                str2 = ")";
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public C2374891HrA(InterfaceC2374831Hr4[] interfaceC2374831Hr4Arr, boolean z) {
        this.a = interfaceC2374831Hr4Arr;
        this.b = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2374891HrA(List<InterfaceC2374831Hr4> list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        this((InterfaceC2374831Hr4[]) arrayList.toArray(new InterfaceC2374831Hr4[arrayList.size()]), z);
    }

    @Override // X.InterfaceC2374831Hr4
    public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        int length = sb.length();
        if (this.b) {
            c2375041HrP.LIZJ++;
        }
        try {
            for (InterfaceC2374831Hr4 interfaceC2374831Hr4 : this.a) {
                if (!interfaceC2374831Hr4.format(c2375041HrP, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            if (this.b) {
                c2375041HrP.LIZJ--;
            }
            return true;
        } finally {
            if (this.b) {
                c2375041HrP.LIZJ--;
            }
        }
    }

    @Override // X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        int i2 = 0;
        if (this.b) {
            ArrayList<C2375061HrR> arrayList = c2374881Hr9.LIZLLL;
            C2375061HrR c2375061HrRLIZJ = c2374881Hr9.LIZJ();
            c2375061HrRLIZJ.getClass();
            C2375061HrR c2375061HrR = new C2375061HrR();
            ((HashMap) c2375061HrR.a).putAll(c2375061HrRLIZJ.a);
            c2375061HrR.b = c2375061HrRLIZJ.b;
            c2375061HrR.c = c2375061HrRLIZJ.c;
            c2375061HrR.d = c2375061HrRLIZJ.d;
            arrayList.add(c2375061HrR);
            InterfaceC2374831Hr4[] interfaceC2374831Hr4Arr = this.a;
            int length = interfaceC2374831Hr4Arr.length;
            int i3 = i;
            while (i2 < length) {
                i3 = interfaceC2374831Hr4Arr[i2].parse(c2374881Hr9, charSequence, i3);
                if (i3 < 0) {
                    c2374881Hr9.LIZLLL.remove(r1.size() - 1);
                    return i;
                }
                i2++;
            }
            c2374881Hr9.LIZLLL.remove(r1.size() - 2);
            return i3;
        }
        InterfaceC2374831Hr4[] interfaceC2374831Hr4Arr2 = this.a;
        int length2 = interfaceC2374831Hr4Arr2.length;
        while (i2 < length2) {
            i = interfaceC2374831Hr4Arr2[i2].parse(c2374881Hr9, charSequence, i);
            if (i < 0) {
                break;
            }
            i2++;
        }
        return i;
    }
}
