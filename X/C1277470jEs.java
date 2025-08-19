package X;

import android.app.ActivityManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureMemoryConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277470jEs extends C19948612uf {
    public static boolean c;
    public static ScheduledFuture<?> f;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static ActivityManager l;

    /* renamed from: m, reason: collision with root package name */
    public static int f3115m;
    public static boolean n;
    public static final C1277470jEs b = new C1277470jEs();
    public static int d = 5;
    public static long e = 15000;
    public static final RunnableC1277460jEr o = RunnableC1277460jEr.a;

    public static void LJIIJ() {
        if (c && n) {
            ScheduledFuture<?> scheduledFuture = f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            C1277490jEu.LIZIZ.clear();
            n = false;
        }
    }

    public static void LJIIJJI() {
        if (c && !n) {
            f = C20010613Bd.LIZ().scheduleWithFixedDelay(o, 0L, e, TimeUnit.MILLISECONDS);
            n = true;
        }
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureMemoryConfig fTypeMemory;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeMemory = features.getFTypeMemory()) != null && fTypeMemory.getEnable()) {
            c = true;
            d = fTypeMemory.getRange();
            e = fTypeMemory.getCollectGap();
            List<String> subTypeList = fTypeMemory.getSubTypeList();
            if (subTypeList == null) {
                subTypeList = CollectionsKt__CollectionsKt.emptyList();
            }
            g = subTypeList.contains("gc");
            h = subTypeList.contains("pss");
            i = subTypeList.contains("dirty");
            j = subTypeList.contains("clean");
            k = subTypeList.contains("memory");
            if ((h || i || j) && l == null) {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                l = (ActivityManager) systemService;
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || features.getFTypeMemory() == null || !c) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        int i2 = d;
        if (i2 > 0) {
            ConcurrentLinkedDeque<C1277490jEu> concurrentLinkedDeque = C1277490jEu.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<C1277490jEu> it = C1277490jEu.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                arrayList.add(it.next());
                if (arrayList.size() >= i2) {
                    break;
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Object obj = arrayList.get(i3);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                C0ISC c0isc = (C0ISC) obj;
                if (g) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gc_count_");
                    sb.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_count", 0.0f)));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("gc_time_");
                    sb2.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb2), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_time", 0.0f)));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("gc_bytes_allocated_");
                    sb3.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb3), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_bytes_allocated", 0.0f)));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("gc_bytes_freed_");
                    sb4.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb4), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_bytes_freed", 0.0f)));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("gc_block_count_");
                    sb5.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb5), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_block_count", 0.0f)));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("gc_block_time_");
                    sb6.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb6), Float.valueOf(C19948712ug.LIZJ(c0isc, "gc_block_time", 0.0f)));
                }
                if (h) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("native_pss_");
                    sb7.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb7), Float.valueOf(C19948712ug.LIZJ(c0isc, "native_pss", 0.0f)));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("dalvik_pss_");
                    sb8.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb8), Float.valueOf(C19948712ug.LIZJ(c0isc, "dalvik_pss", 0.0f)));
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("other_pss_");
                    sb9.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb9), Float.valueOf(C19948712ug.LIZJ(c0isc, "other_pss", 0.0f)));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("total_pss_");
                    sb10.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb10), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_pss", 0.0f)));
                }
                if (i) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("native_private_dirty_");
                    sb11.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb11), Float.valueOf(C19948712ug.LIZJ(c0isc, "native_private_dirty", 0.0f)));
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("other_private_dirty_");
                    sb12.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb12), Float.valueOf(C19948712ug.LIZJ(c0isc, "other_private_dirty", 0.0f)));
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("dalvik_private_dirty_");
                    sb13.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb13), Float.valueOf(C19948712ug.LIZJ(c0isc, "dalvik_private_dirty", 0.0f)));
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("dalvik_shared_dirty_");
                    sb14.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb14), Float.valueOf(C19948712ug.LIZJ(c0isc, "dalvik_shared_dirty", 0.0f)));
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("native_shared_dirty_");
                    sb15.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb15), Float.valueOf(C19948712ug.LIZJ(c0isc, "native_shared_dirty", 0.0f)));
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("total_private_dirty_");
                    sb16.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb16), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_private_dirty", 0.0f)));
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append("total_shared_dirty_");
                    sb17.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb17), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_shared_dirty", 0.0f)));
                    StringBuilder sb18 = StringBuilderCache.get();
                    sb18.append("other_shared_dirty_");
                    sb18.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb18), Float.valueOf(C19948712ug.LIZJ(c0isc, "other_shared_dirty", 0.0f)));
                }
                if (j) {
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append("total_private_clean_");
                    sb19.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb19), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_private_clean", 0.0f)));
                    StringBuilder sb20 = StringBuilderCache.get();
                    sb20.append("total_shared_clean_");
                    sb20.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb20), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_shared_clean", 0.0f)));
                }
                if (k) {
                    StringBuilder sb21 = StringBuilderCache.get();
                    sb21.append("total_java_memory_");
                    sb21.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb21), Float.valueOf(C19948712ug.LIZJ(c0isc, "total_java_memory", 0.0f)));
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("free_java_memory_");
                    sb22.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb22), Float.valueOf(C19948712ug.LIZJ(c0isc, "free_java_memory", 0.0f)));
                    StringBuilder sb23 = StringBuilderCache.get();
                    sb23.append("java_used_memory_");
                    sb23.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb23), Float.valueOf(C19948712ug.LIZJ(c0isc, "java_used_memory", 0.0f)));
                }
            }
        }
    }
}
