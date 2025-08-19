package com.bytedance.android.live.browser.service;

import X.InterfaceC20342514c0;
import X.InterfaceC935650aLY;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnniePerformanceServiceImpl implements InterfaceC20342514c0 {
    public final Lazy LIZ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(265));

    public final IPerformanceManager LLIIZ() {
        return (IPerformanceManager) this.LIZ.getValue();
    }

    @Override // X.InterfaceC20342514c0
    public final double getCpuRate() {
        IPerformanceManager iPerformanceManagerLLIIZ = LLIIZ();
        if (iPerformanceManagerLLIIZ != null) {
            return iPerformanceManagerLLIIZ.getCpuRate();
        }
        return 0.0d;
    }

    @Override // X.InterfaceC20342514c0
    public final double getCpuSpeed() {
        IPerformanceManager iPerformanceManagerLLIIZ = LLIIZ();
        if (iPerformanceManagerLLIIZ != null) {
            return iPerformanceManagerLLIIZ.getCpuSpeed();
        }
        return 0.0d;
    }

    @Override // X.InterfaceC20342514c0
    public final float getTemperature() {
        IPerformanceManager iPerformanceManagerLLIIZ = LLIIZ();
        if (iPerformanceManagerLLIIZ != null) {
            return iPerformanceManagerLLIIZ.getTemperature();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC20342514c0
    public final void startMonitorFPS(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IPerformanceManager iPerformanceManagerLLIIZ = LLIIZ();
        if (iPerformanceManagerLLIIZ != null) {
            iPerformanceManagerLLIIZ.startMonitorFps(scene);
        }
    }

    @Override // X.InterfaceC20342514c0
    public final void stopMonitorFPS(String str, final Function2<? super Double, ? super JSONObject, Unit> function2) {
        IPerformanceManager iPerformanceManagerLLIIZ = LLIIZ();
        if (iPerformanceManagerLLIIZ != null) {
            iPerformanceManagerLLIIZ.stopMonitorFps(str, new InterfaceC935650aLY() { // from class: X.08Cu
                @Override // X.InterfaceC935650aLY
                public final void LIZ(int i, long j, long j2) {
                }

                @Override // X.InterfaceC935650aLY
                public final void LIZIZ(double d, JSONObject jSONObject) {
                    Function2<Double, JSONObject, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Double.valueOf(d), jSONObject);
                    }
                }
            });
        }
        IPerformanceManager iPerformanceManagerLLIIZ2 = LLIIZ();
        if (iPerformanceManagerLLIIZ2 != null) {
            iPerformanceManagerLLIIZ2.releaseFpsMonitor(str);
        }
    }
}
