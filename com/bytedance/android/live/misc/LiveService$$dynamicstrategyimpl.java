package com.bytedance.android.live.misc;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.dynamicstrategy.impl.DynamicStrategyService;

/* loaded from: classes27.dex */
public class LiveService$$dynamicstrategyimpl {
    public static void registerP1Service() {
    }

    public static void registerP2Service() {
    }

    public static void registerP0Service() {
        ServiceManager.registerService(IDynamicStrategyService.class, new DynamicStrategyService());
    }

    public static void registerService() {
        ServiceManager.registerService(IDynamicStrategyService.class, new DynamicStrategyService());
    }
}
