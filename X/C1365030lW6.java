package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0lW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365030lW6 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(C2241141Cgv c2241141Cgv, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "list");
        if (c2241141Cgv == null) {
            return 0;
        }
        C2241511ChW c2241511ChW = c2241141Cgv.a;
        if (c2241511ChW != null && c2241511ChW.LIZJ == 16) {
            z = true;
        } else {
            z = false;
        }
        int i = -1;
        if (z) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((InterfaceC1365040lW7) it.next()).getUnreadCount() > 0) {
                    i = i2;
                    break;
                }
                i2++;
            }
            return RangesKt___RangesKt.coerceAtLeast(i, 0);
        }
        Iterator it2 = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            InterfaceC1365040lW7 interfaceC1365040lW7 = (InterfaceC1365040lW7) it2.next();
            C2241511ChW c2241511ChW2 = c2241141Cgv.a;
            if (c2241511ChW2 != null && interfaceC1365040lW7.getDetailType() == c2241511ChW2.LIZJ) {
                i = i3;
                break;
            }
            i3++;
        }
        return RangesKt___RangesKt.coerceAtLeast(i, 0);
    }
}
