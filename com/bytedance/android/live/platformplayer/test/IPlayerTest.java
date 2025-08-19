package com.bytedance.android.live.platformplayer.test;

import X.C07ME;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceImpl")
@ServiceDummyLookup("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceDummy")
/* loaded from: classes34.dex */
public interface IPlayerTest extends IService {
    void consumeSei(String str);

    C07ME getTestMockData();
}
