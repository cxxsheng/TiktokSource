package com.bytedance.android.livesdk.interactivity.service.monitor;

import X.AbstractC1591800rPr;
import X.C1591840rPv;
import X.C1591880rPz;
import X.C1591890rQ0;
import X.C1591900rQ1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MonitorEvent {
    public final EventName LIZ;
    public final UploadMode LIZIZ;
    public final long LIZJ;
    public final List<String> LIZLLL;
    public final Map<String, C1591890rQ0> LJ;
    public final Map<String, C1591840rPv> LJFF;
    public final Map<String, C1591880rPz> LJI;
    public final Lazy LJII;
    public final List<AbstractC1591800rPr> LJIIIIZZ;

    public final Map<String, C1591900rQ1> LIZIZ() {
        return (Map) this.LJII.getValue();
    }

    public final void LIZLLL() {
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJFF).clear();
        ((LinkedHashMap) this.LJI).clear();
        LIZIZ().clear();
    }

    public final Long LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1591890rQ0 c1591890rQ0 = (C1591890rQ0) ((LinkedHashMap) this.LJ).get(key);
        if (c1591890rQ0 != null) {
            return Long.valueOf(c1591890rQ0.LIZIZ);
        }
        return null;
    }

    public final Map<String, String> LIZ(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
            if (((ArrayList) this.LIZLLL).contains(entry.getKey())) {
                linkedHashMap.put(((C1591890rQ0) entry.getValue()).LIZ, String.valueOf(((C1591890rQ0) entry.getValue()).LIZIZ));
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LJFF).entrySet()) {
            if (((ArrayList) this.LIZLLL).contains(entry2.getKey())) {
                linkedHashMap.put(((C1591840rPv) entry2.getValue()).LIZ, ((C1591840rPv) entry2.getValue()).LIZIZ);
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.LJI).entrySet()) {
            if (((ArrayList) this.LIZLLL).contains(entry3.getKey())) {
                Object value = entry3.getValue();
                if (((C1591880rPz) value).LIZJ <= 0) {
                    value = null;
                }
                if (((C1591880rPz) value) != null) {
                    linkedHashMap.put(((C1591880rPz) entry3.getValue()).LIZ, String.valueOf(r6.LIZIZ / r6.LIZJ));
                }
            }
        }
        for (Map.Entry<String, C1591900rQ1> entry4 : LIZIZ().entrySet()) {
            if (((ArrayList) this.LIZLLL).contains(entry4.getKey())) {
                linkedHashMap.put(entry4.getValue().LIZ, entry4.getValue().LIZIZ);
            }
        }
        if (z) {
            Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                ((AbstractC1591800rPr) it.next()).LIZ(this);
            }
        }
        return linkedHashMap;
    }

    public MonitorEvent(EventName eventName, UploadMode uploadMode, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(uploadMode, "uploadMode");
        this.LIZ = eventName;
        this.LIZIZ = uploadMode;
        this.LIZJ = j;
        this.LIZLLL = new ArrayList();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(18));
        this.LJIIIIZZ = new ArrayList();
    }
}
