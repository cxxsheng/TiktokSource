package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.livesdk.TTLiveSDKContext;

@Task(businessInfo = "WTO_LiveFeatureServiceTask", value = 31)
/* loaded from: classes47.dex */
public final class FeatureServiceTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        TTLiveSDKContext.initFeatureService(true);
    }
}
