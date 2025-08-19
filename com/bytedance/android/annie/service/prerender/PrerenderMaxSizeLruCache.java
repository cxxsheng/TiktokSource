package com.bytedance.android.annie.service.prerender;

import com.bytedance.android.annie.api.card.HybridCard;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class PrerenderMaxSizeLruCache<V extends WeakReference<HybridCard>> extends LinkedHashMap<String, V> {
    public final int maxSize;

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, V>> entrySet() {
        return (Set<Map.Entry<String, V>>) getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, WeakReference<?>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<WeakReference<?>> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(WeakReference<?> weakReference) {
        return super.containsValue((Object) weakReference);
    }

    public /* bridge */ WeakReference<?> get(String str) {
        return (WeakReference) super.get((Object) str);
    }

    public PrerenderMaxSizeLruCache(int i) {
        super(i, 0.75f, true);
        this.maxSize = i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        return containsValue((WeakReference<?>) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (V) get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, V> entry) {
        if (size() > this.maxSize) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (V) remove((String) obj);
    }

    public /* bridge */ WeakReference<?> remove(String str) {
        return (WeakReference) super.remove((Object) str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ WeakReference<?> getOrDefault(String str, WeakReference<?> weakReference) {
        return (WeakReference) super.getOrDefault((Object) str, (String) weakReference);
    }

    public /* bridge */ boolean remove(String str, WeakReference<?> weakReference) {
        return super.remove((Object) str, (Object) weakReference);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (WeakReference<?>) obj2);
    }

    public final /* bridge */ WeakReference getOrDefault(Object obj, WeakReference weakReference) {
        if (!(obj instanceof String)) {
            return weakReference;
        }
        return getOrDefault((String) obj, (WeakReference<?>) weakReference);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof WeakReference)) {
            return false;
        }
        return remove((String) obj, (WeakReference<?>) obj2);
    }
}
