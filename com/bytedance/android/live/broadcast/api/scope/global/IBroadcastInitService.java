package com.bytedance.android.live.broadcast.api.scope.global;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.broadcast.BroadcastInitService")
/* loaded from: classes25.dex */
public interface IBroadcastInitService extends IService {
    void start(String str);
}
