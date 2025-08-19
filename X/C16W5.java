package X;

import Y.AComparatorS75S0000000_22;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.AwemeDitoReporter;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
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

/* renamed from: X.16W5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16W5 {
    public static Future<?> LIZIZ;
    public static Future<?> LIZJ;
    public static final ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> LIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C16WB> LIZLLL = new CopyOnWriteArrayList<>();

    public static void LIZLLL() {
        if (LIZIZ == null && LIZ.size() != 0) {
            LIZIZ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.16W9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1916670zrq.LIZ.i("DitoPageCacheCenter", "triggerCleanExpiredCacheTask");
                        C16W5.LIZIZ();
                        C16W5.LIZIZ = null;
                        C16W5.LIZLLL();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.DitoPageCacheCenter$triggerCleanExpiredCacheTask$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1916670zrq.LIZ.e("DitoPageCacheCenter", e);
                    }
                }
            }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, TimeUnit.MILLISECONDS);
        }
    }

    public static void LIZIZ() {
        C16O1 c16o1;
        ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = LIZ;
        if (concurrentHashMap.size() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> entry = next;
            InterfaceC1913610zmu key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            ConcurrentLinkedQueue<C16O1> value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            ConcurrentLinkedQueue<C16O1> concurrentLinkedQueue = value;
            if (concurrentLinkedQueue.size() > 0) {
                c16o1 = (C16O1) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue);
            } else {
                c16o1 = null;
            }
            if (c16o1 != null && jCurrentTimeMillis - c16o1.LIZJ > c16o1.LIZIZ.LIZJ) {
                Iterator<C16WB> it2 = LIZLLL.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    if (it2.next().LIZ()) {
                        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cleanExpiredCache interceptClean page");
                        sb.append(key);
                        c1916670zrq.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
                        break;
                    }
                }
            }
            it.remove();
            C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cleanExpiredCache page");
            sb2.append(key);
            c1916670zrq2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(InterfaceC1913610zmu pageKey, DitoPage ditoPage, C20808416Nz pageManageInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(pageManageInfo, "pageManageInfo");
        C16O1 c16o1 = new C16O1(ditoPage, pageManageInfo, System.currentTimeMillis());
        ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap = LIZ;
        ConcurrentLinkedQueue<C16O1> concurrentLinkedQueue = concurrentHashMap.get(pageKey);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            concurrentHashMap.put(pageKey, concurrentLinkedQueue);
            z = true;
        } else {
            z = false;
        }
        C20808416Nz c20808416Nz = c16o1.LIZIZ;
        Iterator<C16O1> it = concurrentLinkedQueue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (it.next().LIZIZ.equals(c20808416Nz)) {
                it.remove();
            }
        }
        concurrentLinkedQueue.add(c16o1);
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheDitoPage page:");
        sb.append(pageKey);
        sb.append(" newPage:");
        sb.append(z);
        c1916670zrq.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
        if (z && LIZJ == null && LIZ.size() > 50) {
            LIZJ = ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.16W7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ConcurrentHashMap<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>> concurrentHashMap2 = C16W5.LIZ;
                    if (concurrentHashMap2.size() > 50) {
                        C1916670zrq.LIZ.i("DitoPageCacheCenter", "cleanLRUCache");
                        Set<Map.Entry<InterfaceC1913610zmu, ConcurrentLinkedQueue<C16O1>>> setEntrySet = concurrentHashMap2.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        for (Map.Entry entry : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(setEntrySet), new AComparatorS75S0000000_22(1))) {
                            if (C16W5.LIZ.size() <= 50) {
                                break;
                            }
                            Iterator<C16WB> it2 = C16W5.LIZLLL.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (true) {
                                if (it2.hasNext()) {
                                    C16WB next = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(entry.getKey(), "<get-key>(...)");
                                    Intrinsics.checkNotNullExpressionValue(entry.getValue(), "<get-value>(...)");
                                    if (next.LIZ()) {
                                        C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("cleanLRUCache interceptClean page");
                                        sb2.append(entry.getKey());
                                        c1916670zrq2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
                                        break;
                                    }
                                } else {
                                    C16W5.LIZ.remove(entry.getKey());
                                    C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("cleanLRUCache page");
                                    sb3.append(entry.getKey());
                                    c1916670zrq3.i("DitoPageCacheCenter", StringBuilderCache.release(sb3));
                                    break;
                                }
                            }
                        }
                    }
                    C16W5.LIZJ = null;
                }
            });
        }
        LIZLLL();
    }

    public static C16O1 LIZJ(InterfaceC1913610zmu pageKey, C20808416Nz targetPageManageInfo, AwemeDitoReporter ditoReporter) {
        boolean z;
        int iIntValue;
        C20808416Nz c20808416Nz;
        Integer num;
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(targetPageManageInfo, "targetPageManageInfo");
        Intrinsics.checkNotNullParameter(ditoReporter, "ditoReporter");
        ConcurrentLinkedQueue<C16O1> concurrentLinkedQueue = LIZ.get(pageKey);
        if (concurrentLinkedQueue == null) {
            ditoReporter.LJIIL(pageKey, null);
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDitoPage page:");
            sb.append(pageKey);
            sb.append(" page cache is null");
            c1916670zrq.i("DitoPageCacheCenter", StringBuilderCache.release(sb));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer num2 = targetPageManageInfo.LIZ;
        String str = targetPageManageInfo.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<C16O1> it = concurrentLinkedQueue.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            C16O1 next = it.next();
            C16O1 c16o1 = next;
            if (Intrinsics.areEqual(str, "any") || Intrinsics.areEqual(str, c16o1.LIZIZ.LIZIZ)) {
                if (jCurrentTimeMillis - c16o1.LIZJ <= c16o1.LIZIZ.LIZJ) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        C16O1 c16o12 = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C16O1 c16o13 = (C16O1) it2.next();
            if (num2 == null) {
                Integer num3 = c16o13.LIZIZ.LIZ;
                int iIntValue2 = Integer.MIN_VALUE;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = Integer.MIN_VALUE;
                }
                if (c16o12 != null && (c20808416Nz = c16o12.LIZIZ) != null && (num = c20808416Nz.LIZ) != null) {
                    iIntValue2 = num.intValue();
                }
                if (iIntValue >= iIntValue2) {
                    c16o12 = c16o13;
                }
            } else if (Intrinsics.areEqual(num2, c16o13.LIZIZ.LIZ)) {
                if (!Intrinsics.areEqual(str, "any")) {
                    c16o12 = c16o13;
                    break;
                }
                c16o12 = c16o13;
            } else {
                continue;
            }
            arrayList2.add(Unit.INSTANCE);
        }
        ditoReporter.LJIIL(pageKey, c16o12);
        if (c16o12 != null && concurrentLinkedQueue.size() > 1) {
            concurrentLinkedQueue.remove(c16o12);
            concurrentLinkedQueue.add(c16o12);
        }
        C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDitoPage page:");
        sb2.append(pageKey);
        sb2.append(" hasCache:");
        if (c16o12 == null || c16o12.LIZ == null) {
            z = false;
        }
        sb2.append(z);
        c1916670zrq2.i("DitoPageCacheCenter", StringBuilderCache.release(sb2));
        return c16o12;
    }
}
