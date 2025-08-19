package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1588240rK7;
import X.C1587590rJ4;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopAggregateMsgPlugin extends AbstractC1588240rK7 {
    public static final /* synthetic */ int d = 0;
    public final InterfaceC1591810rPs b;
    public final CompositeDisposable c;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        this.c.clear();
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1587590rJ4.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(publicScreenContext, 836), 371)), this.c);
    }

    public TopAggregateMsgPlugin(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
        this.c = new CompositeDisposable();
    }
}
