package X;

import java.util.Map;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.185L, reason: invalid class name */
/* loaded from: classes39.dex */
public class C185L<K, V> extends C185M<K, V>.a implements Set<Map.Entry<K, V>> {
    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AnonymousClass1851.LIZIZ(this);
    }

    public C185L(C185M c185m) {
        super();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return AnonymousClass1851.LIZ(this, obj);
    }
}
