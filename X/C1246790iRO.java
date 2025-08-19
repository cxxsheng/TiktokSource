package X;

import com.bytedance.helios.api.config.ApiStatistics;
import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.FrequencyExtra;
import com.bytedance.helios.api.consumer.FrequencyLog;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246790iRO implements EventHandler {
    public static final C1246790iRO LIZIZ = new C1246790iRO();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<Pair<Long, Integer>>> LIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final int stage() {
        return 0;
    }

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final void LIZ(PrivacyEventLegacy privacyEventLegacy) {
        LJI(privacyEventLegacy.U, privacyEventLegacy.K, privacyEventLegacy.b2);
    }

    public static boolean LIZLLL(String str) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        for (Object obj : heliosEnvImpl.LJIIL.LJIIZILJ()) {
            if (Intrinsics.areEqual(((C1246810iRQ) obj).LIZLLL(), str)) {
                if (obj != null) {
                    return LJ(CollectionsKt__CollectionsJVMKt.listOf(obj), null);
                }
                return false;
            }
        }
        return false;
    }

    public static FrequencyLog LIZJ(C1246810iRQ c1246810iRQ) {
        int size;
        CopyOnWriteArrayList<Pair<Long, Integer>> copyOnWriteArrayList = LIZ.get(c1246810iRQ.LIZLLL());
        if (copyOnWriteArrayList != null) {
            size = copyOnWriteArrayList.size();
        } else {
            size = 0;
        }
        FrequencyLog frequencyLog = new FrequencyLog(c1246810iRQ.LIZLLL(), size, c1246810iRQ.LIZIZ(), new LinkedHashMap());
        if (copyOnWriteArrayList != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Pair<Long, Integer>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Pair<Long, Integer> next = it.next();
                Integer numValueOf = Integer.valueOf(next.getSecond().intValue());
                Object arrayList = linkedHashMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList);
                }
                ((List) arrayList).add(next);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                frequencyLog.getApiCallCountMap().put(String.valueOf(((Number) entry.getKey()).intValue()), Integer.valueOf(((List) entry.getValue()).size()));
            }
        }
        return frequencyLog;
    }

    public static List LIZIZ(int i, Set set) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        List<C1246810iRQ> listLJIIZILJ = heliosEnvImpl.LJIIL.LJIIZILJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIZILJ) {
            if (((C1246810iRQ) obj).LIZ().LIZIZ(i, set)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean LJ(List list, PrivacyEventLegacy privacyEventLegacy) {
        int size;
        boolean z;
        Set<FrequencyLog> frequencyLogs;
        Iterator it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            C1246810iRQ c1246810iRQ = (C1246810iRQ) it.next();
            LJFF(c1246810iRQ.LJFF(), c1246810iRQ.LIZLLL());
            CopyOnWriteArrayList<Pair<Long, Integer>> copyOnWriteArrayList = LIZ.get(c1246810iRQ.LIZLLL());
            if (copyOnWriteArrayList != null) {
                size = copyOnWriteArrayList.size();
            } else {
                size = 0;
            }
            if (size > c1246810iRQ.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (!z2 && !z) {
                z2 = false;
            } else {
                z2 = true;
                if (z && privacyEventLegacy != null) {
                    FrequencyLog frequencyLogLIZJ = LIZJ(c1246810iRQ);
                    FrequencyExtra frequencyExtra = privacyEventLegacy.v1;
                    if (frequencyExtra == null) {
                        frequencyExtra = new FrequencyExtra(new LinkedHashSet(), new LinkedHashSet());
                    }
                    privacyEventLegacy.v1 = frequencyExtra;
                    Set<String> frequencyNames = frequencyExtra.getFrequencyNames();
                    if (frequencyNames != null) {
                        frequencyNames.add(frequencyLogLIZJ.getName());
                    }
                    FrequencyExtra frequencyExtra2 = privacyEventLegacy.v1;
                    if (frequencyExtra2 != null && (frequencyLogs = frequencyExtra2.getFrequencyLogs()) != null) {
                        frequencyLogs.add(frequencyLogLIZJ);
                    }
                }
            }
        }
        return z2;
    }

    public static void LJFF(long j, String str) {
        CopyOnWriteArrayList<Pair<Long, Integer>> copyOnWriteArrayList = LIZ.get(str);
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            ArrayList arrayList = new ArrayList();
            Iterator<Pair<Long, Integer>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Pair<Long, Integer> next = it.next();
                if (next.getFirst().longValue() < jCurrentTimeMillis) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                copyOnWriteArrayList.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
                LIZ.put(str, copyOnWriteArrayList);
            }
        }
    }

    public static void LJI(long j, int i, Set set) {
        Iterator it = ((ArrayList) LIZIZ(i, set)).iterator();
        while (it.hasNext()) {
            C1246810iRQ c1246810iRQ = (C1246810iRQ) it.next();
            LJFF(c1246810iRQ.LJFF(), c1246810iRQ.LIZLLL());
            ConcurrentHashMap<String, CopyOnWriteArrayList<Pair<Long, Integer>>> concurrentHashMap = LIZ;
            CopyOnWriteArrayList<Pair<Long, Integer>> copyOnWriteArrayList = concurrentHashMap.get(c1246810iRQ.LIZLLL());
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (copyOnWriteArrayList.size() >= c1246810iRQ.LIZJ()) {
                copyOnWriteArrayList.remove(CollectionsKt___CollectionsKt.last((List) copyOnWriteArrayList));
            }
            copyOnWriteArrayList.add(new Pair<>(Long.valueOf(j), Integer.valueOf(i)));
            concurrentHashMap.put(c1246810iRQ.LIZLLL(), copyOnWriteArrayList);
        }
        ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList = C1247910iTC.LIZ;
        Iterator<ApiStatistics> it2 = C1247910iTC.LIZJ.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                ApiStatistics next = it2.next();
                if (!(!Intrinsics.areEqual(next.LJFF(), "api"))) {
                    if (!next.LJI()) {
                        if (next.LIZ().isEmpty() || next.LIZ().contains(Integer.valueOf(i))) {
                            break;
                        }
                    } else if (!next.LIZ().contains(Integer.valueOf(i))) {
                        break;
                    }
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('_');
        sb.append(i);
        C1247910iTC.LIZJ(i2, StringBuilderCache.release(sb));
    }
}
