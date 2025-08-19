package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176617nF {
    public static final long LIZIZ(Iterable<C21165317lQ> iterable) {
        C21165317lQ next;
        if (iterable != null) {
            Iterator<C21165317lQ> it = iterable.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long j = next.LJII;
                    do {
                        C21165317lQ next2 = it.next();
                        long j2 = next2.LJII;
                        if (j > j2) {
                            next = next2;
                            j = j2;
                        }
                    } while (it.hasNext());
                }
            }
            C21165317lQ c21165317lQ = next;
            if (c21165317lQ != null) {
                return c21165317lQ.LJII;
            }
            return 0L;
        }
        return 0L;
    }

    public static final long LIZJ(Iterable<C21165317lQ> iterable) {
        C21165317lQ next;
        if (iterable != null) {
            Iterator<C21165317lQ> it = iterable.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long j = next.LJI;
                    do {
                        C21165317lQ next2 = it.next();
                        long j2 = next2.LJI;
                        if (j > j2) {
                            next = next2;
                            j = j2;
                        }
                    } while (it.hasNext());
                }
            }
            C21165317lQ c21165317lQ = next;
            if (c21165317lQ != null) {
                return c21165317lQ.LJI;
            }
            return 0L;
        }
        return 0L;
    }

    public static final C21165317lQ LIZ(Iterable<C21165317lQ> iterable, long j, boolean z, boolean z2) {
        C21165317lQ next;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<C21165317lQ> it = iterable.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C21165317lQ c21165317lQ = next;
                if (c21165317lQ.LJI <= j && j <= c21165317lQ.LJII) {
                    break;
                }
                if (z2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C21165317lQ c21165317lQ2 = next;
        if (c21165317lQ2 == null) {
            return null;
        }
        return C21165317lQ.LJIIIZ(c21165317lQ2, j, z, 509);
    }
}
