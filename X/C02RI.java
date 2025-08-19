package X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.02RI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RI implements Map<String, Map<String, Object>>, KMutableMap {
    public final Map<String, Map<String, Object>> a;

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends Map<String, Object>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.putAll(from);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, Map<String, Object>>> entrySet() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Collection<Map<String, Object>> values() {
        return this.a.values();
    }

    public C02RI(Map map) {
        this.a = map;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object key) {
        if (!(key instanceof String)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.containsKey(key);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        if (!TypeIntrinsics.isMutableMap(value)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.containsValue(value);
    }

    @Override // java.util.Map
    public final Map<String, Object> get(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.get(key);
    }

    @Override // java.util.Map
    public final Map<String, Object> remove(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.remove(key);
    }

    @Override // java.util.Map
    public final Map<String, Object> put(String key, Map<String, Object> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.put(key, value);
    }
}
