package com.bytedance.android.livesdk.init;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;

@Task(businessInfo = "WTO_BMFInitTask", value = 18)
/* loaded from: classes16.dex */
public class BMFInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
        if (iPullStreamService != null) {
            iPullStreamService.tryInstallBMFPlugin();
        }
    }
}
