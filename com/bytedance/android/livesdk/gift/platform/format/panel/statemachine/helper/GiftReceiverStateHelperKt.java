package com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.helper;

import X.AbstractC1648540stN;
import X.AbstractC1648580stR;
import X.AbstractC909630Zfa;
import X.C1640940sh7;
import X.C1648520stL;
import X.C909600ZfX;
import X.InterfaceC1458510nws;
import X.InterfaceC1634720sX5;
import X.InterfaceC1642330sjM;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftReceiverStateHelperKt {
    public static final StateMachine<AbstractC1648540stN, GiftStateMachineConfig.Event, AbstractC1648580stR> LIZ(Function1<? super AbstractC909630Zfa<? extends AbstractC1648540stN, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> listener) {
        InterfaceC1458510nws interfaceC1458510nws;
        FormatRevenueInstanceScope scope;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ScopeManager scopeManager = ScopeManager.LIZ;
        InterfaceC1634720sX5 interfaceC1634720sX5 = C1640940sh7.LIZ;
        if (interfaceC1634720sX5 != null && (scope = interfaceC1634720sX5.getScope()) != null) {
            scopeManager.getClass();
            interfaceC1458510nws = (InterfaceC1458510nws) ScopeManager.LJFF(scope, InterfaceC1642330sjM.class);
        } else {
            interfaceC1458510nws = null;
        }
        return C909600ZfX.LIZ(new ALambdaS505S0200000_32((InterfaceC1642330sjM) interfaceC1458510nws, (InterfaceC1642330sjM) listener, (Function1<? super AbstractC909630Zfa<? extends AbstractC1648540stN, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit>) 136));
    }

    public static final boolean LIZIZ(int i) {
        List arrayList;
        Intrinsics.checkNotNullParameter(null, "receiver");
        AbstractC1648540stN abstractC1648540stNLIZIZ = C1648520stL.LJIIIIZZ().f.LIZIZ();
        if (abstractC1648540stNLIZIZ == null || (arrayList = abstractC1648540stNLIZIZ.LIZIZ(i).LIZ) == null) {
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
