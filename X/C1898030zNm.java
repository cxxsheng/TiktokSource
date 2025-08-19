package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898030zNm {
    public static final C1897960zNf LIZ(List<C1897960zNf> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1897960zNf) next).LIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1897960zNf) next;
    }
}
