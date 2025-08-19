package com.bytedance.android.livehostapi.foundation.flavor.xt;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;

/* loaded from: classes8.dex */
public interface IHostContextForXT extends IService {
    int appIcon();

    int appId();

    String appName();

    Context context();

    String getChannel();

    <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z);

    String getPackageName();

    String getServerDeviceId();

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    boolean isLocalTest();

    boolean isNeedProtectUnderage();

    int liveId();

    void refreshClientABTestValues();
}
