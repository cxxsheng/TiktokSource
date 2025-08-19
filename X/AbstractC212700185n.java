package X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.reflect.TypeToken;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.185n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212700185n<K> {
    public static final C212703185q LIZ = new AbstractC212700185n<TypeToken<?>>() { // from class: X.185q
        @Override // X.AbstractC212700185n
        public final Iterable<? extends TypeToken<?>> LIZJ(TypeToken<?> typeToken) {
            return typeToken.getGenericInterfaces();
        }

        @Override // X.AbstractC212700185n
        public final Class LIZLLL(TypeToken<?> typeToken) {
            return typeToken.getRawType();
        }

        @Override // X.AbstractC212700185n
        public final TypeToken<?> LJ(TypeToken<?> typeToken) {
            return typeToken.getGenericSuperclass();
        }
    };
    public static final C212702185p LIZIZ = new AbstractC212700185n<Class<?>>() { // from class: X.185p
        @Override // X.AbstractC212700185n
        public final Class LIZLLL(Class<?> cls) {
            return cls;
        }

        @Override // X.AbstractC212700185n
        public final Class<?> LJ(Class<?> cls) {
            return cls.getSuperclass();
        }

        @Override // X.AbstractC212700185n
        public final Iterable<? extends Class<?>> LIZJ(Class<?> cls) {
            return Arrays.asList(cls.getInterfaces());
        }
    };

    public abstract Iterable<? extends K> LIZJ(K k);

    public abstract Class<?> LIZLLL(K k);

    public abstract K LJ(K k);

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableList LIZIZ(ImmutableCollection immutableCollection) {
        final HashMap map = new HashMap();
        Iterator it = immutableCollection.iterator();
        while (it.hasNext()) {
            LIZ(it.next(), map);
        }
        final Ordering orderingReverse = Ordering.natural().reverse();
        return new Ordering<Object>() { // from class: X.184w
            @Override // com.google.common.collect.Ordering, java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return orderingReverse.compare(map.get(obj), map.get(obj2));
            }
        }.immutableSortedCopy(map.keySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZ(K k, Map<? super K, Integer> map) {
        HashMap map2 = (HashMap) map;
        Integer num = (Integer) map2.get(k);
        if (num != null) {
            return num.intValue();
        }
        boolean zIsInterface = LIZLLL(k).isInterface();
        Iterator<? extends K> it = LIZJ(k).iterator();
        int iMax = zIsInterface;
        while (it.hasNext()) {
            iMax = Math.max(iMax, LIZ(it.next(), map));
        }
        K kLJ = LJ(k);
        int iMax2 = iMax;
        if (kLJ != null) {
            iMax2 = Math.max(iMax, LIZ(kLJ, map));
        }
        int i = iMax2 + 1;
        map2.put(k, Integer.valueOf(i));
        return i;
    }
}
