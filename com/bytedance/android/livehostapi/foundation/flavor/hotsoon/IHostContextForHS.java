package com.bytedance.android.livehostapi.foundation.flavor.hotsoon;

import X.C933930aIm;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.Locale;

/* loaded from: classes8.dex */
public interface IHostContextForHS extends IService {
    int appIcon();

    int appId();

    String appName();

    Context context();

    Locale currentLocale();

    String getChannel();

    <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z);

    C933930aIm getCurrentLocation();

    EffectManager getEffectManager();

    Pair<String, String> getFreeFlowModel();

    String getNearbyCityCode();

    String getPackageName();

    String getServerDeviceId();

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    void initDownloadableModelSupport();

    boolean isBoe();

    boolean isLocalTest();

    boolean isNeedProtectUnderage();

    int liveId();

    void refreshClientABTestValues();
}
