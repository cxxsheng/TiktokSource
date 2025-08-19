package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettingsKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class ConcurrentMapC2213961BeB implements ConcurrentMap<Long, List<? extends Long>> {
    public static final ConcurrentMapC2213961BeB b = new ConcurrentMapC2213961BeB();
    public final /* synthetic */ ConcurrentMap<Long, List<Long>> a = (ConcurrentMap) IMSetReadStateSettingsKt.LIZ.getValue();

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Long, ? extends List<? extends Long>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.putAll(from);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Long, List<Long>>> entrySet() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public final Set<Long> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Collection<List<Long>> values() {
        return this.a.values();
    }

    public final String toString() {
        return keySet().toString();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null && !(obj instanceof Long)) {
            return false;
        }
        return this.a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj != null && !(obj instanceof List)) {
            return false;
        }
        return this.a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj != null && !(obj instanceof Long)) {
            return null;
        }
        return this.a.get(obj);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (obj != null && !(obj instanceof Long)) {
            return null;
        }
        return this.a.remove(obj);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.a.put(obj, obj2);
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        return this.a.putIfAbsent(obj, obj2);
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final Object replace(Object obj, Object obj2) {
        return this.a.replace(obj, obj2);
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        boolean z;
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof Long;
        }
        if (!z) {
            return false;
        }
        if (obj2 != null && !(obj2 instanceof List)) {
            return false;
        }
        return this.a.remove(obj, obj2);
    }

    @Override // java.util.concurrent.ConcurrentMap, java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        return this.a.replace(obj, obj2, obj3);
    }
}
