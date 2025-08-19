package com.bytedance.android.ec.adapter.api.performance;

import java.util.Map;

/* loaded from: classes7.dex */
public interface IECPerformanceStrategyMonitor {
    void updatePerformanceExecuteMonitor(Map<String, String> map, int i);

    void updatePerformanceNotifyMonitor(Map<String, String> map, int i);
}
