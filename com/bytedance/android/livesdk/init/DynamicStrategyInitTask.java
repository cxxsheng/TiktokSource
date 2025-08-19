package com.bytedance.android.livesdk.init;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;

@Task(businessInfo = "WTO_DynamicStrategyInitTask", value = MotionEventCompat.AXIS_GENERIC_3)
/* loaded from: classes25.dex */
public final class DynamicStrategyInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        IDynamicStrategyService iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class);
        if (iDynamicStrategyService == null) {
            SafetyGuard.ensureNotReachHere("DynamicStrategyService is null");
        } else {
            iDynamicStrategyService.init();
        }
    }
}
