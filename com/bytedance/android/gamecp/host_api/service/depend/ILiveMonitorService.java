package com.bytedance.android.gamecp.host_api.service.depend;

import java.util.Map;

/* loaded from: classes35.dex */
public interface ILiveMonitorService {
    Double getCpuRate();

    Double getGpuUsed();

    Float getTemperature();

    void onModuleStart(String str, Map<String, String> map);

    void onModuleStop(String str);
}
