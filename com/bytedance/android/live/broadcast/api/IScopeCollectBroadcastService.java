package com.bytedance.android.live.broadcast.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.broadcast.ScopeCollectBroadcastService")
@ServiceDummyLookup("com.bytedance.android.live.broadcast.api.dummy.ScopeCollectServiceDummy")
/* loaded from: classes25.dex */
public interface IScopeCollectBroadcastService extends IService {
    void registerScopeService();
}
