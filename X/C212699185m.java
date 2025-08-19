package X;

import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap;
import com.google.common.collect.Ordering;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.185m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212699185m {
    public static final C212718186f LIZ = new Ordering<Object>() { // from class: X.186f
        public final AtomicInteger a = new AtomicInteger(0);
        public final ConcurrentMap<Object, Integer> b;

        public final String toString() {
            return "Ordering.arbitrary()";
        }

        {
            MapMaker mapMaker = new MapMaker();
            mapMaker.LIZLLL(MapMakerInternalMap.Strength.WEAK);
            this.b = mapMaker.LIZJ();
        }

        public final Integer LIZ(Object obj) {
            Integer numPutIfAbsent;
            Integer numValueOf = this.b.get(obj);
            if (numValueOf == null && (numPutIfAbsent = this.b.putIfAbsent(obj, (numValueOf = Integer.valueOf(this.a.getAndIncrement())))) != null) {
                return numPutIfAbsent;
            }
            return numValueOf;
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int iIdentityHashCode = System.identityHashCode(obj);
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode != iIdentityHashCode2) {
                if (iIdentityHashCode < iIdentityHashCode2) {
                    return -1;
                }
                return 1;
            }
            int iCompareTo = LIZ(obj).compareTo(LIZ(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }
    };
}
