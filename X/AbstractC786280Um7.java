package X;

import Y.AComparatorS72S0000000_19;
import com.ss.android.ugc.aweme.search.dynamic.tools.checker.DynamicCardSnapshot;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Um7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC786280Um7<CardInfo> {
    public final ConcurrentHashMap<String, InterfaceC893970YvQ<CardInfo>> LIZ = new ConcurrentHashMap<>();

    public final InterfaceC893970YvQ<CardInfo> LIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ConcurrentHashMap<String, InterfaceC893970YvQ<CardInfo>> concurrentHashMap = this.LIZ;
        InterfaceC893970YvQ<CardInfo> interfaceC893970YvQ = concurrentHashMap.get(token);
        if (interfaceC893970YvQ == null) {
            C786290Um8 c786290Um8 = (C786290Um8) this;
            ConcurrentHashMap<String, InterfaceC893970YvQ<CardInfo>> concurrentHashMap2 = c786290Um8.LIZ;
            InterfaceC893970YvQ<CardInfo> dynamicCardSnapshot = concurrentHashMap2.get(token);
            if (dynamicCardSnapshot == null) {
                if (c786290Um8.LIZ.size() > 5) {
                    Set<Map.Entry<String, InterfaceC893970YvQ<CardInfo>>> setEntrySet = c786290Um8.LIZ.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Iterator it = CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new AComparatorS72S0000000_19(61)).iterator();
                    while (c786290Um8.LIZ.size() > 5 && it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Map.Entry entry = (Map.Entry) next;
                        if (!((InterfaceC893970YvQ) entry.getValue()).LJII()) {
                            c786290Um8.LIZ.remove(entry.getKey());
                        }
                    }
                }
                dynamicCardSnapshot = new DynamicCardSnapshot(c786290Um8.LIZ, c786290Um8.LIZIZ.getAndIncrement());
                InterfaceC893970YvQ<CardInfo> interfaceC893970YvQPutIfAbsent = concurrentHashMap2.putIfAbsent(token, dynamicCardSnapshot);
                if (interfaceC893970YvQPutIfAbsent != null) {
                    dynamicCardSnapshot = interfaceC893970YvQPutIfAbsent;
                }
            }
            interfaceC893970YvQ = dynamicCardSnapshot;
            InterfaceC893970YvQ<CardInfo> interfaceC893970YvQPutIfAbsent2 = concurrentHashMap.putIfAbsent(token, interfaceC893970YvQ);
            if (interfaceC893970YvQPutIfAbsent2 != null) {
                interfaceC893970YvQ = interfaceC893970YvQPutIfAbsent2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(interfaceC893970YvQ, "getOrPut(...)");
        return interfaceC893970YvQ;
    }
}
