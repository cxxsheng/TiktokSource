package com.bytedance.android.livesdk.gift.vs.panel.statemachine.helper;

import X.AbstractC1648330st2;
import X.AbstractC1648540stN;
import X.AbstractC1648580stR;
import X.AbstractC909630Zfa;
import X.C1486800ogV;
import X.C15979067i;
import X.C1648290ssy;
import X.C909600ZfX;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftReceiverStateHelperKt {
    public static final StateMachine<AbstractC1648330st2, GiftStateMachineConfig.Event, AbstractC1648580stR> LIZ(Function1<? super AbstractC909630Zfa<? extends AbstractC1648330st2, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC15980067j.LJJLIL.getClass();
        return C909600ZfX.LIZ(new ALambdaS505S0200000_32((InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class), (InterfaceC1642330sjM) listener, (Function1<? super AbstractC909630Zfa<? extends AbstractC1648540stN, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit>) 140));
    }

    public static final boolean LIZIZ(int i) {
        List arrayList;
        Intrinsics.checkNotNullParameter(null, "receiver");
        AbstractC1648330st2 abstractC1648330st2LIZLLL = C1648290ssy.LJIIL().LIZLLL();
        if (abstractC1648330st2LIZLLL == null || (arrayList = abstractC1648330st2LIZLLL.LIZIZ(i).LIZ) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((IBaseUserBase) it.next()).getIdString();
        throw null;
    }
}
