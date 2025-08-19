package com.bytedance.android.livehostapi.business;

import com.bytedance.android.live.base.IService;

/* loaded from: classes34.dex */
public interface IHostMultiDeviceResume extends IService {
    boolean canUseNew();

    boolean hostIconEnable();

    boolean liveIconOpt();

    void startResume(boolean z, long j, String str, String str2, String str3);
}
