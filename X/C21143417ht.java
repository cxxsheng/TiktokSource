package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21143417ht {
    public boolean LIZJ;
    public final C21075617St LIZ = C21075717Su.LIZIZ();
    public final Map<String, List<C21143517hu>> LIZIZ = new LinkedHashMap();
    public final Map<String, String> LIZLLL = new LinkedHashMap();

    public final void LIZ() {
        this.LIZJ = true;
        C21075617St c21075617StLIZJ = C21075717Su.LIZIZ().LIZJ(this.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("session_duration", String.valueOf(c21075617StLIZJ.a));
        linkedHashMap.putAll(this.LIZLLL);
        for (Object obj : ((LinkedHashMap) this.LIZIZ).keySet()) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.LIZIZ;
            Object arrayList = linkedHashMap2.get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(obj, arrayList);
            }
            List<C21143517hu> list = (List) arrayList;
            for (C21143517hu c21143517hu : list) {
                linkedHashMap.put(c21143517hu.LIZIZ, String.valueOf(c21143517hu.LIZJ.LIZJ(this.LIZ).a));
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            for (C21143517hu c21143517hu2 : list) {
                Pair pair = TuplesKt.to(c21143517hu2.LIZIZ, c21143517hu2);
                linkedHashMap3.put(pair.getFirst(), pair.getSecond());
            }
            C21143617hv c21143617hv = C21143817hx.LIZIZ;
            C21143617hv c21143617hv2 = C21143817hx.LIZJ;
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv, c21143617hv2);
            C21143617hv c21143617hv3 = C21143817hx.LJII;
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv2, c21143617hv3);
            C21143617hv c21143617hv4 = C21143817hx.LJIIIZ;
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv3, c21143617hv4);
            C21143617hv c21143617hv5 = C21143817hx.LJ;
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv, c21143617hv5);
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv3, c21143617hv5);
            LIZLLL(linkedHashMap3, linkedHashMap, c21143617hv4, c21143617hv5);
        }
        C21223317um.LIZ("Recharge/RechargePanelSession", CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "\n", null, null, 0, null, new Function1() { // from class: X.01QR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Map.Entry it = (Map.Entry) obj2;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) it.getKey());
                sb.append(": ");
                sb.append((String) it.getValue());
                return StringBuilderCache.release(sb);
            }
        }, 30, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_recharge_duration_v2", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            ((LinkedHashMap) this.LIZIZ).clear();
            C21223317um.LIZLLL("Recharge/RechargePanelSession", "session closed");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZJ(C21143617hv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        LIZIZ(new C21143517hu(event.LIZ, event.LIZIZ, C21075717Su.LIZIZ()));
    }

    public final void LIZIZ(C21143517hu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEvent: ");
        sb.append(event);
        C21223317um.LIZ("Recharge/RechargePanelSession", StringBuilderCache.release(sb));
        String str = event.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(event);
    }

    public static final void LIZLLL(Map<String, C21143517hu> map, Map<String, String> map2, C21143617hv c21143617hv, C21143617hv c21143617hv2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        C21143517hu c21143517hu = (C21143517hu) linkedHashMap.get(c21143617hv.LIZIZ);
        C21143517hu c21143517hu2 = (C21143517hu) linkedHashMap.get(c21143617hv2.LIZIZ);
        if (c21143517hu != null && c21143517hu2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c21143617hv.LIZIZ);
            sb.append('_');
            sb.append(c21143617hv2.LIZIZ);
            map2.put(StringBuilderCache.release(sb), String.valueOf(c21143517hu2.LIZJ.LIZJ(c21143517hu.LIZJ).a));
        }
    }
}
