package com.bytedance.android.ec.hybrid.card.event;

import X.C0N0V;
import com.bytedance.android.ec.hybrid.service.IECEventCenterService;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEventCenter {
    public static final ECEventCenter LIZ = new ECEventCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(39));

    public static IECEventCenterService LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IECEventCenterService) value;
    }

    @JvmStatic
    public static final void LIZ(Function1<? super C0N0V, Boolean> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        LIZ.getClass();
        LIZIZ().LJI(condition);
    }

    @JvmStatic
    public static final void enqueueEvent(ECEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ.getClass();
        LIZIZ().LIZ(event);
    }

    @JvmStatic
    public static final void unregisterJsEventSubscriber(String eventName, ECJsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        LIZ.getClass();
        LIZIZ().LIZLLL(eventName, subscriber);
    }

    public static void registerJsEventSubscriber$default(String eventName, ECJsEventSubscriber subscriber, String sceneID, long j, String containerId, int i, Object obj) {
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        if ((i & 16) != 0) {
            containerId = UUID.randomUUID().toString();
        }
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        LIZ.getClass();
        LIZIZ().LJFF(eventName, subscriber, sceneID, j, containerId);
    }
}
