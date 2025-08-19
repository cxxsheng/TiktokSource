package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.broadcast.api.BroadcastApiService")
/* loaded from: classes8.dex */
public interface IBroadcastApiService extends IService {
    String getCurrentResolutionKey();
}
