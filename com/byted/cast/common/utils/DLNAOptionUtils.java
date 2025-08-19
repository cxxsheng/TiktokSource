package com.byted.cast.common.utils;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.bean.DeviceOfflineDetectSettings;
import com.byted.cast.common.bean.DlnaCycleSearchSettings;
import com.byted.cast.common.bean.DlnaUpnpErrorRepushSetting;
import com.byted.cast.common.bean.GetPositionSetting;
import com.byted.cast.common.bean.GetStateSetting;
import com.byted.cast.common.config.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class DLNAOptionUtils {
    public static final String TAG = "DLNAOptionUtils";

    public static long getBdlinkDeviceOfflineDetectInterval() {
        return getBdlinkDeviceOfflineDetectInterval(null);
    }

    public static int getDlnaOfflineInterval() {
        return getDlnaOfflineInterval(null);
    }

    public static boolean isEnableBdlinkDiskCache() {
        return isEnableBdlinkDiskCache(null);
    }

    public static boolean isEnableBdlinkQuickQuery() {
        return isEnableBdlinkQuickQuery(null);
    }

    public static boolean isEnableBroadcastSearch() {
        return isEnableBroadcastSearch(null);
    }

    public static boolean isEnableCache() {
        return isEnableCache(null);
    }

    public static boolean isEnableDeviceOffline() {
        return isEnableDeviceOffline(null);
    }

    public static boolean isEnableMdnsSearch() {
        return isEnableMdnsSearch(null);
    }

    public static boolean isEnableSinkSsdpServer() {
        return isEnableSinkSsdpServer(null);
    }

    public static boolean isEnableSsdpCycleSearch() {
        return isEnableSsdpCycleSearch(null);
    }

    public static boolean isEnableSsdpSearch() {
        return isEnableSsdpSearch(null);
    }

    public static int getDlnaSinkNotifyInterval() {
        return ConfigManager.getInstance().getInitConfig().getDlnaSinkNotifyInterval();
    }

    public static boolean isOpenDlnaLowPerformanceMode() {
        return ConfigManager.getInstance().getInitConfig().getDlnaLowPerformanceMode();
    }

    public static boolean isEnableSearch() {
        if (!isEnableSearch(null) && !isEnableDlnaCycleSearch(null)) {
            return false;
        }
        return true;
    }

    public static boolean isEnableDlnaSearch(ContextManager.CastContext castContext) {
        if (!isEnableSearch(castContext) && !isEnableDlnaCycleSearch(castContext)) {
            return false;
        }
        return true;
    }

    public static boolean isEnablePrivateProtPlayOpt(ContextManager.CastContext castContext) {
        return ContextManager.getConfigManager(castContext).getInitConfig().isEnablePrivateProtPlayOpt();
    }

    public static int getDlnaCycleSearchCount(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        int cycleSearchCount;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaCycleSearchSettings dlnaCycleSearchSettings = configManager.getInitConfig().getDlnaCycleSearchSettings();
        if (dlnaCycleSearchSettings != null && (cycleSearchCount = dlnaCycleSearchSettings.getCycleSearchCount()) > 0) {
            return cycleSearchCount;
        }
        return 0;
    }

    public static int getDlnaCycleSearchInterval(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        int cycleSearchInterval;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaCycleSearchSettings dlnaCycleSearchSettings = configManager.getInitConfig().getDlnaCycleSearchSettings();
        if (dlnaCycleSearchSettings != null && (cycleSearchInterval = dlnaCycleSearchSettings.getCycleSearchInterval()) > 0) {
            return cycleSearchInterval;
        }
        return 5;
    }

    public static int getDlnaDetectDeviceMode(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getInitConfig().getDlnaDetectDeviceMode();
    }

    public static int getDlnaUpnpErrorRepushMode(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting = configManager.getInitConfig().getDlnaUpnpErrorRepushSetting();
        if (dlnaUpnpErrorRepushSetting != null) {
            return dlnaUpnpErrorRepushSetting.getRepushMode();
        }
        return 0;
    }

    public static boolean isAlwaysSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaCycleSearchSettings dlnaCycleSearchSettings = configManager.getInitConfig().getDlnaCycleSearchSettings();
        if (dlnaCycleSearchSettings != null && dlnaCycleSearchSettings.getCycleSearchCount() < 0) {
            return true;
        }
        return false;
    }

    public static boolean isEnableBdLePrivateProtocol(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getInitConfig().isEnableBdLePrivateProtocol();
    }

    public static boolean isEnableBdlinkDiskCache(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.BdlinkEnableDiskCache", false);
    }

    public static boolean isEnableBdlinkQuickQuery(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.BdlinkEnableQuickQuery", false);
    }

    public static boolean isEnableDlnaCycleSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaCycleSearchSettings dlnaCycleSearchSettings = configManager.getInitConfig().getDlnaCycleSearchSettings();
        if (dlnaCycleSearchSettings != null) {
            return dlnaCycleSearchSettings.isEnableCycleSearch();
        }
        return false;
    }

    public static boolean isEnableDlnaSinkCustomizedService(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableDlnaSinkCustomizedService = configManager.getInitConfig().isEnableDlnaSinkCustomizedService();
        if (boolIsEnableDlnaSinkCustomizedService != null) {
            return boolIsEnableDlnaSinkCustomizedService.booleanValue();
        }
        return false;
    }

    public static boolean isEnableDlnaSourceCustomizedService(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableDlnaSourceCustomizedService = configManager.getInitConfig().isEnableDlnaSourceCustomizedService();
        if (boolIsEnableDlnaSourceCustomizedService != null) {
            return boolIsEnableDlnaSourceCustomizedService.booleanValue();
        }
        return false;
    }

    public static boolean isEnableFindDeviceByName(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getInitConfig().isEnableFindDeviceByName();
    }

    public static boolean isEnableNewSeekLogic(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getInitConfig().isEnableNewSeekLogic();
    }

    public static boolean isEnableSinkDlnaUdpBroadcast(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        return configManager.getInitConfig().isEnableSinkDlnaUdpBroadcast();
    }

    public static boolean isEnableSourceDlnaIpv6(ContextManager.CastContext castContext) {
        Boolean optionByBoolean = ConfigManager.getInstance().getOptionByBoolean(10084);
        if (optionByBoolean == null) {
            return ConfigManager.getInstance().getLocalGrayConfigByBoolean("ByteCast.EnableSourceDlnaIPv6", false);
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isShouldStopPositionTaskBeforePlay(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetPositionSetting getPositionSetting = configManager.getInitConfig().getGetPositionSetting();
        if (getPositionSetting != null) {
            return getPositionSetting.isShouldStopPositionTaskBeforePlay();
        }
        return true;
    }

    public static boolean isShouldStopStateTaskBeforePlay(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetStateSetting getStateSetting = configManager.getInitConfig().getGetStateSetting();
        if (getStateSetting != null) {
            return getStateSetting.isShouldStopStateTaskBeforePlay();
        }
        return true;
    }

    public static long getBdlinkDeviceOfflineDetectInterval(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DeviceOfflineDetectSettings deviceOfflineDetectSettings = configManager.getInitConfig().getDeviceOfflineDetectSettings();
        if (deviceOfflineDetectSettings != null) {
            long detectIntervalMills = deviceOfflineDetectSettings.getDetectIntervalMills();
            if (detectIntervalMills > 0) {
                return detectIntervalMills;
            }
        }
        try {
            if (configManager.getLocalGrayConfig("ByteCast.BdlinkOfflineInterval") instanceof String) {
                return Integer.parseInt((String) r1) * 1000;
            }
            return 30000L;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 30000L;
        }
    }

    public static int getDlnaOfflineInterval(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Object localGrayConfig = configManager.getLocalGrayConfig("ByteCast.DlnaOfflineInterval");
        try {
            if (localGrayConfig instanceof String) {
                return Integer.parseInt((String) localGrayConfig);
            }
            return 60;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 60;
        }
    }

    public static String[] getDlnaUpnpErrorRepushFriendlyNameList(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting = configManager.getInitConfig().getDlnaUpnpErrorRepushSetting();
        if (dlnaUpnpErrorRepushSetting != null) {
            String friendlyNameList = dlnaUpnpErrorRepushSetting.getFriendlyNameList();
            if (!TextUtils.isEmpty(friendlyNameList)) {
                return friendlyNameList.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            return null;
        }
        return null;
    }

    public static String[] getDlnaUpnpErrorRepushManuList(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting = configManager.getInitConfig().getDlnaUpnpErrorRepushSetting();
        if (dlnaUpnpErrorRepushSetting != null) {
            String manufactureList = dlnaUpnpErrorRepushSetting.getManufactureList();
            if (!TextUtils.isEmpty(manufactureList)) {
                return manufactureList.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            return null;
        }
        return null;
    }

    public static int getFirstQueryStateDelayTime(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetStateSetting getStateSetting = configManager.getInitConfig().getGetStateSetting();
        if (getStateSetting != null && getStateSetting.getFirstQueryStateDelayTime() >= 0) {
            return getStateSetting.getFirstQueryStateDelayTime();
        }
        return LivePhotoEditExperiments.DEFAULT;
    }

    public static int getQueryStateErrorRetryCount(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetStateSetting getStateSetting = configManager.getInitConfig().getGetStateSetting();
        if (getStateSetting != null && getStateSetting.getQueryStateErrorRetryCount() >= 0) {
            return getStateSetting.getQueryStateErrorRetryCount();
        }
        return 10;
    }

    public static int getQueryStateInterval(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetStateSetting getStateSetting = configManager.getInitConfig().getGetStateSetting();
        if (getStateSetting != null) {
            if (getStateSetting.getQueryStateInterval() < 500) {
                return LivePhotoEditExperiments.DEFAULT;
            }
            return getStateSetting.getQueryStateInterval();
        }
        return 1000;
    }

    public static int getQueryStopStateRetryCount(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        GetStateSetting getStateSetting = configManager.getInitConfig().getGetStateSetting();
        if (getStateSetting != null && getStateSetting.getQueryStopStateRetryCount() >= 0) {
            return getStateSetting.getQueryStopStateRetryCount();
        }
        return 10;
    }

    public static boolean isEnableBroadcastSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableDLNABroadCast = configManager.getInitConfig().isEnableDLNABroadCast();
        if (boolIsEnableDLNABroadCast != null) {
            return boolIsEnableDLNABroadCast.booleanValue();
        }
        Boolean optionByBoolean = configManager.getOptionByBoolean(10043);
        if (optionByBoolean == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableBroadCastSearch", false);
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isEnableCache(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableDLNACache = configManager.getInitConfig().isEnableDLNACache();
        if (boolIsEnableDLNACache != null) {
            return boolIsEnableDLNACache.booleanValue();
        }
        Boolean optionByBoolean = configManager.getOptionByBoolean(10037);
        if (optionByBoolean == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.DLNACache", false);
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isEnableDeviceOffline(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        DeviceOfflineDetectSettings deviceOfflineDetectSettings = configManager.getInitConfig().getDeviceOfflineDetectSettings();
        if (deviceOfflineDetectSettings != null) {
            return deviceOfflineDetectSettings.isEnableDetect();
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableDeviceOffline", false);
    }

    public static boolean isEnableMdnsSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean optionByBoolean = configManager.getOptionByBoolean(10082);
        CastLogger logger = ContextManager.getLogger(castContext);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localEnableMdnsSearch is : ");
        sb.append(optionByBoolean);
        logger.d(str, StringBuilderCache.release(sb));
        if (optionByBoolean == null) {
            return true;
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isEnableNewDlnaDeviceOffline(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableNewDlnaDeviceOffline = configManager.getInitConfig().isEnableNewDlnaDeviceOffline();
        if (boolIsEnableNewDlnaDeviceOffline != null) {
            return boolIsEnableNewDlnaDeviceOffline.booleanValue();
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableDlnaNewDeviceOffline", false);
    }

    public static boolean isEnableSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableDLNASearch = configManager.getInitConfig().isEnableDLNASearch();
        if (boolIsEnableDLNASearch != null) {
            return boolIsEnableDLNASearch.booleanValue();
        }
        Boolean optionByBoolean = configManager.getOptionByBoolean(10038);
        if (optionByBoolean == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.DLNASearch", false);
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isEnableSinkBDLinkSSDPBroadcast(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableBDLinkSinkBroadcast = configManager.getInitConfig().isEnableBDLinkSinkBroadcast();
        if (boolIsEnableBDLinkSinkBroadcast != null) {
            return boolIsEnableBDLinkSinkBroadcast.booleanValue();
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableSinkBDLinkSsdpBroadcast", false);
    }

    public static boolean isEnableSinkSsdpServer(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableBDLinkSinkSSDPSwitch = configManager.getInitConfig().isEnableBDLinkSinkSSDPSwitch();
        if (boolIsEnableBDLinkSinkSSDPSwitch == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableSinkSsdp", false);
        }
        return boolIsEnableBDLinkSinkSSDPSwitch.booleanValue();
    }

    public static boolean isEnableSourceBDLinkIpv6(ContextManager.CastContext castContext) {
        Boolean optionByBoolean = ConfigManager.getInstance().getOptionByBoolean(10084);
        CastLogger logger = ContextManager.getLogger(castContext);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localEnableBDLinkIpv6 is : ");
        sb.append(optionByBoolean);
        logger.d(str, StringBuilderCache.release(sb));
        if (optionByBoolean == null) {
            return ConfigManager.getInstance().getLocalGrayConfigByBoolean("ByteCast.EnableSourceBDLinkIPv6", true);
        }
        return optionByBoolean.booleanValue();
    }

    public static boolean isEnableSourceBDLinkSSDPBroadcast(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableBDLinkSourceBroadcast = configManager.getInitConfig().isEnableBDLinkSourceBroadcast();
        if (boolIsEnableBDLinkSourceBroadcast != null) {
            return boolIsEnableBDLinkSourceBroadcast.booleanValue();
        }
        return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableSourceBDLinkSsdpBroadcast", false);
    }

    public static boolean isEnableSsdpCycleSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableBDLinkSSDPCycleSearch = configManager.getInitConfig().isEnableBDLinkSSDPCycleSearch();
        if (boolIsEnableBDLinkSSDPCycleSearch == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableSsdpCycleSearch", false);
        }
        return boolIsEnableBDLinkSSDPCycleSearch.booleanValue();
    }

    public static boolean isEnableSsdpSearch(ContextManager.CastContext castContext) {
        ConfigManager configManager;
        if (castContext == null) {
            configManager = ConfigManager.getInstance();
        } else {
            configManager = ContextManager.getConfigManager(castContext);
        }
        Boolean boolIsEnableBDLinkSSDPSwitch = configManager.getInitConfig().isEnableBDLinkSSDPSwitch();
        if (boolIsEnableBDLinkSSDPSwitch == null) {
            return configManager.getLocalGrayConfigByBoolean("ByteCast.EnableSsdpSearch", false);
        }
        return boolIsEnableBDLinkSSDPSwitch.booleanValue();
    }
}
