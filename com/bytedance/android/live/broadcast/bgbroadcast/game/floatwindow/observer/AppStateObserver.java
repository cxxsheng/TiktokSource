package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C1457080nuZ;
import X.C1458850nxQ;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AppStateObserver extends AbstractC1452790nne {
    public final C1457080nuZ b;
    public final C1458850nxQ c;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        C1457080nuZ c1457080nuZ = this.b;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c1457080nuZ.u.LIZ(c1457080nuZ, C1457080nuZ.E[19])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 27), 29)), this.a);
    }

    public AppStateObserver(C1457080nuZ dataContext, C1458850nxQ c1458850nxQ) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = dataContext;
        this.c = c1458850nxQ;
    }
}
