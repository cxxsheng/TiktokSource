package com.bytedance.android.livehostapi.foundation.flavor.dylite;

import X.C19RC;
import X.C933930aIm;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.Locale;

/* loaded from: classes8.dex */
public interface IHostContextForDylite extends IService {
    int appIcon();

    int appId();

    String appName();

    Context context();

    Locale currentLocale();

    String getChannel();

    <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z);

    C933930aIm getCurrentLocation();

    EffectManager getEffectManager();

    C19RC getHostBoeParams();

    C933930aIm getNearByLocation();

    String getNearbyCityCode();

    String getPackageName();

    String getServerDeviceId();

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    boolean isBoe();

    boolean isLocalTest();

    boolean isNeedProtectUnderage();

    int liveId();

    void refreshClientABTestValues();
}
