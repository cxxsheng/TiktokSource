package com.bytedance.android.ad.bridges.event;

import X.InterfaceC1513170pN2;
import X.InterfaceC1541580q6r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BridgeEventCenter {
    public static final Lazy<BridgeEventCenter> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(2));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(3));

    public final synchronized void LIZJ(EventType eventType, InterfaceC1541580q6r<InterfaceC1513170pN2> eventCallback) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        ArrayList arrayList = (ArrayList) ((Map) this.LIZ.getValue()).get(eventType);
        if (arrayList == null) {
            return;
        }
        if (arrayList.contains(eventCallback)) {
            arrayList.remove(eventCallback);
        }
    }

    public final synchronized boolean LIZ(EventType eventType, InterfaceC1513170pN2 eventMsg) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
        ArrayList arrayList = (ArrayList) ((Map) this.LIZ.getValue()).get(eventType);
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        ArrayList arrayList2 = (ArrayList) ((Map) this.LIZ.getValue()).get(eventType);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((InterfaceC1541580q6r) it.next()).LIZ(eventMsg);
            }
        }
        return true;
    }

    public final synchronized void LIZIZ(EventType eventType, InterfaceC1541580q6r<InterfaceC1513170pN2> interfaceC1541580q6r, Map<EventType, ArrayList<InterfaceC1541580q6r<InterfaceC1513170pN2>>> map) {
        ArrayList<InterfaceC1541580q6r<InterfaceC1513170pN2>> arrayList = map.get(eventType);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(eventType, arrayList);
        }
        if (!arrayList.contains(interfaceC1541580q6r)) {
            arrayList.add(interfaceC1541580q6r);
        }
    }
}
