package com.bytedance.android.livesdk.init;

import android.content.Context;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;

@Task(businessInfo = "WTO_LynxInitTask", value = 10)
/* loaded from: classes25.dex */
public final class LynxInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        Context context;
        IBaseBrowserService iBaseBrowserService;
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null && (context = iHostContext.context()) != null && (iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class)) != null) {
            iBaseBrowserService.tryInitEnvIfNeeded(context);
        }
    }
}
