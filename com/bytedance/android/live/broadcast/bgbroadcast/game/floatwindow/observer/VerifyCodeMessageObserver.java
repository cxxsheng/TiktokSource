package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C1456450ntY;
import X.C1457080nuZ;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VerifyCodeMessageObserver extends AbstractC1452790nne {
    public final C1457080nuZ b;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        this.a.add(RxBus.LIZJ().LIZIZ(C1456450ntY.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 46), 39), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(10), 39)));
    }

    public VerifyCodeMessageObserver(C1457080nuZ dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = dataContext;
    }
}
