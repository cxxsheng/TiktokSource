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
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AppStatusObserverV2 implements InterfaceC2214971Bfo {
    public static C438700H2b<Activity> c;
    public static Boolean g;
    public static long h;
    public static long i;
    public static long j;
    public static final AppStatusObserverV2 l = new AppStatusObserverV2();
    public static final LinkedList<Activity> a = new LinkedList<>();
    public static final WeakHashMap<Activity, Object> b = new WeakHashMap<>();
    public static final WeakHashMap<Activity, Object> d = new WeakHashMap<>();
    public static final Object e = new Object();
    public static final WeakHashMap<InterfaceC2214161BeV, Object> f = new WeakHashMap<>();
    public static final Map<Long, Long> k = Collections.synchronizedMap(new LinkedHashMap<Long, Long>() { // from class: com.bytedance.android.btm.impl.page.observe.AppStatusObserverV2$switchTimeMap$1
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

        public /* bridge */ boolean containsKey(Long l2) {
            return super.containsKey((Object) l2);
        }

        public /* bridge */ boolean containsValue(Long l2) {
            return super.containsValue((Object) l2);
        }

        public /* bridge */ Long get(Long l2) {
            return (Long) super.get((Object) l2);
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

        public /* bridge */ Long remove(Long l2) {
            return (Long) super.remove((Object) l2);
        }

        public /* bridge */ Long getOrDefault(Long l2, Long l3) {
            return (Long) super.getOrDefault((Object) l2, l3);
        }

        public /* bridge */ boolean remove(Long l2, Long l3) {
            return super.remove((Object) l2, (Object) l3);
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

    @Override // X.InterfaceC2214971Bfo
    public final long LJJLIL() {
        return h;
    }

    @Override // X.InterfaceC2214971Bfo
    public final Set<Activity> LJJIJIIJI() {
        Set<Activity> setKeySet = d.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "sResumedActivities.keys");
        return setKeySet;
    }

    @Override // X.InterfaceC2214971Bfo
    public final synchronized int LJJLIIIJILLIZJL() {
        return a.size();
    }

    @Override // X.InterfaceC2214971Bfo
    public final boolean isAppBackground() {
        Boolean bool = g;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC2214971Bfo
    public final synchronized Activity getTopActivity() {
        Activity activity;
        C438700H2b<Activity> c438700H2b = c;
        if (c438700H2b != null) {
            activity = c438700H2b.get();
        } else {
            activity = null;
        }
        return activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b.put(activity, e);
    }

    @Override // X.InterfaceC2214971Bfo
    public final void LJJIFFI(InterfaceC2214161BeV interfaceC2214161BeV) {
        if (interfaceC2214161BeV != null) {
            WeakHashMap<InterfaceC2214161BeV, Object> weakHashMap = f;
            if (!weakHashMap.containsKey(interfaceC2214161BeV)) {
                weakHashMap.put(interfaceC2214161BeV, e);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        LinkedList<Activity> linkedList = a;
        linkedList.remove(activity);
        if (linkedList.size() == 0) {
            h = 0L;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c = null;
        d.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        WeakHashMap<Activity, Object> weakHashMap = b;
        weakHashMap.remove(activity);
        if (Intrinsics.areEqual(g, Boolean.FALSE) && weakHashMap.isEmpty()) {
            g = Boolean.TRUE;
            j = System.currentTimeMillis();
            Map<Long, Long> synchronizedMap = k;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            synchronizedMap.put(Long.valueOf(j), 0L);
            WeakHashMap<InterfaceC2214161BeV, Object> weakHashMap2 = f;
            if (!weakHashMap2.isEmpty()) {
                Iterator<InterfaceC2214161BeV> it = weakHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(activity);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        c = new C438700H2b<>(activity);
        d.put(activity, e);
        Boolean bool = g;
        if (bool == null) {
            g = Boolean.FALSE;
            i = System.currentTimeMillis();
            Map<Long, Long> synchronizedMap = k;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            Map.Entry entryLIZLLL = C1F0Y.LIZLLL(synchronizedMap);
            if (entryLIZLLL != null) {
                synchronizedMap.put(entryLIZLLL.getKey(), Long.valueOf(i));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return;
        }
        g = Boolean.FALSE;
        i = System.currentTimeMillis();
        Map<Long, Long> synchronizedMap2 = k;
        Intrinsics.checkExpressionValueIsNotNull(synchronizedMap2, "synchronizedMap");
        Map.Entry entryLIZLLL2 = C1F0Y.LIZLLL(synchronizedMap2);
        if (entryLIZLLL2 != null) {
            synchronizedMap2.put(entryLIZLLL2.getKey(), Long.valueOf(i));
        }
        WeakHashMap<InterfaceC2214161BeV, Object> weakHashMap = f;
        if (weakHashMap.isEmpty()) {
            return;
        }
        Iterator<InterfaceC2214161BeV> it = weakHashMap.keySet().iterator();
        while (it.hasNext()) {
            it.next().LIZ(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        LinkedList<Activity> linkedList = a;
        linkedList.remove(activity);
        linkedList.add(activity);
        h = SystemClock.elapsedRealtime();
    }

    @Override // X.InterfaceC2214971Bfo
    public final ConcurrentHashMap<Long, Long> LJLILLLLZI(long j2, long j3) {
        ConcurrentHashMap<Long, Long> concurrentHashMap = new ConcurrentHashMap<>();
        Map<Long, Long> synchronizedMap = k;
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
