package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1484310ocU;
import X.InterfaceC1467590oBW;
import X.InterfaceC1468260oCb;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayTaskBuilderScopeImpl implements InterfaceC1468260oCb {
    public final String LIZ;
    public Function0<? extends Completable> LIZIZ;
    public final List<Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit>> LIZJ;

    @Override // X.InterfaceC1468260oCb
    public final void LIZJ(Function0<? extends Completable> actionProvider) {
        Intrinsics.checkNotNullParameter(actionProvider, "actionProvider");
        this.LIZIZ = actionProvider;
    }

    @Override // X.InterfaceC1468250oCa
    public final void LIZIZ(Function2<? super InterfaceC1467590oBW, ? super AbstractC1484310ocU, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LIZJ).add(callback);
    }

    public XplayTaskBuilderScopeImpl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = AFLambdaS328S0000000_30.get$arr$(249);
        this.LIZJ = new ArrayList();
    }
}
