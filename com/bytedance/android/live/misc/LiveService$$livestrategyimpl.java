package com.bytedance.android.live.misc;

import com.bytedance.android.live.impl.StrategyService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes16.dex */
public class LiveService$$livestrategyimpl {
    public static void registerService() {
        ServiceManager.registerService(IStrategyService.class, new StrategyService());
    }
}
