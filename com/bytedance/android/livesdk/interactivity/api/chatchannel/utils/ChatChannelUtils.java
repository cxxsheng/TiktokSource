package com.bytedance.android.livesdk.interactivity.api.chatchannel.utils;

import X.AbstractC1443570nYm;
import X.C04YG;
import X.C1576740r1Z;
import X.C1578490r4O;
import X.C1578920r55;
import X.C1579190r5W;
import X.C1579790r6U;
import X.C1674706aM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1580710r7y;
import X.InterfaceC1580870r8E;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import Y.AActionS415S0200000_32;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS144S0100000_4;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelUtils {
    @JvmStatic
    public static final long LIZLLL(RoomContext roomContext) {
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ = LIZJ(roomContext);
        if (interfaceC1579180r5VLIZJ != null) {
            return interfaceC1579180r5VLIZJ.getChannelId();
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final InterfaceC1579180r5V LIZJ(RoomContext roomContext) {
        PropertyOwner propertyOwnerX3;
        AbstractC1443570nYm abstractC1443570nYm;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ(roomContext);
        if (interfaceC1579000r5DLIZIZ != null && (propertyOwnerX3 = interfaceC1579000r5DLIZIZ.x3()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerX3.c) != null) {
            return (InterfaceC1579180r5V) C1579790r6U.LIZIZ(abstractC1443570nYm);
        }
        return null;
    }

    @JvmStatic
    public static final InterfaceC1162204Zt<Boolean> LJ(RoomContext roomContext) {
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext)) == null) {
            return null;
        }
        return interfaceC1583400rCJLIZJ.q71();
    }

    @JvmStatic
    public static final boolean LJIIJ(RoomContext roomContext) {
        ContainerType containerType;
        C1579190r5W config;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = LIZIZ(roomContext);
        if (interfaceC1579000r5DLIZIZ != null && (config = interfaceC1579000r5DLIZIZ.getConfig()) != null) {
            containerType = config.LIZ;
        } else {
            containerType = null;
        }
        if (containerType == ContainerType.MultiTab) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final InterfaceC1702406ep<InterfaceC1579000r5D> LJIILL(RoomContext roomContext) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) == null) {
            return null;
        }
        return interfaceC1580710r7yLIZ.MS();
    }

    @JvmStatic
    public static final ContainerType LIZ(RoomContext roomContext) {
        PadOrientation value;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        if (PadConfigUtils.LIZJ() && LJIIJ(roomContext)) {
            if (roomContext != null && (interfaceC1162704ZyMm1 = roomContext.mm1()) != null) {
                value = interfaceC1162704ZyMm1.getValue();
            } else {
                value = null;
            }
            if (value == PadOrientation.PORTRAIT) {
                return ContainerType.MultiTab;
            }
            return ContainerType.PublicScreen;
        }
        if (LJIIJ(roomContext)) {
            return ContainerType.MultiTab;
        }
        return ContainerType.PublicScreen;
    }

    @JvmStatic
    public static final InterfaceC1579000r5D LIZIZ(RoomContext roomContext) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) == null || (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) == null) {
            return null;
        }
        return interfaceC1702406epMS.getValue();
    }

    @JvmStatic
    public static final InterfaceC1580870r8E LJI(RoomContext roomContext) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1580870r8E> interfaceC1702406epFG;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) == null || (interfaceC1702406epFG = interfaceC1580710r7yLIZ.FG()) == null) {
            return null;
        }
        return interfaceC1702406epFG.getValue();
    }

    @JvmStatic
    public static final InterfaceC1579360r5n LJII(RoomContext roomContext) {
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1579360r5n> interfaceC1702406epW60;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext)) == null || (interfaceC1702406epW60 = interfaceC1583400rCJLIZJ.W60()) == null) {
            return null;
        }
        return interfaceC1702406epW60.getValue();
    }

    @JvmStatic
    public static final InterfaceC1579360r5n LJIIIIZZ(RoomContext roomContext) {
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1579360r5n> interfaceC1702406epQF0;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext)) == null || (interfaceC1702406epQF0 = interfaceC1583400rCJLIZJ.QF0()) == null) {
            return null;
        }
        return interfaceC1702406epQF0.getValue();
    }

    @JvmStatic
    public static final boolean LJIIIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Long l = (Long) dataCenter.get("multi_selected_tab_id", (String) 0L);
        if (l != null && l.longValue() == 10) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJJI(RoomContext roomContext) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        if ((roomContext != null || (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null) && (interfaceC1162204ZtLJJJJZI = roomContext.LJJJJZI()) != null) {
            return interfaceC1162204ZtLJJJJZI.getValue().booleanValue();
        }
        return true;
    }

    @JvmStatic
    public static final Object LJFF(long j, RoomContext roomContext) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1580870r8E> interfaceC1702406epFG;
        InterfaceC1580870r8E value;
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) == null || (interfaceC1702406epFG = interfaceC1580710r7yLIZ.FG()) == null || (value = interfaceC1702406epFG.getValue()) == null) {
            return null;
        }
        return value.KX0(j);
    }

    @JvmStatic
    public static final Disposable LJIILIIL(DataCenter dataCenter, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AtomicBoolean atomicBoolean = new AtomicBoolean(LJIIL(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2), dataCenter));
        callback.invoke(Boolean.valueOf(atomicBoolean.get()));
        return LJIIZILJ(dataCenter, new ALambdaS306S0300000_32(dataCenter, (DataCenter) atomicBoolean, (AtomicBoolean) callback, (Function1<? super Boolean, Unit>) 18));
    }

    @JvmStatic
    public static final Disposable LJIILLIIL(Function1 callback, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
            return null;
        }
        if (PadConfigUtils.LIZJ() && LJIIJ(roomContext)) {
            return DataContextExtensionKt.LIZIZ(roomContext.mm1(), new ALambdaS505S0200000_32(callback, (Function1<? super ContainerType, Unit>) roomContext, (RoomContext) 149));
        }
        callback.invoke(LIZ(roomContext));
        return null;
    }

    @JvmStatic
    public static final Disposable LJIJ(final DataCenter dataCenter, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observer observer = new Observer() { // from class: X.0r2X
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                callback.invoke(Boolean.valueOf(ChatChannelUtils.LJIIIZ(dataCenter)));
            }
        };
        dataCenter.observe("multi_selected_tab_id", observer);
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(dataCenter, observer, 12));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    @JvmStatic
    public static final boolean LJIIL(RoomContext roomContext, DataCenter dataCenter) {
        boolean z;
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1579360r5n interfaceC1579360r5nLJII;
        InterfaceC1162204Zt<C1578920r55> state2;
        C1578920r55 value2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (LIZ(roomContext) == ContainerType.MultiTab) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIIJJI = LJIIJJI(roomContext);
        if (z) {
            if (zLJIIJJI) {
                if (LJIIIZ(dataCenter) && (interfaceC1579360r5nLJII = LJII(roomContext)) != null && (state2 = interfaceC1579360r5nLJII.getState()) != null && (value2 = state2.getValue()) != null && C1576740r1Z.LIZ(value2)) {
                    return true;
                }
                return false;
            }
        } else if (zLJIIJJI) {
            InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = LJIIIIZZ(roomContext);
            if (interfaceC1579360r5nLJIIIIZZ != null && (state = interfaceC1579360r5nLJIIIIZZ.getState()) != null && (value = state.getValue()) != null) {
                return C1576740r1Z.LIZ(value);
            }
            return false;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = LJ(roomContext);
        if (interfaceC1162204ZtLJ != null) {
            return interfaceC1162204ZtLJ.getValue().booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final void LJIILJJIL(DataCenter dataCenter, Function1 callback) {
        Disposable disposableSubscribe;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtFm1;
        Observable<Integer> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C04YG c04yg = RoomContext.R9;
        AtomicBoolean atomicBoolean = new AtomicBoolean(LJIIL(C04YG.LIZLLL(c04yg, dataCenter, 0L, 2), dataCenter));
        ALambdaS306S0300000_32 aLambdaS306S0300000_32 = new ALambdaS306S0300000_32(dataCenter, (DataCenter) atomicBoolean, (AtomicBoolean) callback, (Function1<? super Boolean, Unit>) 19);
        callback.invoke(Boolean.valueOf(atomicBoolean.get()));
        Disposable disposableLJIIZILJ = LJIIZILJ(dataCenter, new ALambdaS863S0100000_32(aLambdaS306S0300000_32, (Function0<Unit>) 208));
        if (!PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2)) != null && (interfaceC1162204ZtFm1 = roomContextLIZLLL.Fm1()) != null && (observableOnValueChanged = interfaceC1162204ZtFm1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS888S0100000_4(aLambdaS306S0300000_32, (Function0<Unit>) 50), 260));
        } else {
            disposableSubscribe = null;
        }
        Intrinsics.checkNotNullExpressionValue(Disposables.LIZ(new AActionS415S0200000_32(disposableLJIIZILJ, disposableSubscribe, 13)), "fromAction(...)");
    }

    @JvmStatic
    public static final Disposable LJIIZILJ(final DataCenter dataCenter, Function0<Unit> callback) {
        final Disposable disposableSubscribe;
        final Disposable disposableSubscribe2;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<C1578920r55> state;
        Observable<C1578920r55> observableOnValueChanged2;
        InterfaceC1162204Zt<C1578920r55> state2;
        Observable<C1578920r55> observableOnValueChanged3;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        final AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(callback, 9);
        dataCenter.observe("multi_selected_tab_id", aObjectS144S0100000_4);
        InterfaceC1579360r5n interfaceC1579360r5nLJII = LJII(roomContextLIZLLL);
        final Disposable disposableSubscribe3 = null;
        if (interfaceC1579360r5nLJII != null && (state2 = interfaceC1579360r5nLJII.getState()) != null && (observableOnValueChanged3 = state2.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(callback, (Function0<Unit>) 484), 260));
        } else {
            disposableSubscribe = null;
        }
        InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = LJIIIIZZ(roomContextLIZLLL);
        if (interfaceC1579360r5nLJIIIIZZ != null && (state = interfaceC1579360r5nLJIIIIZZ.getState()) != null && (observableOnValueChanged2 = state.onValueChanged()) != null) {
            disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(callback, (Function0<Unit>) 485), 260));
        } else {
            disposableSubscribe2 = null;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = LJ(roomContextLIZLLL);
        if (interfaceC1162204ZtLJ != null && (observableOnValueChanged = interfaceC1162204ZtLJ.onValueChanged()) != null) {
            disposableSubscribe3 = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS896S0100000_12((Function0) callback, (Function0<Unit>) 38), 260));
        }
        Disposable disposableLIZ = Disposables.LIZ(new Action() { // from class: X.0PMH
            @Override // io.reactivex.functions.Action
            public final void run() {
                dataCenter.removeObserver(aObjectS144S0100000_4);
                Disposable disposable = disposableSubscribe;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = disposableSubscribe2;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                Disposable disposable3 = disposableSubscribe3;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }
}
