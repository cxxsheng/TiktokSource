package X;

import com.google.common.collect.MapMakerInternalMap;
import java.util.AbstractSet;

/* renamed from: X.187r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212756187r<E> extends AbstractSet<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return MapMakerInternalMap.toArrayList(this).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) MapMakerInternalMap.toArrayList(this).toArray(tArr);
    }
}
