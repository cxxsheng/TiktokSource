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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class BtmDefaultConfigProvider {
    public static final BtmDefaultConfigProvider INSTANCE = new BtmDefaultConfigProvider();
    public static final Lazy service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(100));

    private final IBtmDefaultConfig getService() {
        return (IBtmDefaultConfig) service$delegate.getValue();
    }

    public final boolean isLazyOpt() {
        IBtmDefaultConfig service = getService();
        if (service != null) {
            return service.isLazyOpt();
        }
        return false;
    }

    public final IALogDepend getALogDepend() {
        IBtmDefaultConfig service;
        IALogDepend aLogDepend;
        if (!isLazyOpt() || (service = getService()) == null || (aLogDepend = service.getALogDepend()) == null) {
            return null;
        }
        return aLogDepend;
    }

    public final int getAppId() {
        IBtmDefaultConfig service;
        if (!isLazyOpt() || (service = getService()) == null) {
            return 0;
        }
        return service.getAppId();
    }

    public final String[] getAppIds() {
        String[] appIds;
        if (!isLazyOpt()) {
            return new String[0];
        }
        IBtmDefaultConfig service = getService();
        if (service != null && (appIds = service.getAppIds()) != null) {
            return appIds;
        }
        return new String[0];
    }

    public final IAppLaunchDepend getAppLaunchDepend() {
        IBtmDefaultConfig service;
        IAppLaunchDepend appLaunchDepend;
        if (!isLazyOpt() || (service = getService()) == null || (appLaunchDepend = service.getAppLaunchDepend()) == null) {
            return null;
        }
        return appLaunchDepend;
    }

    public final IAppLogDepend getAppLogDepend() {
        IBtmDefaultConfig service;
        IAppLogDepend appLogDepend;
        if (!isLazyOpt() || (service = getService()) == null || (appLogDepend = service.getAppLogDepend()) == null) {
            return null;
        }
        return appLogDepend;
    }

    public final Application getApplication() {
        IBtmDefaultConfig service;
        Application application;
        if (!isLazyOpt() || (service = getService()) == null || (application = service.getApplication()) == null) {
            return null;
        }
        return application;
    }

    public final ISettingDepend getClientDataTrackerConfig() {
        IBtmDefaultConfig service;
        ISettingDepend clientDataTrackerConfig;
        if (!isLazyOpt() || (service = getService()) == null || (clientDataTrackerConfig = service.getClientDataTrackerConfig()) == null) {
            return null;
        }
        return clientDataTrackerConfig;
    }

    public final String getColdStartBPage() {
        IBtmDefaultConfig service;
        String coldStartBPage;
        if (!isLazyOpt() || (service = getService()) == null || (coldStartBPage = service.getColdStartBPage()) == null) {
            return "";
        }
        return coldStartBPage;
    }

    public final boolean getDebug() {
        IBtmDefaultConfig service;
        if (!isLazyOpt() || (service = getService()) == null) {
            return false;
        }
        return service.getDebug();
    }

    public final String getDefaultA() {
        IBtmDefaultConfig service;
        String defaultA;
        if (!isLazyOpt() || (service = getService()) == null || (defaultA = service.getDefaultA()) == null) {
            return "";
        }
        return defaultA;
    }

    public final String getDeviceId() {
        IBtmDefaultConfig service;
        String deviceId;
        if (!isLazyOpt() || (service = getService()) == null || (deviceId = service.getDeviceId()) == null) {
            return "";
        }
        return deviceId;
    }

    public final boolean getEnableBtmPageAnnotation() {
        IBtmDefaultConfig service;
        if (!isLazyOpt() || (service = getService()) == null) {
            return false;
        }
        return service.getHasLancet();
    }

    public final boolean getEnableDebugCrash() {
        IBtmDefaultConfig service;
        if (!isLazyOpt() || (service = getService()) == null) {
            return true;
        }
        return service.getHasLancet();
    }

    public final IExecutorDepend getExecutorDepend() {
        IBtmDefaultConfig service;
        IExecutorDepend executorDepend;
        if (!isLazyOpt() || (service = getService()) == null || (executorDepend = service.getExecutorDepend()) == null) {
            return null;
        }
        return executorDepend;
    }

    public final boolean getHasLancet() {
        IBtmDefaultConfig service;
        if (!isLazyOpt() || (service = getService()) == null) {
            return false;
        }
        return service.getHasLancet();
    }

    public final CopyOnWriteArraySet<HybridContainerClass> getHybridContainers() {
        IBtmDefaultConfig service;
        CopyOnWriteArraySet<HybridContainerClass> hybridContainers;
        if (!isLazyOpt() || (service = getService()) == null || (hybridContainers = service.getHybridContainers()) == null) {
            return null;
        }
        return hybridContainers;
    }

    public final ISettingDepend getLocalTestSettingDepend() {
        IBtmDefaultConfig service;
        ISettingDepend localTestSettingDepend;
        if (!isLazyOpt() || (service = getService()) == null || (localTestSettingDepend = service.getLocalTestSettingDepend()) == null) {
            return null;
        }
        return localTestSettingDepend;
    }

    public final ILogDepend getLogDepend() {
        IBtmDefaultConfig service;
        ILogDepend logDepend;
        if (!isLazyOpt() || (service = getService()) == null || (logDepend = service.getLogDepend()) == null) {
            return null;
        }
        return logDepend;
    }

    public final IMonitorDepend getMonitorDepend() {
        IBtmDefaultConfig service;
        IMonitorDepend monitorDepend;
        if (!isLazyOpt() || (service = getService()) == null || (monitorDepend = service.getMonitorDepend()) == null) {
            return null;
        }
        return monitorDepend;
    }

    public final ISettingDepend getSchemaSettingDepend() {
        IBtmDefaultConfig service;
        ISettingDepend schemaSettingDepend;
        if (!isLazyOpt() || (service = getService()) == null || (schemaSettingDepend = service.getSchemaSettingDepend()) == null) {
            return null;
        }
        return schemaSettingDepend;
    }

    public final ISettingDepend getSettingDepend() {
        IBtmDefaultConfig service;
        ISettingDepend settingDepend;
        if (!isLazyOpt() || (service = getService()) == null || (settingDepend = service.getSettingDepend()) == null) {
            return null;
        }
        return settingDepend;
    }

    public final Map<String, String> getShareNodeCD() {
        Map<String, String> shareNodeCD;
        if (!isLazyOpt()) {
            return MapsKt__MapsKt.emptyMap();
        }
        IBtmDefaultConfig service = getService();
        if (service != null && (shareNodeCD = service.getShareNodeCD()) != null) {
            return shareNodeCD;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final CopyOnWriteArraySet<String> getUnknownWhiteSet() {
        IBtmDefaultConfig service;
        CopyOnWriteArraySet<String> unknownWhiteSet;
        if (!isLazyOpt() || (service = getService()) == null || (unknownWhiteSet = service.getUnknownWhiteSet()) == null) {
            return null;
        }
        return unknownWhiteSet;
    }

    public final String getUpdateVersionCode() {
        IBtmDefaultConfig service;
        String updateVersionCode;
        if (!isLazyOpt() || (service = getService()) == null || (updateVersionCode = service.getUpdateVersionCode()) == null) {
            return "";
        }
        return updateVersionCode;
    }

    public final Function3<Long, Long, String, Object> getUploadALog() {
        IBtmDefaultConfig service;
        Function3<Long, Long, String, Object> uploadALog;
        if (!isLazyOpt() || (service = getService()) == null || (uploadALog = service.getUploadALog()) == null) {
            return null;
        }
        return uploadALog;
    }

    public final String getVersionName() {
        IBtmDefaultConfig service;
        String versionName;
        if (!isLazyOpt() || (service = getService()) == null || (versionName = service.getVersionName()) == null) {
            return "";
        }
        return versionName;
    }
}
