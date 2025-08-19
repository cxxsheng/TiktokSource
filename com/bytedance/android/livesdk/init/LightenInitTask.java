package com.bytedance.android.livesdk.init;

import X.C1621630sBy;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;

@Task(businessInfo = "WTO_LightenInitTask", value = 8)
/* loaded from: classes46.dex */
public class LightenInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        if (!LiveFlavorUtils.isDouyin) {
            Lighten.init(LightenConfig.newBuilder(C1621630sBy.LJI()).build());
        }
    }
}
