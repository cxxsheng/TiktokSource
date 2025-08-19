package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Z7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898700Z7h {
    public final String LIZ;
    public final String LIZIZ;
    public volatile Map<String, C898790Z7q> LIZJ;
    public final CopyOnWriteArrayList<ConcurrentHashSet<C895260YxV>> LIZLLL;
    public final CopyOnWriteArrayList<ConcurrentHashSet<C895260YxV>> LJ;
    public final ConcurrentHashSet<C895260YxV> LJFF;
    public final HashMap<String, String> LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final long LIZJ() {
        return this.LJIIJ;
    }

    public final long LIZLLL() {
        return this.LJIIJJI;
    }

    public final boolean LJI() {
        return this.LJIIL;
    }

    public final float LIZIZ() {
        float f = this.LJII;
        if (f < 0.0f) {
            int size = this.LIZJ.size();
            Iterator<T> it = this.LIZJ.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((C898790Z7q) it.next()).LIZIZ.contains("first_chunk")) {
                    i++;
                }
            }
            if (size > 0) {
                this.LJII = i / size;
            } else {
                this.LJII = 0.0f;
            }
            return this.LJII;
        }
        return f;
    }

    public final float LJ() {
        float f = this.LJIIIZ;
        if (f < 0.0f) {
            int size = this.LJFF.size();
            ConcurrentHashSet<C895260YxV> concurrentHashSet = this.LJFF;
            ArrayList arrayList = new ArrayList();
            Iterator<C895260YxV> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                C895260YxV next = it.next();
                if (next.LIZIZ) {
                    arrayList.add(next);
                }
            }
            int size2 = arrayList.size();
            if (size > 0) {
                this.LJIIIZ = size2 / size;
            } else {
                this.LJIIIZ = 0.0f;
            }
            return this.LJIIIZ;
        }
        return f;
    }

    public final float LJFF() {
        float f = this.LJIIIIZZ;
        if (f < 0.0f) {
            int size = this.LJFF.size();
            Iterator<T> it = this.LIZJ.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((C898790Z7q) it.next()).LIZIZ.contains("first_chunk")) {
                    i++;
                }
            }
            if (i > 0) {
                this.LJIIIIZZ = i / size;
            } else {
                this.LJIIIIZZ = 0.0f;
            }
            return this.LJIIIIZZ;
        }
        return f;
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        int i = 0;
        for (Map.Entry<String, String> entry : this.LJI.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error_card_type_name_");
            sb.append(i);
            jSONObject.put(StringBuilderCache.release(sb), entry.getValue());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error_card_schema_");
            sb2.append(i);
            jSONObject.put(StringBuilderCache.release(sb2), entry.getKey());
            i++;
        }
    }

    public final void LJIIIIZZ(ResponseStatus responseStatus, Set<String> set) {
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
        ConcurrentHashSet<C895260YxV> concurrentHashSet = new ConcurrentHashSet<>();
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                concurrentHashSet.add(new C895260YxV((String) it.next()));
            }
        }
        int i = C898720Z7j.LIZ[responseStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.LIZLLL.add(concurrentHashSet);
                        return;
                    }
                    return;
                } else {
                    this.LJFF.addAll(concurrentHashSet);
                    this.LJ.add(concurrentHashSet);
                    return;
                }
            }
            int size = this.LIZLLL.size() - 1;
            if (size < 0) {
                return;
            }
            this.LJFF.addAll(this.LIZLLL.get(size));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forecast_chunk_");
            sb.append(size);
            String strRelease = StringBuilderCache.release(sb);
            for (C898790Z7q c898790Z7q : this.LIZJ.values()) {
                if (c898790Z7q.LIZIZ.contains(strRelease)) {
                    c898790Z7q.LIZIZ.add("first_chunk");
                }
            }
            return;
        }
        this.LJFF.addAll(concurrentHashSet);
    }

    public final void LJII(long j, long j2) throws JSONException {
        boolean z;
        boolean z2;
        float f;
        int iIntValue;
        int iIntValue2;
        float f2;
        float f3;
        float f4;
        int iIntValue3;
        int i;
        int iIntValue4;
        if (this.LJIILIIL) {
            return;
        }
        this.LJIIJ = j;
        this.LJIIJJI = j2;
        if (j > j2 && j > 0) {
            z = false;
        } else {
            z = true;
        }
        this.LJIIL = z;
        Map<String, C898790Z7q> map = this.LIZJ;
        if (map != null && !map.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        float f5 = 0.0f;
        if (z2) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            jSONObject.put("enter_method", this.LIZ);
            jSONObject.put("use_ratio", 0);
            jSONObject.put("hit_ratio", 0);
            jSONObject.put("preload_create_time", j);
            jSONObject.put("preload_remain_time", j2);
            jSONObject.put("is_time_enough_for_preload", this.LJIIL ? 1 : 0);
            int size = this.LJFF.size();
            ConcurrentHashSet<C895260YxV> concurrentHashSet = this.LJFF;
            ArrayList arrayList = new ArrayList();
            Iterator<C895260YxV> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                C895260YxV next = it.next();
                if (next.LIZIZ) {
                    arrayList.add(next);
                }
            }
            int size2 = arrayList.size();
            if (size != 0) {
                f5 = size2 / size;
            }
            jSONObject.put("reuse_ratio", Float.valueOf(f5));
            LIZ(jSONObject);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_preload_cache_hit_monitor", jSONObject, "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadCacheHitMonitor", "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadCacheHitMonitor", "sendEvent", "(JJ)V", "0");
            this.LJIILIIL = true;
            return;
        }
        int size3 = this.LIZJ.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, C898790Z7q>> it2 = this.LIZJ.entrySet().iterator();
        while (it2.hasNext()) {
            String str = it2.next().getValue().LIZ;
            Integer num = (Integer) linkedHashMap.get(str);
            if (num != null) {
                iIntValue4 = num.intValue();
            } else {
                iIntValue4 = 0;
            }
            linkedHashMap.put(str, Integer.valueOf(iIntValue4 + 1));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator<ConcurrentHashSet<C895260YxV>> it3 = this.LIZLLL.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            ConcurrentHashSet<C895260YxV> next2 = it3.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ConcurrentHashSet<C895260YxV> concurrentHashSet2 = next2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forecast_chunk_");
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                linkedHashMap4.put(str2, new C898780Z7p(str2, ((Number) entry.getValue()).intValue(), 0));
            }
            linkedHashMap2.put(strRelease, linkedHashMap4);
            int size4 = concurrentHashSet2.size();
            Intrinsics.checkNotNull(concurrentHashSet2);
            ArrayList arrayList2 = new ArrayList();
            Iterator<C895260YxV> it4 = concurrentHashSet2.iterator();
            while (it4.hasNext()) {
                C895260YxV next3 = it4.next();
                if (next3.LIZIZ) {
                    arrayList2.add(next3);
                }
            }
            linkedHashMap3.put(strRelease, new Pair(Integer.valueOf(size4), Integer.valueOf(arrayList2.size())));
            i2 = i3;
        }
        Iterator<ConcurrentHashSet<C895260YxV>> it5 = this.LJ.iterator();
        int i4 = 0;
        while (it5.hasNext()) {
            ConcurrentHashSet<C895260YxV> next4 = it5.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ConcurrentHashSet<C895260YxV> concurrentHashSet3 = next4;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real_data_chunk_");
            sb2.append(i4);
            String strRelease2 = StringBuilderCache.release(sb2);
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str3 = (String) entry2.getKey();
                linkedHashMap5.put(str3, new C898780Z7p(str3, ((Number) entry2.getValue()).intValue(), 0));
            }
            linkedHashMap2.put(strRelease2, linkedHashMap5);
            int size5 = concurrentHashSet3.size();
            Intrinsics.checkNotNull(concurrentHashSet3);
            ArrayList arrayList3 = new ArrayList();
            Iterator<C895260YxV> it6 = concurrentHashSet3.iterator();
            while (it6.hasNext()) {
                C895260YxV next5 = it6.next();
                if (next5.LIZIZ) {
                    arrayList3.add(next5);
                }
            }
            linkedHashMap3.put(strRelease2, new Pair(Integer.valueOf(size5), Integer.valueOf(arrayList3.size())));
            i4 = i5;
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            String str4 = (String) entry3.getKey();
            linkedHashMap6.put(str4, new C898780Z7p(str4, ((Number) entry3.getValue()).intValue(), 0));
        }
        linkedHashMap2.put("first_chunk", linkedHashMap6);
        int size6 = this.LJFF.size();
        ConcurrentHashSet<C895260YxV> concurrentHashSet4 = this.LJFF;
        ArrayList arrayList4 = new ArrayList();
        Iterator<C895260YxV> it7 = concurrentHashSet4.iterator();
        while (it7.hasNext()) {
            C895260YxV next6 = it7.next();
            if (next6.LIZIZ) {
                arrayList4.add(next6);
            }
        }
        linkedHashMap3.put("first_chunk", new Pair(Integer.valueOf(size6), Integer.valueOf(arrayList4.size())));
        Iterator<Map.Entry<String, C898790Z7q>> it8 = this.LIZJ.entrySet().iterator();
        while (it8.hasNext()) {
            C898790Z7q value = it8.next().getValue();
            String str5 = value.LIZ;
            Iterator<String> it9 = value.LIZIZ.iterator();
            while (it9.hasNext()) {
                String next7 = it9.next();
                Map linkedHashMap7 = (Map) linkedHashMap2.get(next7);
                if (linkedHashMap7 == null) {
                    linkedHashMap7 = new LinkedHashMap();
                }
                C898780Z7p c898780Z7p = (C898780Z7p) linkedHashMap7.get(str5);
                if (c898780Z7p == null) {
                    Integer num2 = (Integer) linkedHashMap.get(str5);
                    if (num2 != null) {
                        iIntValue3 = num2.intValue();
                        i = 0;
                    } else {
                        iIntValue3 = 0;
                        i = 0;
                    }
                    c898780Z7p = new C898780Z7p(str5, iIntValue3, i);
                }
                c898780Z7p.LIZJ++;
                linkedHashMap7.put(str5, c898780Z7p);
                linkedHashMap2.put(next7, linkedHashMap7);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Scene.SCENE_SERVICE, this.LIZIZ);
        jSONObject2.put("enter_method", this.LIZ);
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            String str6 = (String) entry4.getKey();
            int i6 = 0;
            int i7 = 0;
            for (Map.Entry entry5 : ((Map) entry4.getValue()).entrySet()) {
                i6++;
                Object key = entry5.getKey();
                C898780Z7p c898780Z7p2 = (C898780Z7p) entry5.getValue();
                int i8 = c898780Z7p2.LIZIZ;
                int i9 = c898780Z7p2.LIZJ;
                if (i8 == 0) {
                    f4 = 0.0f;
                } else {
                    f4 = i9 / i8;
                }
                i7 += i9;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str6);
                sb3.append("_card_type_name_");
                sb3.append(i6);
                jSONObject2.put(StringBuilderCache.release(sb3), key);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str6);
                sb4.append("_card_type_name_");
                sb4.append(i6);
                sb4.append("_hit_ratio");
                jSONObject2.put(StringBuilderCache.release(sb4), Float.valueOf(f4));
                if (StringsKt__StringsKt.contains$default((CharSequence) str6, (CharSequence) "first_chunk", false, 2, (Object) null)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("card_type_name_");
                    sb5.append(i6);
                    jSONObject2.put(StringBuilderCache.release(sb5), key);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("card_type_name_");
                    sb6.append(i6);
                    sb6.append("_hit_ratio");
                    jSONObject2.put(StringBuilderCache.release(sb6), Float.valueOf(f4));
                }
            }
            if (size3 == 0) {
                f = 0.0f;
            } else {
                f = i7 / size3;
            }
            Pair pair = (Pair) linkedHashMap3.get(str6);
            if (pair != null) {
                iIntValue = ((Number) pair.getFirst()).intValue();
            } else {
                iIntValue = 0;
            }
            Pair pair2 = (Pair) linkedHashMap3.get(str6);
            if (pair2 != null) {
                iIntValue2 = ((Number) pair2.getSecond()).intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue == 0) {
                f2 = 0.0f;
            } else {
                f2 = i7 / iIntValue;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str6);
            sb7.append("_use_ratio");
            jSONObject2.put(StringBuilderCache.release(sb7), Float.valueOf(f2));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(str6);
            sb8.append("_hit_ratio");
            jSONObject2.put(StringBuilderCache.release(sb8), Float.valueOf(f));
            if (StringsKt__StringsKt.contains$default((CharSequence) str6, (CharSequence) "first_chunk", false, 2, (Object) null)) {
                if (iIntValue == 0) {
                    f3 = 0.0f;
                } else {
                    f3 = iIntValue2 / iIntValue;
                }
                this.LJII = f;
                this.LJIIIIZZ = f2;
                this.LJIIIZ = f3;
                jSONObject2.put("use_ratio", Float.valueOf(f2));
                jSONObject2.put("hit_ratio", Float.valueOf(f));
                jSONObject2.put("reuse_ratio", Float.valueOf(f3));
                jSONObject2.put("preload_create_time", j);
                jSONObject2.put("preload_remain_time", j2);
                jSONObject2.put("is_time_enough_for_preload", this.LJIIL ? 1 : 0);
            }
        }
        LIZ(jSONObject2);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_preload_cache_hit_monitor", jSONObject2, "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadCacheHitMonitor", "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadCacheHitMonitor", "sendEvent", "(JJ)V", "0");
        this.LJIILIIL = true;
    }

    public C898700Z7h(String keyword, String searchSource, String scene, Map<String, C898790Z7q> preloadCachedViewHolderHashcodeSet) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadCachedViewHolderHashcodeSet, "preloadCachedViewHolderHashcodeSet");
        this.LIZ = searchSource;
        this.LIZIZ = scene;
        this.LIZJ = preloadCachedViewHolderHashcodeSet;
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = new CopyOnWriteArrayList<>();
        this.LJFF = new ConcurrentHashSet<>();
        this.LJI = new HashMap<>();
        this.LJII = -1.0f;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = -1.0f;
    }
}
