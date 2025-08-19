package com.bytedance.android.ec.hybrid.card.event;

import O.O;
import X.C0JY7;
import X.C0N0V;
import X.C587420Mu9;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.IECEventCenterService;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEventCenterSerivceDefaultImpl implements IECEventCenterService {
    public static volatile ECEventCenterSerivceDefaultImpl LIZ;

    public static ECEventCenterSerivceDefaultImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (ECEventCenterSerivceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECEventCenterSerivceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LJI(Function1<? super C0N0V, Boolean> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        boolean z = ECEventCenterImpl.LIZ;
        Collection<CopyOnWriteArrayList> collectionValues = ECEventCenterImpl.LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (CopyOnWriteArrayList copyOnWriteArrayList : collectionValues) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Intrinsics.checkNotNull(copyOnWriteArrayList);
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNull(next);
                if (condition.invoke(next).booleanValue()) {
                    linkedHashSet.add(next);
                }
            }
            if (!linkedHashSet.isEmpty()) {
                copyOnWriteArrayList.removeAll(linkedHashSet);
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LIZ(ECEvent event) {
        List<String> list;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = ECEventCenterImpl.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        if (((Number) ECEventCenterImpl.LJ.getValue()).intValue() <= 0 || jCurrentTimeMillis - ECEventCenterImpl.LIZLLL > ((Number) r2.getValue()).intValue()) {
            Iterator it = ECEventCenterImpl.LIZIZ().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ECEvent eCEvent = (ECEvent) it.next();
                Intrinsics.checkNotNull(eCEvent);
                if (!ECEventCenterImpl.LIZLLL(eCEvent, Long.valueOf(jCurrentTimeMillis))) {
                    hashSet.add(eCEvent);
                }
            }
            ECEventCenterImpl.LIZIZ().removeAll(hashSet);
            ECEventCenterImpl.LIZLLL = jCurrentTimeMillis;
        }
        if (!ECEventCenterImpl.LIZ || (list = ECEventCenterImpl.LIZJ) == null || !list.contains(event.a)) {
            ECEventCenterImpl.LIZIZ().add(event);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ECEventCenterImpl.LIZJ().get(event.a);
        if (copyOnWriteArrayList != null && (true ^ copyOnWriteArrayList.isEmpty())) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                C0N0V c0n0v = (C0N0V) it2.next();
                Intrinsics.checkNotNull(c0n0v);
                ECEventCenterImpl.LIZ(event, c0n0v);
            }
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C587420Mu9.LIZIZ, O.C("there are no subscribers of ", event.a));
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LIZIZ(List list, boolean z) {
        ECEventCenterImpl.LIZ = z;
        ECEventCenterImpl.LIZJ = list;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LJII(C0N0V c0n0v, String str) {
        if (str == null) {
            boolean z = ECEventCenterImpl.LIZ;
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ECEventCenterImpl.LIZJ().get(str);
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(c0n0v);
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LIZLLL(String eventName, ECJsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        boolean z = ECEventCenterImpl.LIZ;
        int iHashCode = subscriber.hashCode();
        Lazy lazy = ECEventCenterImpl.LJII;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(iHashCode));
        if (concurrentHashMap != null) {
            Object obj = concurrentHashMap.get(eventName);
            if (obj != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ECEventCenterImpl.LIZJ().get(eventName);
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(obj);
                }
                concurrentHashMap.remove(eventName);
            }
            if (concurrentHashMap.isEmpty()) {
                ((ConcurrentHashMap) lazy.getValue()).remove(Integer.valueOf(iHashCode));
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LJ(C0N0V c0n0v, String str, boolean z) {
        ECEventCenterImpl.LJ(c0n0v, str, z);
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LJFF(String eventName, final ECJsEventSubscriber subscriber, String sceneID, long j, String containerId) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        boolean z = ECEventCenterImpl.LIZ;
        C0N0V c0n0v = new C0N0V(sceneID, containerId, j, new C0JY7() { // from class: X.0N0f
            @Override // X.C0JY7
            public final void LIZ(String eventName2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName2, "eventName");
                subscriber.onReceiveJsEvent(new ECJs2NativeEvent(eventName2, map));
            }
        });
        int iHashCode = subscriber.hashCode();
        Lazy lazy = ECEventCenterImpl.LJII;
        if (((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(iHashCode)) == null) {
            ((ConcurrentHashMap) lazy.getValue()).put(Integer.valueOf(iHashCode), new ConcurrentHashMap());
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) lazy.getValue()).get(Integer.valueOf(iHashCode));
        if (concurrentHashMap != null) {
            concurrentHashMap.put(eventName, c0n0v);
        }
        ECEventCenterImpl.LJ(c0n0v, eventName, false);
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECEventCenterService
    public final void LIZJ(String eventName, String sceneId, Long l, Long l2, Boolean bool) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        boolean z = ECEventCenterImpl.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        Iterator it = ECEventCenterImpl.LIZIZ().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ECEvent eCEvent = (ECEvent) it.next();
            if (!Intrinsics.areEqual(eCEvent.a, eventName) || !Intrinsics.areEqual(eCEvent.c, sceneId) || ((bool != null && !Intrinsics.areEqual(Boolean.valueOf(eCEvent.f), bool)) || ((l != null && eCEvent.b >= l.longValue()) || (l2 != null && eCEvent.b <= l2.longValue())))) {
                Intrinsics.checkNotNull(eCEvent);
                if (!ECEventCenterImpl.LIZLLL(eCEvent, Long.valueOf(jCurrentTimeMillis))) {
                }
            }
            Intrinsics.checkNotNull(eCEvent);
            hashSet.add(eCEvent);
        }
        ECEventCenterImpl.LIZIZ().removeAll(hashSet);
        ECEventCenterImpl.LIZLLL = jCurrentTimeMillis;
    }
}
