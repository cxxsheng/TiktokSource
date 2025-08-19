package X;

import com.google.common.base.Preconditions;
import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.SortedSet;

/* renamed from: X.185r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212704185r {
    public static boolean LIZ(Iterable iterable, Comparator comparator) {
        Object objComparator;
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(iterable);
        if (iterable instanceof SortedSet) {
            objComparator = ((SortedSet) iterable).comparator();
            if (objComparator == null) {
                objComparator = Ordering.natural();
            }
        } else if (iterable instanceof InterfaceC376120Ei7) {
            objComparator = ((InterfaceC376120Ei7) iterable).comparator();
        } else {
            return false;
        }
        return comparator.equals(objComparator);
    }
}
