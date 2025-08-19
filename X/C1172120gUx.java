package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0gUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172120gUx<ENV> {
    public boolean LIZIZ;
    public final Thread LIZ = ThreadMethodProxy.currentThread();
    public final ArrayList<InterfaceC1172110gUw<ENV>> LIZJ = new ArrayList<>();
    public final HashMap<String, InterfaceC1172110gUw<ENV>> LIZLLL = new HashMap<>();

    public final void LIZIZ() {
        Lazy lazy = CachalotALog.LIZ;
        HashMap map = new HashMap(this.LIZLLL.size());
        Iterator<InterfaceC1172110gUw<ENV>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            map.put(it.next(), 0);
        }
        Iterator<InterfaceC1172110gUw<ENV>> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            for (String str : it2.next().LIZ()) {
                InterfaceC1172110gUw<ENV> interfaceC1172110gUw = this.LIZLLL.get(str);
                if (interfaceC1172110gUw != null) {
                    Object obj = map.get(interfaceC1172110gUw);
                    Intrinsics.checkNotNull(obj);
                    map.put(interfaceC1172110gUw, Integer.valueOf(((Number) obj).intValue() + 1));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("No provider is registered for key: ");
                    sb.append(str);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            Integer num = (Integer) entry.getValue();
            if (num != null && num.intValue() == 0) {
                arrayList.add(entry.getKey());
            }
        }
        LinkedList linkedList = new LinkedList();
        while (!arrayList.isEmpty()) {
            InterfaceC1172110gUw interfaceC1172110gUw2 = (InterfaceC1172110gUw) CollectionsKt__MutableCollectionsKt.removeLast(arrayList);
            linkedList.addFirst(interfaceC1172110gUw2);
            for (String str2 : interfaceC1172110gUw2.LIZ()) {
                InterfaceC1172110gUw<ENV> interfaceC1172110gUw3 = this.LIZLLL.get(str2);
                Intrinsics.checkNotNull(interfaceC1172110gUw3);
                Object obj2 = map.get(interfaceC1172110gUw3);
                Intrinsics.checkNotNull(obj2);
                map.put(interfaceC1172110gUw3, Integer.valueOf(((Number) obj2).intValue() - 1));
                Integer num2 = (Integer) map.get(interfaceC1172110gUw3);
                if (num2 != null && num2.intValue() == 0) {
                    arrayList.add(interfaceC1172110gUw3);
                }
            }
        }
        if (linkedList.size() != map.size()) {
            Set setEntrySet2 = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : setEntrySet2) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() > 0) {
                    arrayList2.add(obj3);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS358S0000000_6.get$arr$(273), 30, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Circular dependency found! Keys: ");
            sb2.append(strJoinToString$default);
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
        this.LIZJ.clear();
        this.LIZJ.addAll(linkedList);
        this.LIZIZ = true;
    }

    public final void LIZJ(AbstractC1172060gUr provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Lazy lazy = CachalotALog.LIZ;
        if (this.LIZIZ) {
            CachalotALog.LJI(new RuntimeException("Cannot register paramsProvider after lockDown"));
        }
        for (String str : provider.LIZJ()) {
            if (this.LIZLLL.put(str, provider) != null) {
                Lazy lazy2 = CachalotALog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Multiple providers for the same key: ");
                sb.append(str);
                CachalotALog.LJI(new RuntimeException(StringBuilderCache.release(sb)));
            }
        }
        this.LIZJ.add(provider);
    }

    public final Map LIZ(C1172020gUn env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (!env.LIZJ()) {
            Lazy lazy = CachalotALog.LIZ;
            CachalotALog.LJI(new RuntimeException("Env is not valid"));
        }
        if (!this.LIZIZ) {
            Lazy lazy2 = CachalotALog.LIZ;
            CachalotALog.LJI(new RuntimeException("LockDownRegister() is not called before collectParams()."));
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String strLIZLLL = env.LIZLLL();
        Iterator<InterfaceC1172110gUw<ENV>> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1172110gUw<ENV> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC1172110gUw<ENV> interfaceC1172110gUw = next;
            String[] strArrLIZLLL = interfaceC1172110gUw.LIZLLL();
            InterfaceC1172110gUw.LIZ.getClass();
            if (strArrLIZLLL == C1171770gUO.LIZJ || ArraysKt___ArraysKt.contains(interfaceC1172110gUw.LIZLLL(), strLIZLLL)) {
                String[] strArrLIZ = interfaceC1172110gUw.LIZ();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(strArrLIZ.length), 16));
                for (String str : strArrLIZ) {
                    linkedHashMap.put(str, map2.get(str));
                }
                Map mapLIZIZ = interfaceC1172110gUw.LIZIZ(env, linkedHashMap);
                if (mapLIZIZ != null) {
                    String[] strArrLIZJ = interfaceC1172110gUw.LIZJ();
                    InterfaceC1172110gUw.LIZ.getClass();
                    if (strArrLIZJ == C1171770gUO.LIZIZ) {
                        for (Map.Entry entry : mapLIZIZ.entrySet()) {
                            if (map.get(entry.getKey()) != null) {
                                Lazy lazy3 = CachalotALog.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Duplicate values from different passthrough providers for the same key: ");
                                sb.append((String) entry.getKey());
                                CachalotALog.LJI(new RuntimeException(StringBuilderCache.release(sb)));
                            }
                            map.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        for (String str2 : interfaceC1172110gUw.LIZJ()) {
                            Object obj = mapLIZIZ.get(str2);
                            if (obj != null) {
                                map2.put(str2, obj);
                            }
                        }
                    }
                }
            }
        }
        map2.putAll(map);
        return map2;
    }
}
