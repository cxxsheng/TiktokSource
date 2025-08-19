package com.bytedance.android.livehostapi.platform.flavor.dylite;

import X.InterfaceC1288380jWT;
import X.InterfaceC1288390jWU;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IHostPerformanceMonitorFroDylite extends IService {
    Map<String, String> getCacheInfo();

    Map<String, Double> getCpuRate();

    Map<String, Long> getMemory();

    float getTemperature();

    void init();

    void startBlockTracer(String str);

    void startFpsTracer();

    void stopBlockTracer(String str, InterfaceC1288390jWU interfaceC1288390jWU);

    void stopFpsTracer(InterfaceC1288380jWT interfaceC1288380jWT);
}
