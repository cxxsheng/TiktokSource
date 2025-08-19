package com.bytedance.android.ec.adapter.api.performance;

import java.util.Map;

/* loaded from: classes7.dex */
public abstract class ECBasePerformanceStrategyTask {
    public abstract boolean onTriggerDegrade(int i, Map<String, String> map, IECPerformanceStrategyMonitor iECPerformanceStrategyMonitor);

    public abstract boolean onTriggerEnhance(int i, Map<String, String> map, IECPerformanceStrategyMonitor iECPerformanceStrategyMonitor);

    public abstract void onTriggerOrigin(Map<String, String> map, IECPerformanceStrategyMonitor iECPerformanceStrategyMonitor);
}
