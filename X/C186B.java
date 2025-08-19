package X;

import com.google.common.collect.CompactHashSet;
import com.google.common.collect.ImmutableSetMultimap;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.186B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186B<K, V> extends C186A<K, V> {
    @Override // X.C186A
    public final Collection<V> LIZ() {
        return CompactHashSet.create();
    }

    public final ImmutableSetMultimap<K, V> LIZLLL() {
        return ImmutableSetMultimap.fromMapEntries(this.LIZ.entrySet(), null);
    }

    @Override // X.C186A
    public final void LIZJ(Map.Entry entry) {
        super.LIZJ(entry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C186A
    public final C186A LIZIZ(Object obj, Object obj2) {
        super.LIZIZ(obj, obj2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Object obj, Object obj2) {
        super.LIZIZ(obj, obj2);
    }
}
