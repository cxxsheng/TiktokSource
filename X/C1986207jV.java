package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.07jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986207jV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list) {
        if (list == null || list.size() < 2) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null || str.length() == 0) {
                return false;
            }
        }
        return true;
    }
}
