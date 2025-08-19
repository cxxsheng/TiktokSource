package com.bytedance.android.btm.api.provider;

import android.app.Application;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.IAppLaunchDepend;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function3;

/* loaded from: classes47.dex */
public interface IBtmDefaultConfig {
    IALogDepend getALogDepend();

    int getAppId();

    String[] getAppIds();

    IAppLaunchDepend getAppLaunchDepend();

    IAppLogDepend getAppLogDepend();

    Application getApplication();

    ISettingDepend getClientDataTrackerConfig();

    String getColdStartBPage();

    boolean getDebug();

    String getDefaultA();

    String getDeviceId();

    boolean getEnableBtmPageAnnotation();

    boolean getEnableDebugCrash();

    IExecutorDepend getExecutorDepend();

    boolean getHasLancet();

    CopyOnWriteArraySet<HybridContainerClass> getHybridContainers();

    ISettingDepend getLocalTestSettingDepend();

    ILogDepend getLogDepend();

    IMonitorDepend getMonitorDepend();

    ISettingDepend getSchemaSettingDepend();

    ISettingDepend getSettingDepend();

    Map<String, String> getShareNodeCD();

    CopyOnWriteArraySet<String> getUnknownWhiteSet();

    String getUpdateVersionCode();

    Function3<Long, Long, String, Object> getUploadALog();

    String getVersionName();

    boolean isLazyOpt();
}
