package com.bytedance.android.livehostapi.platform;

import X.InterfaceC1288380jWT;
import X.InterfaceC1288390jWU;
import android.view.Window;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes16.dex */
public interface IHostPerformanceMonitor extends IService {
    Map<String, String> getCacheInfo();

    Map<String, Double> getCpuRate();

    double getGpuUsage();

    Map<String, Double> getInstantCpuRate();

    Map<String, Long> getMemory();

    Map<String, Long> getSceneCpuTime();

    float getTemperature();

    void init();

    void initGpuMonitor();

    void removeFpsTracer(String str);

    void startBlockTracer(String str);

    void startFpsTracer();

    void startFpsTracer(String str);

    void startFpsTracer(String str, Window window);

    void startGpuMonitor();

    void stopBlockTracer(String str, InterfaceC1288390jWU interfaceC1288390jWU);

    void stopFpsTracer(InterfaceC1288380jWT interfaceC1288380jWT);

    void stopFpsTracer(String str, InterfaceC1288380jWT interfaceC1288380jWT, InterfaceC1288390jWU interfaceC1288390jWU);

    void stopGpuMonitor();
}
