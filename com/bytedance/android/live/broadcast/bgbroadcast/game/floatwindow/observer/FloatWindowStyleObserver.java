package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C1457080nuZ;
import X.C1458850nxQ;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FloatWindowStyleObserver extends AbstractC1452790nne {
    public final C1457080nuZ b;
    public final C1458850nxQ c;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        Integer numValueOf;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyCl1 = this.b.cl1();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LJIIJ;
        if (pluginProperty.LIZ().intValue() > 0) {
            numValueOf = pluginProperty.LIZ();
        } else {
            numValueOf = Integer.valueOf(FloatWindowSetting.LIZLLL().LIZ());
        }
        interfaceC1162704ZyCl1.setValue(numValueOf);
        Disposable disposableSubscribe = this.b.cl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 30), 31));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }

    public FloatWindowStyleObserver(C1457080nuZ dataContext, C1458850nxQ c1458850nxQ) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = dataContext;
        this.c = c1458850nxQ;
    }
}
