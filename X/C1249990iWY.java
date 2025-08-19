package X;

import com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249990iWY extends AbstractC1249970iWW<URLConnectionRequestHookImpl, C1250030iWc> {
    public final void LJII(URLConnectionRequestHookImpl uRLConnectionRequestHookImpl) {
        Map<String, List<String>> requestHeaders;
        List<String> list;
        Object objFirstOrNull;
        Map<String, List<String>> requestHeaders2;
        List<String> list2;
        Object objFirstOrNull2;
        Map<String, List<String>> mapLJII;
        List<String> list3;
        Object objFirstOrNull3;
        Set<String> set;
        Map<String, List<String>> mapLJII2;
        List<String> list4;
        Object objLastOrNull;
        uRLConnectionRequestHookImpl.LJIIL = Intrinsics.areEqual(this.LIZIZ.LIZ, Boolean.TRUE);
        if (this.LIZIZ.LIZIZ != null && (!r0.isEmpty())) {
            HashMap map = new HashMap();
            Set<String> set2 = this.LIZIZ.LIZIZ;
            if (set2 != null) {
                for (Object obj : set2) {
                    AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
                    if (abstractC1249960iWV != null && (mapLJII2 = abstractC1249960iWV.LJII()) != null && (list4 = mapLJII2.get(obj)) != null && (objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) list4)) != null) {
                        map.put(obj, objLastOrNull);
                    }
                    uRLConnectionRequestHookImpl.LIZJ(map);
                }
            }
        }
        Set<String> set3 = this.LIZIZ.LIZLLL;
        if (set3 != null && (set = CollectionsKt___CollectionsKt.toSet(set3)) != null) {
            uRLConnectionRequestHookImpl.LJFF(set);
        }
        if (this.LIZIZ.LIZJ != null && (!r0.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> set4 = this.LIZIZ.LIZJ;
            if (set4 != null) {
                for (Object obj2 : set4) {
                    AbstractC1249960iWV<?> abstractC1249960iWV2 = this.LIZ;
                    if (abstractC1249960iWV2 != null && (mapLJII = abstractC1249960iWV2.LJII()) != null && (list3 = mapLJII.get(obj2)) != null && (objFirstOrNull3 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list3)) != null) {
                        linkedHashMap.put(obj2, objFirstOrNull3);
                    }
                }
            }
            ((HashMap) uRLConnectionRequestHookImpl.LJIIIZ.getValue()).putAll(linkedHashMap);
        }
        if (Intrinsics.areEqual(this.LIZIZ.LJIIJ, Boolean.TRUE)) {
            uRLConnectionRequestHookImpl.LJIIJJI = true;
        }
        if (this.LIZIZ.LJ != null && (!r0.isEmpty())) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Set<String> set5 = this.LIZIZ.LJ;
            if (set5 != null) {
                for (Object obj3 : set5) {
                    AbstractC1249960iWV<?> abstractC1249960iWV3 = this.LIZ;
                    if (abstractC1249960iWV3 != null && (requestHeaders2 = abstractC1249960iWV3.getRequestHeaders()) != null && (list2 = requestHeaders2.get(obj3)) != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                        linkedHashMap2.put(obj3, objFirstOrNull2);
                    }
                    uRLConnectionRequestHookImpl.LJ(linkedHashMap2);
                }
            }
        }
        if (this.LIZIZ.LJFF != null && (!r0.isEmpty())) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Set<String> set6 = this.LIZIZ.LJFF;
            if (set6 != null) {
                Iterator<T> it = set6.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next());
                }
            }
            ((AbstractCollection) uRLConnectionRequestHookImpl.LJI.getValue()).addAll(linkedHashSet);
        }
        if (this.LIZIZ.LJI != null && (!r0.isEmpty())) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Set<String> set7 = this.LIZIZ.LJI;
            if (set7 != null) {
                for (Object obj4 : set7) {
                    AbstractC1249960iWV<?> abstractC1249960iWV4 = this.LIZ;
                    if (abstractC1249960iWV4 != null && (requestHeaders = abstractC1249960iWV4.getRequestHeaders()) != null && (list = requestHeaders.get(obj4)) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                        linkedHashMap3.put(obj4, objFirstOrNull);
                    }
                    ((HashMap) uRLConnectionRequestHookImpl.LJFF.getValue()).putAll(linkedHashMap3);
                }
            }
        }
    }
}
