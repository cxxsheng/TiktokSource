package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Ecy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289651Ecy {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(int i, int i2, List list) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        C2289631Ecw c2289631Ecw = new C2289631Ecw();
        c2289631Ecw.LJI = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(c2289631Ecw);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(c2289631Ecw);
            }
        }
        return arrayList;
    }
}
