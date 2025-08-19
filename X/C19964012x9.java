package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.feature.producer.time_window.TimeWindowFeatureTrackerConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.12x9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19964012x9 implements InterfaceC19936012sd {
    public static final /* synthetic */ int p = 0;
    public boolean a;
    public TimeWindowFeatureTrackerConfig b;
    public int c;
    public int d;
    public long e;
    public ScheduledFuture<?> h;

    /* renamed from: m, reason: collision with root package name */
    public long f4014m;
    public HashMap<String, HashSet<String>> f = new HashMap<>();
    public HashMap<String, HashSet<String>> g = new HashMap<>();
    public final ConcurrentLinkedDeque<ConcurrentHashMap<String, Object>> i = new ConcurrentLinkedDeque<>();
    public HashMap<Integer, HashMap<String, HashSet<String>>> j = new HashMap<>();
    public final HashMap<String, Float> k = new HashMap<>();
    public final HashMap<String, Object> l = new HashMap<>();
    public long n = 1;
    public final RunnableC19964112xA o = new Runnable() { // from class: X.12xA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Object objLJFF;
            Object objLJFF2;
            C19964012x9 c19964012x9 = this.a;
            if ((!c19964012x9.g.isEmpty()) && c19964012x9.l.isEmpty()) {
                for (Map.Entry<String, HashSet<String>> entry : c19964012x9.g.entrySet()) {
                    String key = entry.getKey();
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        HashMap<String, Object> map = c19964012x9.l;
                        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(key);
                        if (c19948612ufLJIIL != null) {
                            objLJFF2 = c19948612ufLJIIL.LJFF(next, null);
                        } else {
                            objLJFF2 = null;
                        }
                        map.put(next, objLJFF2);
                    }
                }
            }
            if (!this.a.f.isEmpty()) {
                ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
                for (Map.Entry<String, HashSet<String>> entry2 : this.a.f.entrySet()) {
                    String key2 = entry2.getKey();
                    Iterator<String> it2 = entry2.getValue().iterator();
                    while (it2.hasNext()) {
                        String next2 = it2.next();
                        C19948612uf c19948612ufLJIIL2 = C595102Dq.LIZ().LJIIL(key2);
                        if (c19948612ufLJIIL2 != null) {
                            objLJFF = c19948612ufLJIIL2.LJFF(next2, null);
                        } else {
                            objLJFF = null;
                        }
                        concurrentHashMap.put(next2, objLJFF);
                    }
                }
                this.a.i.addFirst(concurrentHashMap);
                int size = this.a.i.size();
                C19964012x9 c19964012x92 = this.a;
                if (size > c19964012x92.c) {
                    c19964012x92.i.pollLast();
                }
                C19964012x9 c19964012x93 = this.a;
                c19964012x93.h = C20010613Bd.LIZ().schedule(c19964012x93.o, c19964012x93.n, TimeUnit.MILLISECONDS);
            }
        }
    };

    public static Float LIZIZ(Object obj) {
        if (obj instanceof Integer) {
            return Float.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Float) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) obj);
        }
        return null;
    }

    public final Object LIZJ(String featureName) {
        HashMap<String, HashSet<String>> map;
        Object objLJFF;
        HashMap<String, HashSet<String>> map2;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (this.b == null) {
            return null;
        }
        if (this.d > 0 && System.currentTimeMillis() - this.f4014m > this.d) {
            if (!this.i.isEmpty()) {
                ConcurrentHashMap<String, Object> first = this.i.getFirst();
                Iterator<ConcurrentHashMap<String, Object>> it = this.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                int i = 0;
                while (it.hasNext()) {
                    ConcurrentHashMap<String, Object> next = it.next();
                    if (i > 0 && this.j.keySet().contains(Integer.valueOf(i)) && (map2 = this.j.get(Integer.valueOf(i))) != null && !map2.isEmpty()) {
                        for (Map.Entry<String, HashSet<String>> entry : map2.entrySet()) {
                            String key = entry.getKey();
                            HashSet<String> value = entry.getValue();
                            Object obj = first.get(key);
                            Object obj2 = next.get(key);
                            Iterator<String> it2 = value.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                String next2 = it2.next();
                                Float fLIZ = LIZ(obj, obj2, next2);
                                if (fLIZ != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("window_");
                                    sb.append(next2);
                                    sb.append('_');
                                    sb.append(key);
                                    sb.append('_');
                                    sb.append(i);
                                    String strRelease = StringBuilderCache.release(sb);
                                    this.k.put(strRelease, fLIZ);
                                    C19948412ud c19948412ud = C19948412ud.LIZIZ;
                                    c19948412ud.getClass();
                                    if (C19948412ud.LIZJ) {
                                        c19948412ud.LIZ(strRelease, fLIZ, false);
                                    }
                                }
                            }
                        }
                    }
                    i++;
                }
            }
            if (!this.g.isEmpty() && !this.l.isEmpty() && (map = this.j.get(0)) != null) {
                for (Map.Entry<String, HashSet<String>> entry2 : this.g.entrySet()) {
                    String key2 = entry2.getKey();
                    Iterator<String> it3 = entry2.getValue().iterator();
                    while (it3.hasNext()) {
                        String next3 = it3.next();
                        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(key2);
                        if (c19948612ufLJIIL != null) {
                            objLJFF = c19948612ufLJIIL.LJFF(next3, null);
                        } else {
                            objLJFF = null;
                        }
                        Object obj3 = this.l.get(next3);
                        HashSet<String> hashSet = map.get(next3);
                        if (hashSet != null) {
                            Iterator<String> it4 = hashSet.iterator();
                            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                String next4 = it4.next();
                                Float fLIZ2 = LIZ(objLJFF, obj3, next4);
                                if (fLIZ2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("window_");
                                    sb2.append(next4);
                                    sb2.append('_');
                                    sb2.append(next3);
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    this.k.put(strRelease2, fLIZ2);
                                    C19948412ud c19948412ud2 = C19948412ud.LIZIZ;
                                    c19948412ud2.getClass();
                                    if (C19948412ud.LIZJ) {
                                        c19948412ud2.LIZ(strRelease2, fLIZ2, false);
                                    }
                                }
                            }
                        }
                        this.l.put(next3, objLJFF);
                    }
                }
            }
            this.f4014m = System.currentTimeMillis();
        }
        return this.k.get(featureName);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                ScheduledFuture<?> scheduledFuture = this.h;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    return;
                }
                return;
            }
            this.i.clear();
            this.k.clear();
            this.f4014m = 0L;
            this.h = C20010613Bd.LIZ().schedule(this.o, this.e, TimeUnit.MILLISECONDS);
        }
    }

    public static Float LIZ(Object obj, Object obj2, String str) {
        Float fLIZIZ = LIZIZ(obj);
        if (fLIZIZ != null) {
            float fFloatValue = fLIZIZ.floatValue();
            Float fLIZIZ2 = LIZIZ(obj2);
            if (fLIZIZ2 != null) {
                float fFloatValue2 = fLIZIZ2.floatValue();
                int iHashCode = str.hashCode();
                if (iHashCode != -1237458489) {
                    if (iHashCode != 3347397) {
                        if (iHashCode == 95468472 && str.equals("delta")) {
                            return Float.valueOf(fFloatValue - fFloatValue2);
                        }
                        return null;
                    }
                    if (str.equals("mean")) {
                        return Float.valueOf((fFloatValue2 + fFloatValue) / 2);
                    }
                    return null;
                }
                if (str.equals("growth")) {
                    float f = 0.0f;
                    if (!Intrinsics.areEqual(obj, Float.valueOf(0.0f))) {
                        if (fFloatValue2 == 0.0f) {
                            f = 1.0f;
                        } else {
                            f = (fFloatValue - fFloatValue2) / fFloatValue2;
                        }
                    }
                    return Float.valueOf(f);
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
