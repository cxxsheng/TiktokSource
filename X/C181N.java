package X;

import java.util.Iterator;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181N<E> extends AbstractSet<E> implements C0FQM<E> {
    public static final C181N d;
    public final Object a;
    public final Object b;
    public final C181T<E, C181O> c;

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.c.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new C181M(this.a, this.c);
    }

    static {
        C181P c181p = C181P.LIZ;
        C181T c181t = C181T.c;
        Intrinsics.checkNotNull(c181t, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        d = new C181N(c181p, c181p, c181t);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // X.C0FQM
    public final C181N LJIJJ(C0FQO c0fqo) {
        if (this.c.containsKey(c0fqo)) {
            return this;
        }
        if (isEmpty()) {
            return new C181N(c0fqo, c0fqo, this.c.LJ(c0fqo, new C181O()));
        }
        Object obj = this.b;
        C181O c181o = this.c.get(obj);
        Intrinsics.checkNotNull(c181o);
        C181O c181o2 = c181o;
        C181T<E, C181O> c181t = this.c;
        c181o2.getClass();
        return new C181N(this.a, c0fqo, c181t.LJ(obj, new C181O(c181o2.LIZ, c0fqo)).LJ(c0fqo, new C181O(obj, C181P.LIZ)));
    }

    @Override // java.util.Collection, java.util.Set, X.C0FQM
    public final C181N remove(Object obj) {
        int iHashCode;
        Object obj2;
        C181O c181o = this.c.get(obj);
        if (c181o == null) {
            return this;
        }
        C181T<E, C181O> c181tLJ = this.c;
        C212583181a<E, C181O> c212583181a = c181tLJ.a;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        C212583181a<E, C181O> c212583181aLJIJJLI = c212583181a.LJIJJLI(iHashCode, 0, obj);
        if (c181tLJ.a != c212583181aLJIJJLI) {
            if (c212583181aLJIJJLI == null) {
                c181tLJ = C181T.c;
                Intrinsics.checkNotNull(c181tLJ, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            } else {
                c181tLJ = new C181T<>(c212583181aLJIJJLI, c181tLJ.size() - 1);
            }
        }
        Object obj3 = c181o.LIZ;
        C181P c181p = C181P.LIZ;
        if (obj3 != c181p) {
            C181O c181o2 = c181tLJ.get(obj3);
            Intrinsics.checkNotNull(c181o2);
            C181O c181o3 = c181o2;
            Object obj4 = c181o.LIZ;
            Object obj5 = c181o.LIZIZ;
            c181o3.getClass();
            c181tLJ = c181tLJ.LJ(obj4, new C181O(c181o3.LIZ, obj5));
        }
        Object obj6 = c181o.LIZIZ;
        if (obj6 != c181p) {
            C181O c181o4 = c181tLJ.get(obj6);
            Intrinsics.checkNotNull(c181o4);
            C181O c181o5 = c181o4;
            Object obj7 = c181o.LIZIZ;
            Object obj8 = c181o.LIZ;
            c181o5.getClass();
            c181tLJ = c181tLJ.LJ(obj7, new C181O(obj8, c181o5.LIZIZ));
        }
        Object obj9 = c181o.LIZ;
        if (obj9 != c181p) {
            obj2 = this.a;
        } else {
            obj2 = c181o.LIZIZ;
        }
        if (c181o.LIZIZ != c181p) {
            obj9 = this.b;
        }
        return new C181N(obj2, obj9, c181tLJ);
    }

    public C181N(Object obj, Object obj2, C181T<E, C181O> c181t) {
        this.a = obj;
        this.b = obj2;
        this.c = c181t;
    }
}
