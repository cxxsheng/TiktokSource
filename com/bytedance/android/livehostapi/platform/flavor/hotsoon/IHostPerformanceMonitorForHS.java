package com.bytedance.android.livehostapi.platform.flavor.hotsoon;

import X.InterfaceC1288380jWT;
import X.InterfaceC1288390jWU;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IHostPerformanceMonitorForHS extends IService {
    Map<String, String> getCacheInfo();

    Map<String, Double> getCpuRate();

    Map<String, Long> getMemory();

    float getTemperature();

    void init();

    void removeFpsTracer(String str);

    void startBlockTracer(String str);

    void startFpsTracer();

    void startFpsTracer(String str);

    void stopBlockTracer(String str, InterfaceC1288390jWU interfaceC1288390jWU);

    void stopFpsTracer(InterfaceC1288380jWT interfaceC1288380jWT);

    void stopFpsTracer(String str, InterfaceC1288380jWT interfaceC1288380jWT, InterfaceC1288390jWU interfaceC1288390jWU);
}
