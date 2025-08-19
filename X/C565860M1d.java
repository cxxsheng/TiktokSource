package X;

import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565860M1d {
    public final HashMap<String, String> LIZ;
    public final HashMap<String, String> LIZIZ;
    public final HashMap<String, String> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final HashMap<String, String> LJ;
    public final HashMap<String, String> LJFF;
    public final HashMap<String, String> LJI;
    public final HashMap<String, String> LJII;
    public final HashMap<String, String> LJIIIIZZ;
    public final HashMap<String, HashMap<?, ?>> LJIIIZ;

    public C565860M1d() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C565860M1d) {
            return CheckNpe.checkEqual(((C565860M1d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2MonitorData:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ(HashMap<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        synchronized (this.LIZLLL) {
            if (!this.LIZLLL.isEmpty()) {
                return false;
            }
            this.LIZLLL.putAll(eventMap);
            return true;
        }
    }

    public final boolean LIZLLL(Map<String, String> reportMap) {
        Intrinsics.checkNotNullParameter(reportMap, "reportMap");
        synchronized (this.LJI) {
            if (!this.LJI.isEmpty()) {
                return false;
            }
            this.LJI.putAll(reportMap);
            return true;
        }
    }

    public C565860M1d(Object obj) {
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = new HashMap<>();
        HashMap<String, String> map3 = new HashMap<>();
        HashMap<String, String> map4 = new HashMap<>();
        HashMap<String, String> map5 = new HashMap<>();
        HashMap<String, String> map6 = new HashMap<>();
        HashMap<String, String> map7 = new HashMap<>();
        HashMap<String, String> map8 = new HashMap<>();
        HashMap<String, String> map9 = new HashMap<>();
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
        this.LIZLLL = map4;
        this.LJ = map5;
        this.LJFF = map6;
        this.LJI = map7;
        this.LJII = map8;
        this.LJIIIIZZ = map9;
        this.LJIIIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("fmp_monitor_event", map), TuplesKt.to("framework_monitor_event", map2), TuplesKt.to("cache_monitor_event", map3), TuplesKt.to("api_monitor_event", map4), TuplesKt.to("card_monitor_event", map5), TuplesKt.to("preload_monitor_event", map6), TuplesKt.to("tidy_monitor_event", map7), TuplesKt.to("c2_interaction_to_transition", map8), TuplesKt.to("idle_task_monitor_event", map9));
    }

    public final Map<String, String> LJ(Function1<? super String, Boolean> function1) {
        boolean z;
        Object objClone;
        HashMap<String, HashMap<?, ?>> map = this.LJIIIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            HashMap map2 = (HashMap) entry.getValue();
            synchronized (map2) {
                if (!map2.isEmpty()) {
                    objClone = map2.clone();
                    map2.clear();
                } else {
                    objClone = null;
                }
            }
            linkedHashMap.put(key, objClone);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            boolean z2 = false;
            if (entry2.getValue() != null) {
                if (function1 != null && !function1.invoke(entry2.getKey()).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = true;
                }
            }
            if (z2) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), FormatExtensionKtKt.toJSONString(entry3.getValue()));
        }
        return linkedHashMap3;
    }

    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.LIZIZ) {
            this.LIZIZ.put(key, value);
        }
    }
}
