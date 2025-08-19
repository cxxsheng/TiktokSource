package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.01Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394601Yn {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list, List list2) {
        ArrayList arrayList = (ArrayList) list2;
        if (((ArrayList) list).size() != arrayList.size()) {
            return false;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!arrayList.contains(it.next())) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
