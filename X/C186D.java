package X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* renamed from: X.186D, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186D extends C212701185o<Object> {
    public C186D(final AbstractC212700185n abstractC212700185n) {
        new AbstractC212700185n<K>(abstractC212700185n) { // from class: X.185o
            public final AbstractC212700185n<K> LIZJ;

            {
                this.LIZJ = abstractC212700185n;
            }

            @Override // X.AbstractC212700185n
            public final Class<?> LIZLLL(K k) {
                return this.LIZJ.LIZLLL(k);
            }

            @Override // X.AbstractC212700185n
            public final K LJ(K k) {
                return this.LIZJ.LJ(k);
            }
        };
    }

    @Override // X.AbstractC212700185n
    public final Iterable<Object> LIZJ(Object obj) {
        return ImmutableSet.of();
    }

    @Override // X.AbstractC212700185n
    public final ImmutableList LIZIZ(ImmutableCollection immutableCollection) {
        C186H c186hBuilder = ImmutableList.builder();
        Iterator it = immutableCollection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!LIZLLL(next).isInterface()) {
                c186hBuilder.LIZIZ(next);
            }
        }
        return super.LIZIZ(c186hBuilder.LJ());
    }
}
