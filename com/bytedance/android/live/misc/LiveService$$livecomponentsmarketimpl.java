package com.bytedance.android.live.misc;

import com.bytedance.android.live.componentsmarket.api.IComponentsMarketService;
import com.bytedance.android.live.componentsmarket.impl.ComponentsMarketService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes34.dex */
public class LiveService$$livecomponentsmarketimpl {
    public static void registerService() {
        ServiceManager.registerService(IComponentsMarketService.class, new ComponentsMarketService());
    }
}
