package com.bytedance.android.livesdk.interactivity.publicscreen.panel;

import X.C2582509xU;
import X.C2598009zz;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatLikeLinkedHashMap extends LinkedHashMap<Long, C2582509xU> {
    public final int maxCapacity;

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Long, C2582509xU>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Long, C2582509xU>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Long> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C2582509xU> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Long> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<C2582509xU> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(Long l) {
        return super.containsKey((Object) l);
    }

    public /* bridge */ boolean containsValue(C2582509xU c2582509xU) {
        return super.containsValue((Object) c2582509xU);
    }

    public /* bridge */ C2582509xU get(Long l) {
        return (C2582509xU) super.get((Object) l);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        return containsKey((Long) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C2582509xU)) {
            return false;
        }
        return containsValue((C2582509xU) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Long)) {
            return null;
        }
        return get((Long) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C2582509xU remove(Object obj) {
        if (!(obj instanceof Long)) {
            return null;
        }
        return remove((Long) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C2582509xU get(Object obj) {
        if (!(obj instanceof Long)) {
            return null;
        }
        return get((Long) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Long)) {
            return null;
        }
        return remove((Long) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Long, C2582509xU> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > this.maxCapacity) {
            return true;
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends Long, ? extends C2582509xU> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        for (Map.Entry<? extends Long, ? extends C2582509xU> entry : from.entrySet()) {
            put(entry.getKey().longValue(), entry.getValue());
        }
    }

    public /* bridge */ C2582509xU remove(Long l) {
        return (C2582509xU) super.remove((Object) l);
    }

    public /* bridge */ C2582509xU getOrDefault(Long l, C2582509xU c2582509xU) {
        return (C2582509xU) super.getOrDefault((Object) l, (Long) c2582509xU);
    }

    public /* bridge */ boolean remove(Long l, C2582509xU c2582509xU) {
        return super.remove((Object) l, (Object) c2582509xU);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Long)) {
            return obj2;
        }
        return getOrDefault((Long) obj, (C2582509xU) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put(((Number) obj).longValue(), (C2582509xU) obj2);
    }

    public final /* bridge */ C2582509xU getOrDefault(Object obj, C2582509xU c2582509xU) {
        if (!(obj instanceof Long)) {
            return c2582509xU;
        }
        return getOrDefault((Long) obj, c2582509xU);
    }

    public C2582509xU put(long j, C2582509xU value) {
        long j2;
        Intrinsics.checkNotNullParameter(value, "value");
        if (containsKey((Object) Long.valueOf(j))) {
            C2582509xU c2582509xU = (C2582509xU) get((Object) Long.valueOf(j));
            if (c2582509xU != null) {
                j2 = c2582509xU.f;
            } else {
                j2 = 0;
            }
            if (j2 >= value.f) {
                return null;
            }
        }
        super.put((ChatLikeLinkedHashMap) Long.valueOf(j), (Long) value);
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Long) || !(obj2 instanceof C2582509xU)) {
            return false;
        }
        return remove((Long) obj, (C2582509xU) obj2);
    }

    public final void putLikeCount(long j, C2598009zz newLikeCount) {
        long jLongValue;
        long j2;
        long jLongValue2;
        long jLongValue3;
        Intrinsics.checkNotNullParameter(newLikeCount, "newLikeCount");
        long jLongValue4 = 0;
        if (!containsKey((Object) Long.valueOf(j))) {
            C2582509xU c2582509xU = new C2582509xU();
            Long l = newLikeCount.LIZ;
            if (l != null) {
                jLongValue3 = l.longValue();
            } else {
                jLongValue3 = 0;
            }
            c2582509xU.c = jLongValue3;
            Long l2 = newLikeCount.LIZIZ;
            if (l2 != null) {
                jLongValue4 = l2.longValue();
            }
            c2582509xU.f = jLongValue4;
            super.put((ChatLikeLinkedHashMap) Long.valueOf(j), (Long) c2582509xU);
            return;
        }
        Long l3 = newLikeCount.LIZIZ;
        if (l3 != null) {
            jLongValue = l3.longValue();
        } else {
            jLongValue = 0;
        }
        C2582509xU c2582509xU2 = (C2582509xU) get((Object) Long.valueOf(j));
        if (c2582509xU2 != null) {
            j2 = c2582509xU2.f;
        } else {
            j2 = 0;
        }
        if (jLongValue <= j2) {
            return;
        }
        C2582509xU c2582509xU3 = (C2582509xU) get((Object) Long.valueOf(j));
        if (c2582509xU3 != null) {
            Long l4 = newLikeCount.LIZ;
            if (l4 != null) {
                jLongValue2 = l4.longValue();
            } else {
                jLongValue2 = 0;
            }
            c2582509xU3.c = jLongValue2;
        }
        C2582509xU c2582509xU4 = (C2582509xU) get((Object) Long.valueOf(j));
        if (c2582509xU4 == null) {
            return;
        }
        Long l5 = newLikeCount.LIZIZ;
        if (l5 != null) {
            jLongValue4 = l5.longValue();
        }
        c2582509xU4.f = jLongValue4;
    }

    public ChatLikeLinkedHashMap(int i, int i2, float f, boolean z) {
        super(i2, f, z);
        this.maxCapacity = i;
    }
}
