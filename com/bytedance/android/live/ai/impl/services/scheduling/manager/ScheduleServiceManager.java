package com.bytedance.android.live.ai.impl.services.scheduling.manager;

import X.AbstractC912750Zkc;
import X.C435340GvR;
import X.C912690ZkW;
import X.C912700ZkX;
import X.C912710ZkY;
import X.C912740Zkb;
import X.InterfaceC912680ZkV;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS4S0700000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public final class ScheduleServiceManager {
    public final ConcurrentHashMap<C435340GvR, C912700ZkX> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class<? extends InterfaceC912680ZkV>, C435340GvR> LIZIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<IAudioCallback> LIZJ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<IVideoCallback> LIZLLL = new CopyOnWriteArrayList<>();

    public final List<InterfaceC912680ZkV> LIZLLL() {
        Collection<C912700ZkX> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((C912700ZkX) it.next()).LIZ);
        }
        return arrayList;
    }

    public final void LJFF() {
        try {
            LIZJ(AFLambdaS380S0000000_22.get$arr$(22));
            synchronized (this) {
                this.LIZ.clear();
                this.LIZJ.clear();
                this.LIZLLL.clear();
            }
            new C912740Zkb("All services removed successfully", 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.scheduling.man.ScheduleServiceManager", "removeAllServices", "java/lang/Exception", ProfileManager.VERSION);
            new C912690ZkW(ServiceError.UNKNOWN, "Failed to remove all services", e);
        }
    }

    public final void LIZIZ(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Collection<C912700ZkX> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((C912700ZkX) obj).LIZIZ == ServiceState.ACTIVE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            callback.invoke(new C912740Zkb("No services to deactivate", 2));
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C912700ZkX c912700ZkX = (C912700ZkX) it.next();
            C435340GvR serviceId = c912700ZkX.LIZ.getServiceId();
            LJI(serviceId, ServiceState.DEACTIVATING);
            c912700ZkX.LIZ.LJIIJ(new ALambdaS4S0700000_22(intRef, (Ref.IntRef) booleanRef, (Ref.BooleanRef) arrayList2, (List<String>) serviceId, (C435340GvR) this, (ScheduleServiceManager) arrayList, (List<C912700ZkX>) callback, (Function1<? super AbstractC912750Zkc, Unit>) 2));
        }
    }

    public final void LIZ(Function1<? super AbstractC912750Zkc, Unit> callback) {
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Collection<C912700ZkX> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C912700ZkX c912700ZkX = (C912700ZkX) next;
            if (c912700ZkX.LIZIZ == ServiceState.INITIALIZED || c912700ZkX.LIZIZ == ServiceState.DEACTIVATED) {
                arrayList.add(next);
            }
        }
        int i2 = 2;
        if (arrayList.isEmpty()) {
            callback.invoke(new C912740Zkb("No services to activate", 2));
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C912700ZkX c912700ZkX2 = (C912700ZkX) it2.next();
            C435340GvR serviceId = c912700ZkX2.LIZ.getServiceId();
            int i3 = C912710ZkY.LIZ[c912700ZkX2.LIZIZ.ordinal()];
            if (i3 != i && i3 != i2) {
                if (i3 != 3) {
                    int i4 = intRef.element + 1;
                    intRef.element = i4;
                    if (i4 == arrayList.size() && !booleanRef.element) {
                        callback.invoke(new C912740Zkb("All services activated successfully", i2));
                    }
                } else {
                    int i5 = intRef.element + 1;
                    intRef.element = i5;
                    if (i5 == arrayList.size() && !booleanRef.element) {
                        callback.invoke(new C912740Zkb("All services activated successfully", i2));
                    }
                }
            } else {
                LJI(serviceId, ServiceState.ACTIVATING);
                c912700ZkX2.LIZ.LIZLLL(new ALambdaS4S0700000_22(intRef, (Ref.IntRef) booleanRef, (Ref.BooleanRef) arrayList2, (List<String>) serviceId, (C435340GvR) this, (ScheduleServiceManager) arrayList, (List<C912700ZkX>) callback, (Function1<? super AbstractC912750Zkc, Unit>) 1));
                i = 1;
                i2 = 2;
            }
        }
    }

    public final void LIZJ(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Collection<C912700ZkX> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C912700ZkX c912700ZkX = (C912700ZkX) obj;
            if (c912700ZkX.LIZIZ == ServiceState.ACTIVE || c912700ZkX.LIZIZ == ServiceState.DEACTIVATED || c912700ZkX.LIZIZ == ServiceState.INITIALIZED) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            callback.invoke(new C912740Zkb("No services to destroy", 2));
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C912700ZkX c912700ZkX2 = (C912700ZkX) it.next();
            C435340GvR serviceId = c912700ZkX2.LIZ.getServiceId();
            LJI(serviceId, ServiceState.DESTROYING);
            c912700ZkX2.LIZ.LJIILIIL(new ALambdaS4S0700000_22(intRef, (Ref.IntRef) booleanRef, (Ref.BooleanRef) arrayList2, (List<String>) serviceId, (C435340GvR) this, (ScheduleServiceManager) arrayList, (List<C912700ZkX>) callback, (Function1<? super AbstractC912750Zkc, Unit>) 3));
        }
    }

    public final void LJ(Function1<? super AbstractC912750Zkc, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Set<C435340GvR> setKeySet = this.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List<C435340GvR> list = CollectionsKt___CollectionsKt.toList(setKeySet);
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(callback, (Function1<? super String, Unit>) 51);
        if (list.isEmpty()) {
            aLambdaS906S0100000_22.invoke(new C912740Zkb("No services to initialize", 2));
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList = new ArrayList();
        for (C435340GvR c435340GvR : list) {
            C912700ZkX c912700ZkX = this.LIZ.get(c435340GvR);
            if (c912700ZkX != null && c912700ZkX.LIZIZ == ServiceState.UNINITIALIZED) {
                LJI(c435340GvR, ServiceState.INITIALIZING);
                c912700ZkX.LIZ.initialize(new ALambdaS4S0700000_22(intRef, (Ref.IntRef) booleanRef, (Ref.BooleanRef) arrayList, (List<String>) c435340GvR, (C435340GvR) this, (ScheduleServiceManager) list, (List<C912700ZkX>) aLambdaS906S0100000_22, (Function1<? super AbstractC912750Zkc, Unit>) 4));
            } else {
                int i = intRef.element + 1;
                intRef.element = i;
                if (i == list.size()) {
                    aLambdaS906S0100000_22.invoke(new C912740Zkb("All services initialized successfully", 2));
                }
            }
        }
    }

    public final void LJI(C435340GvR c435340GvR, ServiceState serviceState) {
        C912700ZkX c912700ZkX = this.LIZ.get(c435340GvR);
        if (c912700ZkX == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(serviceState, "<set-?>");
        c912700ZkX.LIZIZ = serviceState;
    }
}
