package X;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1851, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1851 {
    public static <E> Set<E> LIZJ() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static int LIZIZ(Set<?> set) {
        int iHashCode;
        int i = 0;
        for (Object obj : set) {
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            i = ~(~(i + iHashCode));
        }
        return i;
    }

    public static boolean LIZ(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean LIZLLL(Set<?> set, Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof InterfaceC212708185v) {
            collection = ((InterfaceC212708185v) collection).elementSet();
        }
        boolean zRemove = false;
        if ((collection instanceof Set) && collection.size() > set.size()) {
            Iterator<?> it = set.iterator();
            Preconditions.checkNotNull(collection);
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    it.remove();
                    zRemove = true;
                }
            }
            return zRemove;
        }
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            zRemove |= set.remove(it2.next());
        }
        return zRemove;
    }
}
