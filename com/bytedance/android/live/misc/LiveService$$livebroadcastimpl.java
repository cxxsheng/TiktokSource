package com.bytedance.android.live.misc;

import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.ScopeCollectBroadcastService;
import com.bytedance.android.live.broadcast.api.IScopeCollectBroadcastService;
import com.bytedance.android.live.core.broadcast.IBroadcastCoreService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class LiveService$$livebroadcastimpl {
    public static void registerService() {
        ServiceManager.registerService(IBroadcastCoreService.class, new BroadcastService());
        ServiceManager.registerService(IScopeCollectBroadcastService.class, new ScopeCollectBroadcastService());
    }
}
