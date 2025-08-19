package com.bytedance.android.ec.hybrid.card.event;

import X.C0JY7;
import X.C0N0V;
import X.C587420Mu9;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEventCenterImpl {
    public static boolean LIZ;
    public static List<String> LIZJ;
    public static long LIZLLL;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(43));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(40));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(41));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(42));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(44));

    public static CopyOnWriteArrayList LIZIZ() {
        return (CopyOnWriteArrayList) LJFF.getValue();
    }

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LJI.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.android.ec.hybrid.card.event.ECEvent r9, java.lang.Long r10) {
        /*
            boolean r0 = r9.f
            r8 = 1
            if (r0 == 0) goto L6
            return r8
        L6:
            if (r10 == 0) goto L44
            long r6 = r10.longValue()
        Lc:
            kotlin.Lazy r5 = com.bytedance.android.ec.hybrid.card.event.ECEventCenterImpl.LIZIZ
            java.lang.Object r0 = r5.getValue()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r5.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L41
            java.lang.Object r0 = r5.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r3 = r0.longValue()
        L34:
            long r0 = r9.b
            long r6 = r6 - r0
            long r1 = java.lang.Math.abs(r6)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L40
            r8 = 0
        L40:
            return r8
        L41:
            r3 = 30000(0x7530, double:1.4822E-319)
            goto L34
        L44:
            long r6 = java.lang.System.currentTimeMillis()
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.event.ECEventCenterImpl.LIZLLL(com.bytedance.android.ec.hybrid.card.event.ECEvent, java.lang.Long):boolean");
    }

    public static void LIZ(ECEvent eCEvent, C0N0V c0n0v) {
        IHybridHostABService hostAB;
        Map<String, List<String>> mapLJFF;
        List<String> list;
        if (!eCEvent.d && !Intrinsics.areEqual(eCEvent.c, c0n0v.LIZ)) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C587420Mu9 c587420Mu9 = C587420Mu9.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECEventCenter#compatSendEvent(), sceneID is not matched, event#sceneID = ");
            sb.append(eCEvent.c);
            sb.append(", subscriber#sceneID = ");
            sb.append(c0n0v.LIZ);
            ECMallLogUtil.LIZLLL(c587420Mu9, StringBuilderCache.release(sb));
            return;
        }
        C0JY7 c0jy7 = c0n0v.LIZLLL;
        if (c0jy7 != null) {
            c0jy7.LIZ(eCEvent.a, eCEvent.e);
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C587420Mu9 c587420Mu92 = C587420Mu9.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECEventCenter#compatSendEvent(), event = ");
        sb2.append(eCEvent);
        sb2.append(", subscriber = ");
        sb2.append(c0n0v);
        ECMallLogUtil.LIZLLL(c587420Mu92, StringBuilderCache.release(sb2));
        Map<String, Object> map = eCEvent.e;
        String eventName = eCEvent.a;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (mapLJFF = hostAB.LJFF()) != null && (list = mapLJFF.get("event")) != null && list.contains(eventName)) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("eventName: ");
        sb3.append(eventName);
        sb3.append(",  ");
        ECMallLogUtil.LJII(c587420Mu92, map, StringBuilderCache.release(sb3));
    }

    @JvmStatic
    public static final void LJ(C0N0V c0n0v, String str, boolean z) {
        if (str == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZJ().get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            LIZJ().put(str, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c0n0v)) {
            return;
        }
        copyOnWriteArrayList.add(c0n0v);
        LIZJ().put(str, copyOnWriteArrayList);
        Lazy lazy = ECMallLogUtil.LIZ;
        C587420Mu9 c587420Mu9 = C587420Mu9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECEventCenter#registerSubscriber(), eventName = ");
        sb.append(str);
        sb.append(", subscriber = ");
        sb.append(c0n0v);
        ECMallLogUtil.LIZLLL(c587420Mu9, StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet();
        Iterator it = LIZIZ().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ECEvent eCEvent = (ECEvent) it.next();
            if (Intrinsics.areEqual(eCEvent.a, str) && (c0n0v.LIZJ <= eCEvent.b || eCEvent.f)) {
                Intrinsics.checkNotNull(eCEvent);
                LIZ(eCEvent, c0n0v);
                if (z) {
                    hashSet.add(eCEvent);
                }
            }
        }
        LIZIZ().removeAll(hashSet);
    }
}
