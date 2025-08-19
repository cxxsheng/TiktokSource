package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.0fUF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133240fUF {
    public static boolean LIZ(List list) {
        boolean z = false;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C1132940fTl) it.next()).LJI()) {
                    z = true;
                }
            }
        }
        return z;
    }
}
