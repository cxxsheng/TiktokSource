package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17S9 {
    public final int LIZ;
    public final C17SY LIZIZ;

    public C17S9(List<C17SY> list) {
        Object next;
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((C17SY) it.next()).LJIIIZ;
        }
        this.LIZ = i;
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            next = null;
        } else {
            next = it2.next();
            if (it2.hasNext()) {
                C21075617St c21075617St = ((C17SY) next).LJ;
                do {
                    Object next2 = it2.next();
                    C21075617St c21075617St2 = ((C17SY) next2).LJ;
                    if (c21075617St.compareTo(c21075617St2) > 0) {
                        next = next2;
                        c21075617St = c21075617St2;
                    }
                } while (it2.hasNext());
            }
        }
        Intrinsics.checkNotNull(next);
        this.LIZIZ = (C17SY) next;
    }
}
