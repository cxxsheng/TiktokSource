package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C061G;
import X.C1593530rSe;
import X.InterfaceC1162204Zt;
import Y.AConsumerS106S0100000_19;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;

/* loaded from: classes13.dex */
public final class LivePublicScreenWidthState extends AbstractC1620380s9x<Integer> {
    public Disposable b;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_room_ps_width";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return 0;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1593530rSeLIZ.z.LIZ(c1593530rSeLIZ, C1593530rSe.B[24])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 42), 15));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }
}
