package com.bytedance.android.ad.rewarded;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.excitingvideo.draw.IRewardAdEnvDepend;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;

/* loaded from: classes19.dex */
public final class RewardAdEnvDependImpl implements IRewardAdEnvDepend {
    @Override // com.ss.android.excitingvideo.draw.IRewardAdEnvDepend
    public void ensureInitialized() {
        RewardedAdSdkService.LIZ().ensureInitialized(AppContextManager.INSTANCE.getApplicationContext());
    }
}
