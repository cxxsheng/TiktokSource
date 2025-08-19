package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import X.C19RC;
import X.C933930aIm;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.Locale;

/* loaded from: classes8.dex */
public interface IHostContextForDouyin extends IService {
    int appIcon();

    int appId();

    String appName();

    Context context();

    Locale currentLocale();

    String getChannel();

    <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z);

    C933930aIm getCurrentLocation();

    String getDevicePlatform();

    EffectManager getEffectManager();

    <T> T getHostABValue(String str, String str2, T t2, T t3);

    C19RC getHostBoeParams();

    C933930aIm getNearByLocation();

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
