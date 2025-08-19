package com.bytedance.android.live.broadcastgame.api.model;

import X.C09YJ;
import X.C442401h5;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes.dex */
public final class InteractItemGroupProperty extends HashMap<String, C09YJ> {
    public static final C442401h5 Companion = new Object() { // from class: X.01h5
    };

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, C09YJ>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, C09YJ>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C09YJ> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<C09YJ> values() {
        return getValues();
    }

    @Override // java.util.HashMap, java.util.AbstractMap
    public InteractItemGroupProperty clone() {
        Map map = MapsKt__MapsKt.toMap(this);
        InteractItemGroupProperty interactItemGroupProperty = new InteractItemGroupProperty();
        for (Map.Entry entry : map.entrySet()) {
            interactItemGroupProperty.put(entry.getKey(), entry.getValue());
        }
        return interactItemGroupProperty;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(C09YJ c09yj) {
        return super.containsValue((Object) c09yj);
    }

    public /* bridge */ C09YJ get(String str) {
        return (C09YJ) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C09YJ)) {
            return false;
        }
        return containsValue((C09YJ) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C09YJ get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C09YJ remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final long getGroupCapacity(long j) {
        C09YJ c09yj = (C09YJ) get((Object) String.valueOf(j));
        if (c09yj != null) {
            long j2 = c09yj.b;
            if (j2 == -1) {
                return Long.MAX_VALUE;
            }
            return j2;
        }
        return 0L;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ C09YJ remove(String str) {
        return (C09YJ) super.remove((Object) str);
    }

    public /* bridge */ C09YJ getOrDefault(String str, C09YJ c09yj) {
        return (C09YJ) super.getOrDefault((Object) str, (String) c09yj);
    }

    public /* bridge */ boolean remove(String str, C09YJ c09yj) {
        return super.remove((Object) str, (Object) c09yj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (C09YJ) obj2);
    }

    public final /* bridge */ C09YJ getOrDefault(Object obj, C09YJ c09yj) {
        if (!(obj instanceof String)) {
            return c09yj;
        }
        return getOrDefault((String) obj, c09yj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof C09YJ)) {
            return false;
        }
        return remove((String) obj, (C09YJ) obj2);
    }
}
