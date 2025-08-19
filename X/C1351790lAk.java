package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.0lAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351790lAk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((C2309121FJz) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }
}
