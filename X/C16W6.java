package X;

import Y.AComparatorS92S0000000_42;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.common.reporter.DitoCommonReporter;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16W6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16W6 {
    public static Future<?> LIZIZ;
    public static Future<?> LIZJ;
    public static final ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> LIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C16WC> LIZLLL = new CopyOnWriteArrayList<>();

    public static void LIZLLL() {
        if (LIZIZ == null && LIZ.size() != 0) {
            LIZIZ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.16WA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1916390zrO.LIZ.i("DitoPageCacheCenter", "triggerCleanExpiredCacheTask");
                        C16W6.LIZIZ();
                        C16W6.LIZIZ = null;
                        C16W6.LIZLLL();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.co.DitoPageCacheCenter$triggerCleanExpiredCacheTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1916390zrO.LIZ.e("DitoPageCacheCenter", e);
                    }
                }
            }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, TimeUnit.MILLISECONDS);
        }
    }

    public static void LIZIZ() {
        C16O2 c16o2;
        ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = LIZ;
        if (concurrentHashMap.size() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "cacheDitoPageMapEntriesIterator.next()");
            Map.Entry<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> entry = next;
            InterfaceC1913620zmv key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "next.key");
            ConcurrentLinkedQueue<C16O2> value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "next.value");
            ConcurrentLinkedQueue<C16O2> concurrentLinkedQueue = value;
            if (concurrentLinkedQueue.size() > 0) {
                c16o2 = (C16O2) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue);
            } else {
                c16o2 = null;
            }
            if (c16o2 != null && jCurrentTimeMillis - c16o2.LIZJ > c16o2.LIZIZ.LIZJ) {
                Iterator<C16WC> it2 = LIZLLL.iterator();
                while (it2.hasNext()) {
                    if (it2.next().LIZ()) {
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cleanExpiredCache interceptClean page");
                        sb.append(key);
                        c1916390zrO.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
                        break;
                    }
                }
            }
            it.remove();
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cleanExpiredCache page");
            sb2.append(key);
            c1916390zrO2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(InterfaceC1913620zmv pageKey, DitoPage ditoPage, C20808016Nv pageManageInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(pageManageInfo, "pageManageInfo");
        C16O2 c16o2 = new C16O2(ditoPage, pageManageInfo, System.currentTimeMillis());
        ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap = LIZ;
        ConcurrentLinkedQueue<C16O2> concurrentLinkedQueue = concurrentHashMap.get(pageKey);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            concurrentHashMap.put(pageKey, concurrentLinkedQueue);
            z = true;
        } else {
            z = false;
        }
        C20808016Nv c20808016Nv = c16o2.LIZIZ;
        Iterator<C16O2> it = concurrentLinkedQueue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "cacheDitoPageQueue.iterator()");
        while (it.hasNext()) {
            if (it.next().LIZIZ.equals(c20808016Nv)) {
                it.remove();
            }
        }
        concurrentLinkedQueue.add(c16o2);
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheDitoPage page:");
        sb.append(pageKey);
        sb.append(" newPage:");
        sb.append(z);
        c1916390zrO.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
        if (z && LIZJ == null && LIZ.size() > 50) {
            LIZJ = ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.16W8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentHashMap<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>> concurrentHashMap2 = C16W6.LIZ;
                    if (concurrentHashMap2.size() > 50) {
                        C1916390zrO.LIZ.i("DitoPageCacheCenter", "cleanLRUCache");
                        Set<Map.Entry<InterfaceC1913620zmv, ConcurrentLinkedQueue<C16O2>>> setEntrySet = concurrentHashMap2.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "mCacheDitoPageMap.entries");
                        for (Map.Entry entry : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(setEntrySet), new AComparatorS92S0000000_42(0))) {
                            if (C16W6.LIZ.size() <= 50) {
                                break;
                            }
                            Iterator<C16WC> it2 = C16W6.LIZLLL.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    C16WC next = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(entry.getKey(), "entry.key");
                                    Intrinsics.checkNotNullExpressionValue(entry.getValue(), "entry.value");
                                    if (next.LIZ()) {
                                        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("cleanLRUCache interceptClean page");
                                        sb2.append(entry.getKey());
                                        c1916390zrO2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
                                        break;
                                    }
                                } else {
                                    C16W6.LIZ.remove(entry.getKey());
                                    C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("cleanLRUCache page");
                                    sb3.append(entry.getKey());
                                    c1916390zrO3.i("DitoPageCacheCenter", StringBuilderCache.release(sb3));
                                    break;
                                }
                            }
                        }
                    }
                    C16W6.LIZJ = null;
                }
            });
        }
        LIZLLL();
    }

    public static C16O2 LIZJ(InterfaceC1913620zmv pageKey, C20808016Nv targetPageManageInfo, DitoCommonReporter ditoReporter) {
        boolean z;
        int iIntValue;
        C20808016Nv c20808016Nv;
        Integer num;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(targetPageManageInfo, "targetPageManageInfo");
        Intrinsics.checkNotNullParameter(ditoReporter, "ditoReporter");
        ConcurrentLinkedQueue<C16O2> concurrentLinkedQueue = LIZ.get(pageKey);
        if (concurrentLinkedQueue == null) {
            ditoReporter.LJIILIIL(pageKey, null);
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDitoPage page:");
            sb.append(pageKey);
            sb.append(" page cache is null");
            c1916390zrO.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer num2 = targetPageManageInfo.LIZ;
        String str = targetPageManageInfo.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<C16O2> it = concurrentLinkedQueue.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            C16O2 next = it.next();
            C16O2 c16o2 = next;
            if (Intrinsics.areEqual(str, "any") || Intrinsics.areEqual(str, c16o2.LIZIZ.LIZIZ)) {
                if (jCurrentTimeMillis - c16o2.LIZJ <= c16o2.LIZIZ.LIZJ) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        C16O2 c16o22 = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C16O2 c16o23 = (C16O2) it2.next();
            if (num2 == null) {
                Integer num3 = c16o23.LIZIZ.LIZ;
                int iIntValue2 = Integer.MIN_VALUE;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = Integer.MIN_VALUE;
                }
                if (c16o22 != null && (c20808016Nv = c16o22.LIZIZ) != null && (num = c20808016Nv.LIZ) != null) {
                    iIntValue2 = num.intValue();
                }
                if (iIntValue >= iIntValue2) {
                    c16o22 = c16o23;
                }
            } else if (Intrinsics.areEqual(num2, c16o23.LIZIZ.LIZ)) {
                if (!Intrinsics.areEqual(str, "any")) {
                    c16o22 = c16o23;
                    break;
                }
                c16o22 = c16o23;
            } else {
                continue;
            }
            arrayList2.add(Unit.INSTANCE);
        }
        ditoReporter.LJIILIIL(pageKey, c16o22);
        if (c16o22 != null && concurrentLinkedQueue.size() > 1) {
            concurrentLinkedQueue.remove(c16o22);
            concurrentLinkedQueue.add(c16o22);
        }
        C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDitoPage page:");
        sb2.append(pageKey);
        sb2.append(" hasCache:");
        if (c16o22 == null || c16o22.LIZ == null) {
            z = false;
        }
        sb2.append(z);
        c1916390zrO2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
        return c16o22;
    }
}
