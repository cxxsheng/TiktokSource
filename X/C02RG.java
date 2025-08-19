package X;

import io.github.alexzhirkevich.compottie.MultiOwnerMutex;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.02RG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RG<T> implements Map<Object, T>, KMutableMap {
    public final LinkedHashMap<Object, T> a = new LinkedHashMap<>();
    public final int b = 10;
    public final MultiOwnerMutex c = new MultiOwnerMutex();

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.a.containsValue(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Object, T>> entrySet() {
        Set<Map.Entry<Object, T>> setEntrySet = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    @Override // java.util.Map
    public final Set<Object> keySet() {
        Set<Object> setKeySet = this.a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return setKeySet;
    }

    @Override // java.util.Map
    public final Collection<T> values() {
        Collection<T> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // java.util.Map
    public final T remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.a.remove(obj);
    }

    public C02RG(int i) {
    }

    @Override // java.util.Map
    public final T get(Object obj) {
        T tRemove;
        if (obj == null || (tRemove = this.a.remove(obj)) == null) {
            return null;
        }
        LIZ(obj, tRemove);
        return tRemove;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Object, ? extends T> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        for (Map.Entry<? extends Object, ? extends T> entry : from.entrySet()) {
            LIZ(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final T put(Object key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return LIZ(key, value);
    }

    public final T LIZ(Object obj, T t2) {
        if (this.b < 1) {
            return t2;
        }
        while (this.b < size()) {
            TypeIntrinsics.asMutableMap(this).remove(CollectionsKt___CollectionsKt.firstOrNull(keySet()));
        }
        return this.a.put(obj, t2);
    }
}
