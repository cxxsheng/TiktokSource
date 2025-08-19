package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1587520rIx;
import X.AbstractC1588240rK7;
import X.C0ATP;
import X.C269410AaO;
import X.C269430AaQ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588610rKi;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC269440AaR;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiteInteractionPlugin extends AbstractC1588240rK7 implements InterfaceC269440AaR {
    public static final /* synthetic */ int f = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public final CompositeDisposable d;
    public final Lazy e;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        C269430AaQ.LIZ("LiteInteractionPlugin onUnload");
        this.d.clear();
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        C269430AaQ.LIZ("LiteInteractionPlugin onLoad");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C269410AaO.class).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 118), 22));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    public LiteInteractionPlugin(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = new CompositeDisposable();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 3));
    }

    @Override // X.InterfaceC269440AaR
    public final void LIZJ(Function1<? super AbstractC1587520rIx<?>, Boolean> predicate, Function2<? super AbstractC1587520rIx<?>, ? super Integer, Unit> action) {
        InterfaceC1702406ep<? extends C0ATP> interfaceC1702406epPz0;
        C0ATP value;
        InterfaceC1588610rKi interfaceC1588610rKi;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
        if (interfaceC1585630rFuLJIILJJIL != null && (interfaceC1702406epPz0 = interfaceC1585630rFuLJIILJJIL.Pz0()) != null && (value = interfaceC1702406epPz0.getValue()) != null && (value instanceof InterfaceC1588610rKi) && (interfaceC1588610rKi = (InterfaceC1588610rKi) value) != null) {
            interfaceC1588610rKi.LIZJ(predicate, action);
        }
    }
}
