package com.bytedance.android.annie.service.monitor.performance;

import X.InterfaceC20342514c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class DefaultAnniePerformanceService implements InterfaceC20342514c0 {
    @Override // X.InterfaceC20342514c0
    public double getCpuRate() {
        return 0.0d;
    }

    @Override // X.InterfaceC20342514c0
    public double getCpuSpeed() {
        return 0.0d;
    }

    @Override // X.InterfaceC20342514c0
    public float getTemperature() {
        return 0.0f;
    }

    @Override // X.InterfaceC20342514c0
    public void startMonitorFPS(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC20342514c0
    public void stopMonitorFPS(String str, Function2<? super Double, ? super JSONObject, Unit> function2) {
    }
}
