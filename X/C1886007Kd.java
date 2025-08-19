package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.07Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886007Kd {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(long j, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((C1886207Kf) it.next()).LIZIZ == j) {
                    return i;
                }
                i++;
            }
        }
        return 0;
    }

    public static long LIZIZ(Integer num, List list) {
        if (num != null && list != null && list.size() > num.intValue()) {
            return ((C1886207Kf) list.get(num.intValue())).LIZIZ;
        }
        return 0L;
    }
}
