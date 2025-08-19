package com.bytedance.android.live.core.tetris.componentx.schedule;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public final class ComponentLoadStrategyInfo {
    public LinkedHashMap<Integer, Long> LIZ;
    public Map<String, Double> LIZIZ;

    public final void setLoadStrategy(String str) {
    }

    public final void setAllBatchLoadConfig(LinkedHashMap<Integer, Long> linkedHashMap) {
        this.LIZ = linkedHashMap;
    }

    public final void setSinglePriorityConfig(Map<String, Double> map) {
        this.LIZIZ = map;
    }
}
