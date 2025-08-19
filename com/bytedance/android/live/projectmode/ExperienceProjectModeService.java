package com.bytedance.android.live.projectmode;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.experience.service.IExperienceProjectModeService;
import com.bytedance.android.livesdk.projectmode.DslDebugInfoData;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ExperienceProjectModeService implements IExperienceProjectModeService {
    public ExperienceProjectModeService() {
        ServiceManager.registerService(IExperienceProjectModeService.class, this);
    }

    @Override // com.bytedance.android.livesdk.experience.service.IExperienceProjectModeService
    public void openDSLDialog(Context context, DslDebugInfoData info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService != null) {
            iLiveSdkProjectModeService.openDSLDialog(context, info);
        }
    }
}
