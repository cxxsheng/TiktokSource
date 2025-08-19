package com.bytedance.android.livesdk.config;

import X.C668970Q5s;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public final class ShakeGalileoParamsConfig {
    public static final ShakeGalileoParamsConfig INSTANCE = new ShakeGalileoParamsConfig();

    public final Map<String, Double> getDefaultParams() {
        HashMap map = new HashMap();
        map.put("speed_shake_millisecond", Double.valueOf(C668970Q5s.LJJJLIIL().getMinShakeSpeed()));
        map.put("min_shake_interval", Double.valueOf(1024.0d));
        map.put("shake_interval_millisecond", Double.valueOf(55.0d));
        return map;
    }
}
