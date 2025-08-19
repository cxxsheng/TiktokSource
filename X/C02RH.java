package X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.02RH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RH implements Map<Integer, String>, KMutableMap {
    public final ConcurrentHashMap<Integer, String> a;
    public final ConcurrentHashMap<String, Integer> b;

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Integer, ? extends String> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.putAll(from);
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Integer, String>> entrySet() {
        Set<Map.Entry<Integer, String>> setEntrySet = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    @Override // java.util.Map
    public final Set<Integer> keySet() {
        Set<Integer> setKeySet = this.a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return setKeySet;
    }

    @Override // java.util.Map
    public final Collection<String> values() {
        Collection<String> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    public C02RH(ConcurrentHashMap<Integer, String> actualMap) {
        Intrinsics.checkNotNullParameter(actualMap, "actualMap");
        this.a = actualMap;
        this.b = new ConcurrentHashMap<>();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return this.a.containsKey(Integer.valueOf(((Number) obj).intValue()));
    }

    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        if (!(value instanceof String)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.containsValue(value);
    }

    @Override // java.util.Map
    public final String get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return this.a.get(Integer.valueOf(((Number) obj).intValue()));
    }

    @Override // java.util.Map
    public final String remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return this.a.remove(Integer.valueOf(((Number) obj).intValue()));
    }

    @Override // java.util.Map
    public final String put(Integer num, String value) {
        int iIntValue = num.intValue();
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.put(value, Integer.valueOf(iIntValue));
        return this.a.put(Integer.valueOf(iIntValue), value);
    }
}
