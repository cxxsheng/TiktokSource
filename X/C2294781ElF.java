package X;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ElF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294781ElF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, InterfaceC2294851ElM font) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(font, "font");
        String strLIZIZ = LIZIZ("height", list);
        if (strLIZIZ != null) {
            font.LIZ(strLIZIZ);
        }
        String strLIZIZ2 = LIZIZ("foreground", list);
        if (strLIZIZ2 != null) {
            font.LIZIZ(strLIZIZ2);
        }
    }

    public static String LIZIZ(String str, List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Pair) next).getFirst(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return null;
        }
        return (String) pair.getSecond();
    }
}
