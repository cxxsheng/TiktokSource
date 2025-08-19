package X;

import java.util.ArrayList;

/* renamed from: X.08El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2126008El {
    public static ArrayList LIZIZ(Object obj, ArrayList arrayList) {
        if (arrayList != null) {
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
        return arrayList;
    }

    public static ArrayList LIZ(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }
}
