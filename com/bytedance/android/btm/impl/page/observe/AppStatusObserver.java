package com.bytedance.android.btm.impl.page.observe;

import X.C1F0Y;
import X.C438700H2b;
import X.InterfaceC2214161BeV;
import X.InterfaceC2214971Bfo;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AppStatusObserver implements InterfaceC2214971Bfo {
    public static int b;
    public static C438700H2b<Activity> c;
    public static long d;
    public static long e;
    public static int g;
    public static long h;
    public static final AppStatusObserver j = new AppStatusObserver();
    public static final Set<InterfaceC2214161BeV> a = new LinkedHashSet();
    public static volatile int f = -1;
    public static final Map<Long, Long> i = Collections.synchronizedMap(new LinkedHashMap<Long, Long>() { // from class: com.bytedance.android.btm.impl.page.observe.AppStatusObserver$switchTimeMap$1
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Long, Long>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection getValues() {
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
        public final /* bridge */ Collection<Long> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(Long l) {
            return super.containsKey((Object) l);
        }

        public /* bridge */ boolean containsValue(Long l) {
            return super.containsValue((Object) l);
        }

        public /* bridge */ Long get(Long l) {
            return (Long) super.get((Object) l);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof Long) {
                return containsKey((Long) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof Long) {
                return containsValue((Long) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof Long) {
                return get((Long) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof Long) {
                return remove((Long) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Long, Long> entry) {
            if (size() >= 200) {
                return true;
            }
            return false;
        }

        public /* bridge */ Long remove(Long l) {
            return (Long) super.remove((Object) l);
        }

        public /* bridge */ Long getOrDefault(Long l, Long l2) {
            return (Long) super.getOrDefault((Object) l, l2);
        }

        public /* bridge */ boolean remove(Long l, Long l2) {
            return super.remove((Object) l, (Object) l2);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            if (obj instanceof Long) {
                return getOrDefault((Long) obj, (Long) obj2);
            }
            return obj2;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof Long) && (obj2 instanceof Long)) {
                return remove((Long) obj, (Long) obj2);
            }
            return false;
        }
    });

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // X.InterfaceC2214971Bfo
    public final int LJJLIIIJILLIZJL() {
        return g;
    }

    @Override // X.InterfaceC2214971Bfo
    public final long LJJLIL() {
        return h;
    }

    @Override // X.InterfaceC2214971Bfo
    public final Set<Activity> LJJIJIIJI() {
        return new LinkedHashSet();
    }

    @Override // X.InterfaceC2214971Bfo
    public final boolean isAppBackground() {
        if (f == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2214971Bfo
    public final Activity getTopActivity() {
        C438700H2b<Activity> c438700H2b = c;
        if (c438700H2b != null) {
            return c438700H2b.get();
        }
        return null;
    }

    @Override // X.InterfaceC2214971Bfo
    public final void LJJIFFI(InterfaceC2214161BeV interfaceC2214161BeV) {
        if (interfaceC2214161BeV != null) {
            a.add(interfaceC2214161BeV);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i2 = g - 1;
        g = i2;
        if (i2 == 0) {
            h = 0L;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (b == 0) {
            b = activity.hashCode();
        }
        c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (activity.hashCode() == b) {
            b = 0;
            f = 0;
            e = System.currentTimeMillis();
            Map<Long, Long> synchronizedMap = i;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            synchronizedMap.put(Long.valueOf(e), 0L);
            Iterator<InterfaceC2214161BeV> it = a.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(activity);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        f = 1;
        int i2 = b;
        b = activity.hashCode();
        c = new C438700H2b<>(activity);
        if (i2 == 0) {
            f = 1;
            d = System.currentTimeMillis();
            Map<Long, Long> synchronizedMap = i;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            Map.Entry entryLIZLLL = C1F0Y.LIZLLL(synchronizedMap);
            if (entryLIZLLL != null) {
                synchronizedMap.put(entryLIZLLL.getKey(), Long.valueOf(d));
            }
            Iterator<InterfaceC2214161BeV> it = a.iterator();
            while (it.hasNext()) {
                it.next().LIZ(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        g++;
        h = SystemClock.elapsedRealtime();
    }

    @Override // X.InterfaceC2214971Bfo
    public final ConcurrentHashMap<Long, Long> LJLILLLLZI(long j2, long j3) {
        ConcurrentHashMap<Long, Long> concurrentHashMap = new ConcurrentHashMap<>();
        Map<Long, Long> synchronizedMap = i;
        Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
        for (Map.Entry<Long, Long> entry : synchronizedMap.entrySet()) {
            if (entry.getKey().longValue() > j2 && entry.getKey().longValue() < j3 && entry.getValue().longValue() > 0) {
                Long key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                Long value = entry.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                concurrentHashMap.put(key, value);
            }
        }
        return concurrentHashMap;
    }
}
