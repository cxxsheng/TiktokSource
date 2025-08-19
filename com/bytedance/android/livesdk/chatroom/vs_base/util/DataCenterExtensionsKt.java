package com.bytedance.android.livesdk.chatroom.vs_base.util;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C07JV;
import X.C21248617yr;
import X.InterfaceC1162704Zy;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DataCenterExtensionsKt {
    public static final IRoom LIZ = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
    public static final Episode LIZIZ = new Episode();

    public static final boolean LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        return LJ(dataCenter).isMergeVSRoom();
    }

    public static final Episode LJI(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        return (Episode) dataCenter.get("data_vs_episode_data", (String) null);
    }

    public static final Episode LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_vs_episode_data", (String) LIZIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Episode) obj;
    }

    public static final IRoom LJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_room", (String) LIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (IRoom) obj;
    }

    public static final boolean LIZLLL(DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public static final Disposable LIZIZ(DataCenter dataCenter, Function0<Unit> action) {
        Observable<AbstractC1443570nYm<?>> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(action, "action");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null) {
            return null;
        }
        InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ = c07jvLJIJI.LIZJ();
        if (interfaceC1162704ZyLIZJ != null && interfaceC1162704ZyLIZJ.getValue() != null) {
            action.invoke();
        } else {
            action.invoke();
            InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ2 = c07jvLJIJI.LIZJ();
            if (interfaceC1162704ZyLIZJ2 != null && (observableOnValueChanged = interfaceC1162704ZyLIZJ2.onValueChanged()) != null) {
                return observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(action, (Function0<Unit>) 105), 445));
            }
        }
        return null;
    }

    public static final void LJFF(DataCenter dataCenter, Function0 action) {
        Observable<AbstractC1443570nYm<?>> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(action, "action");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null);
        if (c07jvLJIJI == null) {
            return;
        }
        InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ = c07jvLJIJI.LIZJ();
        if (interfaceC1162704ZyLIZJ != null && interfaceC1162704ZyLIZJ.getValue() != null) {
            action.invoke();
            return;
        }
        InterfaceC1162704Zy<?> interfaceC1162704ZyLIZJ2 = c07jvLJIJI.LIZJ();
        if (interfaceC1162704ZyLIZJ2 == null || (observableOnValueChanged = interfaceC1162704ZyLIZJ2.onValueChanged()) == null) {
            return;
        }
        observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(action, (Function0<Unit>) 106), 445));
    }
}
