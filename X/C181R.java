package X;

import java.util.Iterator;
import kotlin.collections.AbstractSet;

/* renamed from: X.181R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181R<K, V> extends AbstractSet<K> implements C0FQN<K> {
    public final C181T<K, V> a;

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.a.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        final C212583181a<K, V> c212583181a = this.a.a;
        return new AnonymousClass1883<K, V, K>(c212583181a) { // from class: X.188A
            {
                AnonymousClass1886[] anonymousClass1886Arr = new AnonymousClass1886[8];
                int i = 0;
                do {
                    anonymousClass1886Arr[i] = new C188C();
                    i++;
                } while (i < 8);
            }
        };
    }

    public C181R(C181T<K, V> c181t) {
        this.a = c181t;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }
}
