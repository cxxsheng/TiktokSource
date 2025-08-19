package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735260v9F {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, List list2) {
        String strLIZLLL;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C1734760v8R c1734760v8R = (C1734760v8R) it.next();
                for (Object obj : list) {
                    C1734760v8R c1734760v8R2 = (C1734760v8R) obj;
                    if (c1734760v8R == c1734760v8R2 || (((strLIZLLL = c1734760v8R.LIZLLL()) != null && strLIZLLL.length() != 0 && (strLIZLLL2 = c1734760v8R2.LIZLLL()) != null && strLIZLLL2.length() != 0 && Intrinsics.areEqual(c1734760v8R.LIZLLL(), c1734760v8R2.LIZLLL())) || ((strLIZIZ = c1734760v8R.LIZIZ()) != null && strLIZIZ.length() != 0 && (strLIZIZ2 = c1734760v8R2.LIZIZ()) != null && strLIZIZ2.length() != 0 && Intrinsics.areEqual(c1734760v8R.LIZIZ(), c1734760v8R2.LIZIZ())))) {
                        if (obj == null) {
                            list.add(c1734760v8R);
                        }
                    }
                }
                list.add(c1734760v8R);
            }
        }
    }
}
