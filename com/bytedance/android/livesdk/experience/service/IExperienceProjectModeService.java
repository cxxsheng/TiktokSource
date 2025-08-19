package com.bytedance.android.livesdk.experience.service;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.projectmode.DslDebugInfoData;

@ServiceLookup("com.bytedance.android.live.projectmode.ExperienceProjectModeService")
/* loaded from: classes34.dex */
public interface IExperienceProjectModeService extends IService {
    void openDSLDialog(Context context, DslDebugInfoData dslDebugInfoData);
}
