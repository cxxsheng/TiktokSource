package com.byted.cast.common.config;

import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.UrlUtils;
import com.byted.cast.common.api.DisPlayType;
import com.byted.cast.common.api.IAppCommonDataListener;
import com.byted.cast.common.api.IAppStateListener;
import com.byted.cast.common.api.IAudioRecordAdapter;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.byted.cast.common.api.ICameraAdapter;
import com.byted.cast.common.api.IExperiment;
import com.byted.cast.common.api.IHostAddressAdapter;
import com.byted.cast.common.api.IHttpNetWork;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IMonitor;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.api.IWifiAdapter;
import com.byted.cast.common.bean.DeviceOfflineDetectSettings;
import com.byted.cast.common.bean.DlnaCycleSearchSettings;
import com.byted.cast.common.bean.DlnaUpnpErrorRepushSetting;
import com.byted.cast.common.bean.GetPositionSetting;
import com.byted.cast.common.bean.GetStateSetting;
import com.byted.cast.common.bean.PrivateStateConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes43.dex */
public class Config {
    public String aId;
    public String aesKey;
    public String appId;
    public String appSecret;
    public WeakReference<IAppStateListener> appStateListenerRef;
    public IAudioRecordAdapter audioRecordAdapter;
    public boolean autoPlayAudio;
    public long bdlinkDiskCacheDetectIntervalMills;
    public List<WeakReference<IBindSdkInfoListener>> bindSdkInfoListenerRefs;
    public ICameraAdapter cameraAdapter;
    public int channelId;
    public String chromeCastId;
    public WeakReference<IAppCommonDataListener> commonDataListenerRef;
    public int connectTimeout;
    public String deviceId;
    public DeviceOfflineDetectSettings deviceOfflineDetectSettings;
    public String dialAppName;
    public DisPlayType[] disPlayTypeList;
    public int disconnectReason;
    public DlnaCycleSearchSettings dlnaCycleSearchSettings;
    public int dlnaDetectDeviceMode;
    public boolean dlnaLowPerformanceMode;
    public String dlnaSetManufacturer;
    public int dlnaSinkNotifyInterval;
    public DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting;
    public String dlnaXMLParserKeys;
    public boolean enableAudioPlaying;
    public Boolean enableBDLinkSSDPCycleSearch;
    public Boolean enableBDLinkSSDPSwitch;
    public Boolean enableBDLinkSinkBroadcast;
    public Boolean enableBDLinkSinkSSDPSwitch;
    public Boolean enableBDLinkSourceBroadcast;
    public Boolean enableBLE;
    public boolean enableBdLePrivateProtocol;
    public boolean enableBdlinkMultipleIpCorrect;
    public boolean enableBdlinkSinkLinkLocalIPv6;
    public boolean enableBdlinkSourceMdnsIpv6;
    public boolean enableCallbackData;
    public boolean enableCallbackPcm;
    public Boolean enableDLNABroadCast;
    public Boolean enableDLNACache;
    public Boolean enableDLNASearch;
    public boolean enableDebug;
    public Boolean enableDlnaNewDeviceOffline;
    public Boolean enableDlnaSinkCustomizedService;
    public Boolean enableDlnaSourceCustomizedService;
    public boolean enableFileLog;
    public boolean enableFindDeviceByName;
    public boolean enableNewSeekLogic;
    public boolean enablePlaying;
    public boolean enablePrivateProtPlayOpt;
    public boolean enableSinkDlnaUdpBroadcast;
    public boolean enableVideoNativeDecode;
    public boolean enableWifiP2PSearch;
    public IExperiment experiment;
    public Boolean forceDnssd;
    public Boolean forceJmDNS;
    public GetPositionSetting getPositionSetting;
    public GetStateSetting getStateSetting;
    public boolean hasInitByteSync;
    public IHostAddressAdapter hostAddressAdapter;
    public Map<String, String> identityMap;
    public String installId;
    public boolean isInitialModeBind;
    public String lelinkAppId;
    public String lelinkAppSecret;
    public ILibraryLoader libraryLoader;
    public String licensePath;
    public String localProtocols;
    public ILogger logger;
    public ContextManager.CastContext mCastContext;
    public IMonitor monitor;
    public IHttpNetWork netAdapter;
    public String overseasGrayConfigDomain;
    public ArrayList<String> overseasMonitorConfigUrls;
    public String overseasTokenDomain;
    public String privateChannel;
    public PrivateStateConfig privateStateConfig;
    public String projectId;
    public String pullConfigDomain;
    public int serviceId;
    public String serviceName;
    public WeakReference<ISinkDataListener> sinkDataListenerRef;
    public String smartViewReceiverId;
    public boolean startUsbServer;
    public String toBDid;
    public String userId;
    public String webOSAppId;
    public IWifiAdapter wifiAdapter;
    public Object wsChannelService;
    public boolean enableClearCurrentIpWhenNetLost = true;
    public int bdlinkSinkMessageTimeout = 5000;
    public boolean enableAddEncryptShell = true;
    public int cryptoMode = 1;

    public String getAesKey() {
        return this.aesKey;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public IAudioRecordAdapter getAudioRecordAdapter() {
        return this.audioRecordAdapter;
    }

    public long getBDLinkDiskCacheDetectIntervalMills() {
        return this.bdlinkDiskCacheDetectIntervalMills;
    }

    public int getBdlinkSinkMessageTimeout() {
        return this.bdlinkSinkMessageTimeout;
    }

    public ICameraAdapter getCameraAdapter() {
        return this.cameraAdapter;
    }

    public int getChannelId() {
        return this.channelId;
    }

    public String getChromeCastId() {
        return this.chromeCastId;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getCryptoMode() {
        return this.cryptoMode;
    }

    public DeviceOfflineDetectSettings getDeviceOfflineDetectSettings() {
        return this.deviceOfflineDetectSettings;
    }

    public String getDialAppName() {
        return this.dialAppName;
    }

    public DisPlayType[] getDisPlayTypes() {
        return this.disPlayTypeList;
    }

    public int getDisconnectReason() {
        return this.disconnectReason;
    }

    public DlnaCycleSearchSettings getDlnaCycleSearchSettings() {
        return this.dlnaCycleSearchSettings;
    }

    public int getDlnaDetectDeviceMode() {
        return this.dlnaDetectDeviceMode;
    }

    public boolean getDlnaLowPerformanceMode() {
        return this.dlnaLowPerformanceMode;
    }

    public String getDlnaSetManufacturer() {
        return this.dlnaSetManufacturer;
    }

    public int getDlnaSinkNotifyInterval() {
        return this.dlnaSinkNotifyInterval;
    }

    public DlnaUpnpErrorRepushSetting getDlnaUpnpErrorRepushSetting() {
        return this.dlnaUpnpErrorRepushSetting;
    }

    public String getDlnaXMLParserKeys() {
        return this.dlnaXMLParserKeys;
    }

    public IExperiment getExperiment() {
        return this.experiment;
    }

    public GetPositionSetting getGetPositionSetting() {
        return this.getPositionSetting;
    }

    public GetStateSetting getGetStateSetting() {
        return this.getStateSetting;
    }

    public IHostAddressAdapter getHostAddressAdapter() {
        return this.hostAddressAdapter;
    }

    public Map<String, String> getIdentityMap() {
        return this.identityMap;
    }

    public String getInstallId() {
        return this.installId;
    }

    public String getLelinkAppId() {
        return this.lelinkAppId;
    }

    public String getLelinkAppSecret() {
        return this.lelinkAppSecret;
    }

    public ILibraryLoader getLibraryLoader() {
        return this.libraryLoader;
    }

    public String getLicensePath() {
        return this.licensePath;
    }

    public String getLocalProtocols() {
        return this.localProtocols;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public IMonitor getMonitor() {
        return this.monitor;
    }

    public IHttpNetWork getNetAdapter() {
        return this.netAdapter;
    }

    public String getOriginDeviceId() {
        return this.deviceId;
    }

    public String getPrivateChannel() {
        return this.privateChannel;
    }

    public PrivateStateConfig getPrivateStateConfig() {
        return this.privateStateConfig;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getPullConfigDomain() {
        return this.pullConfigDomain;
    }

    public int getServiceId() {
        return this.serviceId;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public String getSmartViewReceiverId() {
        return this.smartViewReceiverId;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getWebOSAppId() {
        return this.webOSAppId;
    }

    public IWifiAdapter getWifiAdapter() {
        return this.wifiAdapter;
    }

    public Object getWsChannelService() {
        return this.wsChannelService;
    }

    public String getaId() {
        return this.aId;
    }

    public boolean isAutoPlayAudio() {
        return this.autoPlayAudio;
    }

    public boolean isEnableAddEncryptShell() {
        return this.enableAddEncryptShell;
    }

    public boolean isEnableAudioPlaying() {
        return this.enableAudioPlaying;
    }

    public Boolean isEnableBDLinkSSDPCycleSearch() {
        return this.enableBDLinkSSDPCycleSearch;
    }

    public Boolean isEnableBDLinkSSDPSwitch() {
        return this.enableBDLinkSSDPSwitch;
    }

    public Boolean isEnableBDLinkSinkBroadcast() {
        return this.enableBDLinkSinkBroadcast;
    }

    public Boolean isEnableBDLinkSinkSSDPSwitch() {
        return this.enableBDLinkSinkSSDPSwitch;
    }

    public Boolean isEnableBDLinkSourceBroadcast() {
        return this.enableBDLinkSourceBroadcast;
    }

    public Boolean isEnableBLE() {
        return this.enableBLE;
    }

    public boolean isEnableBdLePrivateProtocol() {
        return this.enableBdLePrivateProtocol;
    }

    public boolean isEnableBdlinkMultipleIpCorrect() {
        return this.enableBdlinkMultipleIpCorrect;
    }

    public boolean isEnableBdlinkSinkLinkLocalIPv6() {
        return this.enableBdlinkSinkLinkLocalIPv6;
    }

    public boolean isEnableBdlinkSourceMdnsIpv6() {
        return this.enableBdlinkSourceMdnsIpv6;
    }

    public boolean isEnableCallbackData() {
        return this.enableCallbackData;
    }

    public boolean isEnableCallbackPcm() {
        return this.enableCallbackPcm;
    }

    public boolean isEnableClearCurrentIpWhenNetLost() {
        return this.enableClearCurrentIpWhenNetLost;
    }

    public Boolean isEnableDLNABroadCast() {
        return this.enableDLNABroadCast;
    }

    public Boolean isEnableDLNACache() {
        return this.enableDLNACache;
    }

    public Boolean isEnableDLNASearch() {
        return this.enableDLNASearch;
    }

    public boolean isEnableDebug() {
        return this.enableDebug;
    }

    public Boolean isEnableDlnaSinkCustomizedService() {
        return this.enableDlnaSinkCustomizedService;
    }

    public Boolean isEnableDlnaSourceCustomizedService() {
        return this.enableDlnaSourceCustomizedService;
    }

    public boolean isEnableFileLog() {
        return this.enableFileLog;
    }

    public boolean isEnableFindDeviceByName() {
        return this.enableFindDeviceByName;
    }

    public Boolean isEnableNewDlnaDeviceOffline() {
        return this.enableDlnaNewDeviceOffline;
    }

    public boolean isEnableNewSeekLogic() {
        return this.enableNewSeekLogic;
    }

    public boolean isEnablePlaying() {
        return this.enablePlaying;
    }

    public boolean isEnablePrivateProtPlayOpt() {
        return this.enablePrivateProtPlayOpt;
    }

    public boolean isEnableSinkDlnaUdpBroadcast() {
        return this.enableSinkDlnaUdpBroadcast;
    }

    public boolean isEnableVideoNativeDecode() {
        return this.enableVideoNativeDecode;
    }

    public boolean isEnableWifiP2PSearch() {
        return this.enableWifiP2PSearch;
    }

    public Boolean isForceDnssd() {
        return this.forceDnssd;
    }

    public Boolean isForceJmDNS() {
        return this.forceJmDNS;
    }

    public boolean isHasInitByteSync() {
        return this.hasInitByteSync;
    }

    public boolean isInitialModeBind() {
        return this.isInitialModeBind;
    }

    public boolean isStartUsbServer() {
        return this.startUsbServer;
    }

    public String getAppId() {
        if (TextUtils.isEmpty(this.appId)) {
            return "1013";
        }
        return this.appId;
    }

    public IAppStateListener getAppStateListener() {
        WeakReference<IAppStateListener> weakReference = this.appStateListenerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public IAppCommonDataListener getCommonDataListener() {
        WeakReference<IAppCommonDataListener> weakReference = this.commonDataListenerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public ISinkDataListener getSinkDataListener() {
        WeakReference<ISinkDataListener> weakReference = this.sinkDataListenerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public String getDeviceId() {
        String str = this.deviceId;
        if (TextUtils.isEmpty(str) || PreferenceUtils.isByteUserToB()) {
            return getToBDid();
        }
        return str;
    }

    public String getToBDid() {
        if (TextUtils.isEmpty(this.toBDid) || TextUtils.equals("1234567890", this.toBDid)) {
            this.toBDid = PreferenceUtils.getToBCastDid("1234567890", this.mCastContext);
        }
        return this.toBDid;
    }

    public List<IBindSdkInfoListener> getBindSdkInfoListeners() {
        IBindSdkInfoListener iBindSdkInfoListener;
        ArrayList arrayList = new ArrayList();
        List<WeakReference<IBindSdkInfoListener>> list = this.bindSdkInfoListenerRefs;
        if (list != null && list.size() > 0) {
            for (WeakReference<IBindSdkInfoListener> weakReference : this.bindSdkInfoListenerRefs) {
                if (weakReference != null && (iBindSdkInfoListener = weakReference.get()) != null) {
                    arrayList.add(iBindSdkInfoListener);
                }
            }
        }
        return arrayList;
    }

    public static class Builder {
        public String aId;
        public String aesKey;
        public String appId;
        public String appSecret;
        public IAppStateListener appStateListener;
        public IAudioRecordAdapter audioRecordAdapter;
        public boolean autoPlayAudio;
        public List<IBindSdkInfoListener> bindSdkInfoListeners;
        public ICameraAdapter cameraAdapter;
        public int channelId;
        public String chromeCastId;
        public IAppCommonDataListener commonDataListener;
        public String deviceId;
        public DeviceOfflineDetectSettings deviceOfflineDetectSettings;
        public String dialAppName;
        public DisPlayType[] disPlayTypeList;
        public int disconnectReason;
        public DlnaCycleSearchSettings dlnaCycleSearchSettings;
        public int dlnaDetectDeviceMode;
        public boolean dlnaLowPerformanceMode;
        public String dlnaSetManufacturer;
        public int dlnaSinkNotifyInterval;
        public DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting;
        public String dlnaXMLParserKeys;
        public boolean enableAudioPlaying;
        public Boolean enableBDLinkSSDPCycleSearch;
        public Boolean enableBDLinkSSDPSwitch;
        public Boolean enableBDLinkSinkBroadcast;
        public Boolean enableBDLinkSinkSSDPSwitch;
        public Boolean enableBDLinkSourceBroadcast;
        public Boolean enableBLE;
        public boolean enableBdlinkMultipleIpCorrect;
        public boolean enableBdlinkSinkLinkLocalIPv6;
        public boolean enableBdlinkSourceMdnsIpv6;
        public boolean enableCallbackData;
        public boolean enableCallbackPcm;
        public Boolean enableDLNABroadCast;
        public Boolean enableDLNACache;
        public Boolean enableDLNASearch;
        public boolean enableDebug;
        public Boolean enableDlnaNewDeviceOffline;
        public Boolean enableDlnaSinkCustomizedService;
        public Boolean enableDlnaSourceCustomizedService;
        public boolean enableFileLog;
        public boolean enableNewSeekLogic;
        public boolean enablePlaying;
        public boolean enablePrivateProtPlayOpt;
        public boolean enableSinkDlnaUdpBroadcast;
        public boolean enableVideoNativeDecode;
        public boolean enableWifiP2PSearch;
        public IExperiment experiment;
        public Boolean forceDnssd;
        public Boolean forceJmDNS;
        public GetPositionSetting getPositionSetting;
        public GetStateSetting getStateSetting;
        public boolean hasInitByteSync;
        public IHostAddressAdapter hostAddressAdapter;
        public Map<String, String> identityMap;
        public String installId;
        public String lelinkAppId;
        public String lelinkAppSecret;
        public ILibraryLoader libraryLoader;
        public String licensePath;
        public String localProtocols;
        public ILogger logger;
        public IMonitor monitor;
        public IHttpNetWork netAdapter;
        public String overseasGrayConfigDomain;
        public ArrayList<String> overseasMonitorConfigUrls;
        public String overseasTokenDomain;
        public String privateChannel;
        public PrivateStateConfig privateStateConfig;
        public String projectId;
        public String pullConfigDomain;
        public int serviceId;
        public String serviceName;
        public ISinkDataListener sinkDataListener;
        public String smartViewReceiverId;
        public boolean startUsbServer;
        public String userId;
        public String webOSAppId;
        public IWifiAdapter wifiAdapter;
        public Object wsChannelService;
        public boolean enableClearCurrentIpWhenNetLost = true;
        public int connectTimeout = 20;
        public long bdlinkDiskCacheDetectIntervalMills = 15000;
        public int bdlinkSinkMessageTimeout = 5000;
        public boolean enableFindDeviceByName = true;
        public boolean enableBdLePrivateProtocol = true;
        public boolean enableAddEncryptShell = true;
        public int cryptoMode = 1;

        public Config build() {
            Config config = new Config();
            config.appId = this.appId;
            config.appSecret = this.appSecret;
            config.deviceId = this.deviceId;
            config.projectId = this.projectId;
            config.enableDebug = this.enableDebug;
            config.monitor = this.monitor;
            config.logger = this.logger;
            config.libraryLoader = this.libraryLoader;
            config.hostAddressAdapter = this.hostAddressAdapter;
            config.audioRecordAdapter = this.audioRecordAdapter;
            config.cameraAdapter = this.cameraAdapter;
            config.wifiAdapter = this.wifiAdapter;
            config.netAdapter = this.netAdapter;
            config.experiment = this.experiment;
            config.lelinkAppId = this.lelinkAppId;
            config.lelinkAppSecret = this.lelinkAppSecret;
            config.smartViewReceiverId = this.smartViewReceiverId;
            config.privateChannel = this.privateChannel;
            config.bdlinkDiskCacheDetectIntervalMills = this.bdlinkDiskCacheDetectIntervalMills;
            config.bdlinkSinkMessageTimeout = this.bdlinkSinkMessageTimeout;
            config.enableBdlinkSinkLinkLocalIPv6 = this.enableBdlinkSinkLinkLocalIPv6;
            config.enableBdlinkSourceMdnsIpv6 = this.enableBdlinkSourceMdnsIpv6;
            config.enableBdlinkMultipleIpCorrect = this.enableBdlinkMultipleIpCorrect;
            config.dlnaXMLParserKeys = this.dlnaXMLParserKeys;
            config.dlnaSetManufacturer = this.dlnaSetManufacturer;
            config.commonDataListenerRef = new WeakReference<>(this.commonDataListener);
            config.sinkDataListenerRef = new WeakReference<>(this.sinkDataListener);
            config.appStateListenerRef = new WeakReference<>(this.appStateListener);
            config.enableFileLog = this.enableFileLog;
            config.autoPlayAudio = this.autoPlayAudio;
            config.enableCallbackData = this.enableCallbackData;
            config.enableCallbackPcm = this.enableCallbackPcm;
            config.enablePlaying = this.enablePlaying;
            config.enableAudioPlaying = this.enableAudioPlaying;
            config.aesKey = this.aesKey;
            config.enableVideoNativeDecode = this.enableVideoNativeDecode;
            config.startUsbServer = this.startUsbServer;
            config.chromeCastId = this.chromeCastId;
            config.disconnectReason = this.disconnectReason;
            config.connectTimeout = this.connectTimeout;
            config.wsChannelService = this.wsChannelService;
            config.channelId = this.channelId;
            config.aId = this.aId;
            config.installId = this.installId;
            config.serviceId = this.serviceId;
            config.hasInitByteSync = this.hasInitByteSync;
            config.localProtocols = this.localProtocols;
            config.licensePath = this.licensePath;
            config.forceDnssd = this.forceDnssd;
            config.forceJmDNS = this.forceJmDNS;
            config.enableBLE = this.enableBLE;
            config.enableDLNACache = this.enableDLNACache;
            config.enableDLNASearch = this.enableDLNASearch;
            config.enableDLNABroadCast = this.enableDLNABroadCast;
            config.enableBDLinkSinkBroadcast = this.enableBDLinkSinkBroadcast;
            config.enableBDLinkSourceBroadcast = this.enableBDLinkSourceBroadcast;
            config.enableBDLinkSSDPSwitch = this.enableBDLinkSSDPSwitch;
            config.enableBDLinkSinkSSDPSwitch = this.enableBDLinkSinkSSDPSwitch;
            config.enableBDLinkSSDPCycleSearch = this.enableBDLinkSSDPCycleSearch;
            config.addBindSdkInfoListeners(this.bindSdkInfoListeners);
            config.deviceOfflineDetectSettings = this.deviceOfflineDetectSettings;
            config.enableWifiP2PSearch = this.enableWifiP2PSearch;
            config.enableClearCurrentIpWhenNetLost = this.enableClearCurrentIpWhenNetLost;
            config.enableDlnaNewDeviceOffline = this.enableDlnaNewDeviceOffline;
            config.serviceName = this.serviceName;
            config.enableDlnaSourceCustomizedService = this.enableDlnaSourceCustomizedService;
            config.enableDlnaSinkCustomizedService = this.enableDlnaSinkCustomizedService;
            config.overseasTokenDomain = this.overseasTokenDomain;
            config.overseasGrayConfigDomain = this.overseasGrayConfigDomain;
            config.overseasMonitorConfigUrls = this.overseasMonitorConfigUrls;
            config.userId = this.userId;
            config.dlnaSinkNotifyInterval = this.dlnaSinkNotifyInterval;
            config.dlnaLowPerformanceMode = this.dlnaLowPerformanceMode;
            config.dlnaCycleSearchSettings = this.dlnaCycleSearchSettings;
            config.enableFindDeviceByName = this.enableFindDeviceByName;
            config.dlnaDetectDeviceMode = this.dlnaDetectDeviceMode;
            config.enableNewSeekLogic = this.enableNewSeekLogic;
            config.getStateSetting = this.getStateSetting;
            config.identityMap = this.identityMap;
            config.disPlayTypeList = this.disPlayTypeList;
            config.dialAppName = this.dialAppName;
            config.webOSAppId = this.webOSAppId;
            config.dlnaUpnpErrorRepushSetting = this.dlnaUpnpErrorRepushSetting;
            config.enableSinkDlnaUdpBroadcast = this.enableSinkDlnaUdpBroadcast;
            config.getPositionSetting = this.getPositionSetting;
            config.pullConfigDomain = this.pullConfigDomain;
            config.privateStateConfig = this.privateStateConfig;
            config.enableBdLePrivateProtocol = this.enableBdLePrivateProtocol;
            config.enableAddEncryptShell = this.enableAddEncryptShell;
            config.cryptoMode = this.cryptoMode;
            config.enablePrivateProtPlayOpt = this.enablePrivateProtPlayOpt;
            return config;
        }

        public Builder enableAudioPlaying(boolean z) {
            this.enableAudioPlaying = z;
            return this;
        }

        public Builder enableAutoPlayAudio(boolean z) {
            this.autoPlayAudio = z;
            return this;
        }

        public Builder enableBDLinkSSDPCycleSearch(Boolean bool) {
            this.enableBDLinkSSDPCycleSearch = bool;
            return this;
        }

        public Builder enableBDLinkSSDPSwitch(Boolean bool) {
            this.enableBDLinkSSDPSwitch = bool;
            return this;
        }

        public Builder enableBDLinkSinkBroadCast(Boolean bool) {
            this.enableBDLinkSinkBroadcast = bool;
            return this;
        }

        public Builder enableBDLinkSinkLinkLocalIPv6(boolean z) {
            this.enableBdlinkSinkLinkLocalIPv6 = z;
            return this;
        }

        public Builder enableBDLinkSinkSSDPSwitch(Boolean bool) {
            this.enableBDLinkSinkSSDPSwitch = bool;
            return this;
        }

        public Builder enableBDLinkSourceBroadCast(Boolean bool) {
            this.enableBDLinkSourceBroadcast = bool;
            return this;
        }

        public Builder enableBDLinkSourceMdnsIPv6(boolean z) {
            this.enableBdlinkSourceMdnsIpv6 = z;
            return this;
        }

        public Builder enableBLE(Boolean bool) {
            this.enableBLE = bool;
            return this;
        }

        public Builder enableBdlinkMultipleIpCorrect(boolean z) {
            this.enableBdlinkMultipleIpCorrect = z;
            return this;
        }

        public Builder enableCallbackMediaStream(boolean z) {
            this.enableCallbackData = z;
            return this;
        }

        public Builder enableCallbackPcm(boolean z) {
            this.enableCallbackPcm = z;
            return this;
        }

        public Builder enableClearCurrentIpWhenNetLost(boolean z) {
            this.enableClearCurrentIpWhenNetLost = z;
            return this;
        }

        public Builder enableDLNABroadCast(Boolean bool) {
            this.enableDLNABroadCast = bool;
            return this;
        }

        public Builder enableDLNACache(Boolean bool) {
            this.enableDLNACache = bool;
            return this;
        }

        public Builder enableDLNASearch(Boolean bool) {
            this.enableDLNASearch = bool;
            return this;
        }

        public Builder enableDebug(boolean z) {
            this.enableDebug = z;
            return this;
        }

        public Builder enableFileLog(boolean z) {
            this.enableFileLog = z;
            return this;
        }

        public Builder enableForceDnssd(Boolean bool) {
            this.forceDnssd = bool;
            return this;
        }

        public Builder enableForceJmDNS(Boolean bool) {
            this.forceJmDNS = bool;
            return this;
        }

        public Builder enablePlaying(boolean z) {
            this.enablePlaying = z;
            return this;
        }

        public Builder enableStartUsbServer(boolean z) {
            this.startUsbServer = z;
            return this;
        }

        public Builder enableVideoNativeDecode(boolean z) {
            this.enableVideoNativeDecode = z;
            return this;
        }

        public Builder enableWifiP2P(boolean z) {
            this.enableWifiP2PSearch = z;
            return this;
        }

        public Builder setAesKey(String str) {
            this.aesKey = str;
            return this;
        }

        public Builder setAppCommonDataListener(IAppCommonDataListener iAppCommonDataListener) {
            this.commonDataListener = iAppCommonDataListener;
            return this;
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppSecret(String str) {
            this.appSecret = str;
            return this;
        }

        public Builder setAppStateListener(IAppStateListener iAppStateListener) {
            this.appStateListener = iAppStateListener;
            return this;
        }

        public Builder setAudioRecordAdapter(IAudioRecordAdapter iAudioRecordAdapter) {
            this.audioRecordAdapter = iAudioRecordAdapter;
            return this;
        }

        public Builder setBDLinkDiskCacheDetectIntervalMills(long j) {
            this.bdlinkDiskCacheDetectIntervalMills = j;
            return this;
        }

        public Builder setBDLinkSinkMessageTimeout(int i) {
            this.bdlinkSinkMessageTimeout = i;
            return this;
        }

        public Builder setCameraAdapter(ICameraAdapter iCameraAdapter) {
            this.cameraAdapter = iCameraAdapter;
            return this;
        }

        public Builder setChannelId(int i) {
            this.channelId = i;
            return this;
        }

        public Builder setChromeCastId(String str) {
            this.chromeCastId = str;
            return this;
        }

        public Builder setConnectTimeout(int i) {
            this.connectTimeout = i;
            return this;
        }

        public Builder setCryptoMode(int i) {
            this.cryptoMode = i;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setDeviceOfflineDetectSettings(DeviceOfflineDetectSettings deviceOfflineDetectSettings) {
            this.deviceOfflineDetectSettings = deviceOfflineDetectSettings;
            return this;
        }

        public Builder setDialAppName(String str) {
            this.dialAppName = str;
            return this;
        }

        public Builder setDisPlayTypes(DisPlayType[] disPlayTypeArr) {
            this.disPlayTypeList = disPlayTypeArr;
            return this;
        }

        public Builder setDisconnectReason(int i) {
            this.disconnectReason = i;
            return this;
        }

        public Builder setDlnaCycleSearchSettings(DlnaCycleSearchSettings dlnaCycleSearchSettings) {
            this.dlnaCycleSearchSettings = dlnaCycleSearchSettings;
            return this;
        }

        public Builder setDlnaDetectDeviceMode(int i) {
            this.dlnaDetectDeviceMode = i;
            return this;
        }

        public Builder setDlnaLowPerformanceMode(boolean z) {
            this.dlnaLowPerformanceMode = z;
            return this;
        }

        public Builder setDlnaSetManufacturer(String str) {
            this.dlnaSetManufacturer = str;
            return this;
        }

        public Builder setDlnaSinkNotifyInterval(int i) {
            this.dlnaSinkNotifyInterval = i;
            return this;
        }

        public Builder setDlnaUpnpErrorRepushSetting(DlnaUpnpErrorRepushSetting dlnaUpnpErrorRepushSetting) {
            this.dlnaUpnpErrorRepushSetting = dlnaUpnpErrorRepushSetting;
            return this;
        }

        public Builder setDlnaXMLParserKeys(String str) {
            this.dlnaXMLParserKeys = str;
            return this;
        }

        public Builder setEnableAddEncryptShell(boolean z) {
            this.enableAddEncryptShell = z;
            return this;
        }

        public Builder setEnableBdLePrivateProtocol(boolean z) {
            this.enableBdLePrivateProtocol = z;
            return this;
        }

        public Builder setEnableDlnaNewDeviceOffline(Boolean bool) {
            this.enableDlnaNewDeviceOffline = bool;
            return this;
        }

        public Builder setEnableDlnaSinkCustomizedService(Boolean bool) {
            this.enableDlnaSinkCustomizedService = bool;
            return this;
        }

        public Builder setEnableDlnaSourceCustomizedService(Boolean bool) {
            this.enableDlnaSourceCustomizedService = bool;
            return this;
        }

        public Builder setEnableFindDeviceByName(boolean z) {
            this.enableFindDeviceByName = z;
            return this;
        }

        public Builder setEnableNewSeekLogic(boolean z) {
            this.enableNewSeekLogic = z;
            return this;
        }

        public Builder setEnablePrivateProtPlayOpt(boolean z) {
            this.enablePrivateProtPlayOpt = z;
            return this;
        }

        public Builder setEnableSinkDlnaUdpBroadcast(boolean z) {
            this.enableSinkDlnaUdpBroadcast = z;
            return this;
        }

        public Builder setExperiment(IExperiment iExperiment) {
            this.experiment = iExperiment;
            return this;
        }

        public Builder setGetPositionSetting(GetPositionSetting getPositionSetting) {
            this.getPositionSetting = getPositionSetting;
            return this;
        }

        public Builder setGetStateSetting(GetStateSetting getStateSetting) {
            this.getStateSetting = getStateSetting;
            return this;
        }

        public Builder setHasInitByteSync(boolean z) {
            this.hasInitByteSync = z;
            return this;
        }

        public Builder setHostAddressAdapter(IHostAddressAdapter iHostAddressAdapter) {
            this.hostAddressAdapter = iHostAddressAdapter;
            return this;
        }

        public Builder setInstallId(String str) {
            this.installId = str;
            return this;
        }

        public Builder setLelinkAppId(String str) {
            this.lelinkAppId = str;
            return this;
        }

        public Builder setLelinkAppSecret(String str) {
            this.lelinkAppSecret = str;
            return this;
        }

        public Builder setLibraryLoader(ILibraryLoader iLibraryLoader) {
            this.libraryLoader = iLibraryLoader;
            return this;
        }

        public Builder setLicensePath(String str) {
            this.licensePath = str;
            return this;
        }

        public Builder setLocalProtocols(String str) {
            this.localProtocols = str;
            return this;
        }

        public Builder setLogger(ILogger iLogger) {
            this.logger = iLogger;
            return this;
        }

        public Builder setMonitor(IMonitor iMonitor) {
            this.monitor = iMonitor;
            return this;
        }

        public Builder setNetAdapter(IHttpNetWork iHttpNetWork) {
            this.netAdapter = iHttpNetWork;
            return this;
        }

        public Builder setPrivateChannel(String str) {
            this.privateChannel = str;
            return this;
        }

        public Builder setPrivateStateConfig(PrivateStateConfig privateStateConfig) {
            this.privateStateConfig = privateStateConfig;
            return this;
        }

        public Builder setProjectId(String str) {
            this.projectId = str;
            return this;
        }

        public Builder setPullConfigDomain(String str) {
            this.pullConfigDomain = str;
            return this;
        }

        public Builder setServiceId(int i) {
            this.serviceId = i;
            return this;
        }

        public Builder setServiceName(String str) {
            this.serviceName = str;
            return this;
        }

        public Builder setSinkDataListener(ISinkDataListener iSinkDataListener) {
            this.sinkDataListener = iSinkDataListener;
            return this;
        }

        public Builder setSmartViewReceiverId(String str) {
            this.smartViewReceiverId = str;
            return this;
        }

        public Builder setUserId(String str) {
            this.userId = str;
            return this;
        }

        public Builder setWebOSAppId(String str) {
            this.webOSAppId = str;
            return this;
        }

        public Builder setWifiAdapter(IWifiAdapter iWifiAdapter) {
            this.wifiAdapter = iWifiAdapter;
            return this;
        }

        public Builder setWsChannelService(Object obj) {
            this.wsChannelService = obj;
            return this;
        }

        public Builder setaId(String str) {
            this.aId = str;
            return this;
        }

        public Builder modifyOverseasGrayConfigDomain(String str) {
            this.overseasGrayConfigDomain = str;
            UrlUtils.setGrayConfigDomain(str);
            return this;
        }

        public Builder modifyOverseasMonitorConfigUrls(ArrayList<String> arrayList) {
            this.overseasMonitorConfigUrls = arrayList;
            UrlUtils.setDefaultMonitorConfigUrl(arrayList);
            return this;
        }

        public Builder modifyOverseasTokenDomain(String str) {
            this.overseasTokenDomain = str;
            UrlUtils.modifyOverseasTokenDomain(str);
            return this;
        }

        public Builder setDeviceMac(String str) {
            addDeviceIdentity("mac", str);
            return this;
        }

        public Builder setDeviceSn(String str) {
            addDeviceIdentity("sn", str);
            return this;
        }

        public Builder addBindSdkInfoListener(IBindSdkInfoListener iBindSdkInfoListener) {
            if (this.bindSdkInfoListeners == null) {
                this.bindSdkInfoListeners = new ArrayList();
            }
            this.bindSdkInfoListeners.add(iBindSdkInfoListener);
            return this;
        }

        public Builder addDeviceIdentity(String str, String str2) {
            if (this.identityMap == null) {
                this.identityMap = new TreeMap();
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.identityMap.put(str, str2);
            }
            return this;
        }
    }

    public String toString() {
        return "Config[deviceId: " + this.deviceId + ", projectId: " + this.projectId + ", isInitialModeBind: " + this.isInitialModeBind + ", enableDebug: " + this.enableDebug + ", startUsbServer: " + this.startUsbServer + ", localProtocols: " + this.localProtocols + ", chromeCastId: " + this.chromeCastId + ", disconnectReason: " + this.disconnectReason + ", connectTimeout: " + this.connectTimeout + ", localProtocols: " + this.localProtocols + ", licensePath: " + this.licensePath + ", lelinkAppId: " + this.lelinkAppId + ", lelinkAppSecret: " + this.lelinkAppSecret + ", smartViewReceiverId: " + this.smartViewReceiverId + ", privateChannel: " + this.privateChannel + ", bdlinkSinkMessageTimeout: " + this.bdlinkSinkMessageTimeout + ", enableBdlinkSinkLinkLocalIPv6: " + this.enableBdlinkSinkLinkLocalIPv6 + ", enableBdlinkSourceMdnsIpv6: " + this.enableBdlinkSourceMdnsIpv6 + ", enableBdlinkMultipleIpCorrect: " + this.enableBdlinkMultipleIpCorrect + ", dlnaXMLParserKeys: " + this.dlnaXMLParserKeys + ", dlnaSetManufacturer: " + this.dlnaSetManufacturer + ", enableFileLog: " + this.enableFileLog + ", autoPlayAudio: " + this.autoPlayAudio + ", enableCallbackData: " + this.enableCallbackData + ", enableCallbackPcm: " + this.enableCallbackPcm + ", enablePlaying: " + this.enablePlaying + ", enableAudioPlaying: " + this.enableAudioPlaying + ", aesKey: " + this.aesKey + ", enableVideoNativeDecode: " + this.enableVideoNativeDecode + ", appId: " + this.appId + ", appSecret: " + this.appSecret + ", forceDnssd: " + this.forceDnssd + ", forceJmDNS: " + this.forceJmDNS + ", enableBLE: " + this.enableBLE + ", enableDLNACache: " + this.enableDLNACache + ", enableDLNASearch: " + this.enableDLNASearch + ", enableDLNABroadCast: " + this.enableDLNABroadCast + ", enableBDLinkSinkBroadcast: " + this.enableBDLinkSinkBroadcast + ", enableBDLinkSourceBroadcast: " + this.enableBDLinkSourceBroadcast + ", enableBDLinkSSDPSwitch: " + this.enableBDLinkSSDPSwitch + ", enableBDLinkSinkSSDPSwitch: " + this.enableBDLinkSinkSSDPSwitch + ", enableBDLinkSSDPCycleSearch: " + this.enableBDLinkSSDPCycleSearch + ", deviceOfflineDetectSettings: " + this.deviceOfflineDetectSettings + ", enableWifiP2PSearch: " + this.enableWifiP2PSearch + ", enableClearCurrentIpWhenNetLost: " + this.enableClearCurrentIpWhenNetLost + ", enableDlnaNewDeviceOffline: " + this.enableDlnaNewDeviceOffline + ", overseasTokenDomain: " + this.overseasTokenDomain + ", overseasGrayConfigDomain: " + this.overseasGrayConfigDomain + ", overseasMonitorConfigUrls: " + this.overseasMonitorConfigUrls + ", enableDlnaSourceCustomizedService: " + this.enableDlnaSourceCustomizedService + ", enableDlnaSinkCustomizedService: " + this.enableDlnaSinkCustomizedService + ", identityMap: " + this.identityMap + ", dlnaSinkNotifyInterval: " + this.dlnaSinkNotifyInterval + ", dlnaLowPerformanceMode: " + this.dlnaLowPerformanceMode + ", dlnaCycleSearchSettings: " + this.dlnaCycleSearchSettings + ", enableFindDeviceByName: " + this.enableFindDeviceByName + ", dlnaDetectDeviceMode: " + this.dlnaDetectDeviceMode + ", enableNewSeekLogic: " + this.enableNewSeekLogic + ", getStateSetting: " + this.getStateSetting + ", dlnaUpnpErrorRepushSetting: " + this.dlnaUpnpErrorRepushSetting + ", enableSinkDlnaUdpBroadcast: " + this.enableSinkDlnaUdpBroadcast + ", pullConfigDomain: " + this.pullConfigDomain + ", cryptoMode: " + this.cryptoMode + "]";
    }

    public void attachCastContext(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
    }

    public void enableWifiP2PSearch(boolean z) {
        this.enableWifiP2PSearch = z;
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppSecret(String str) {
        this.appSecret = str;
    }

    public void setAudioRecordAdapter(IAudioRecordAdapter iAudioRecordAdapter) {
        this.audioRecordAdapter = iAudioRecordAdapter;
    }

    public void setAutoPlayAudio(boolean z) {
        this.autoPlayAudio = z;
    }

    public void setCameraAdapter(ICameraAdapter iCameraAdapter) {
        this.cameraAdapter = iCameraAdapter;
    }

    public void setChannelId(int i) {
        this.channelId = i;
    }

    public void setChromeCastId(String str) {
        this.chromeCastId = str;
    }

    public void setConnectTimeout(int i) {
        this.connectTimeout = i;
    }

    public void setDebugMode(boolean z) {
        this.enableDebug = z;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceOfflineDetectSettings(DeviceOfflineDetectSettings deviceOfflineDetectSettings) {
        this.deviceOfflineDetectSettings = deviceOfflineDetectSettings;
    }

    public void setDisconnectReason(int i) {
        this.disconnectReason = i;
    }

    public void setDlnaSetManufacturer(String str) {
        this.dlnaSetManufacturer = str;
    }

    public void setDlnaXMLParserKeys(String str) {
        this.dlnaXMLParserKeys = str;
    }

    public void setEnableAudioPlaying(boolean z) {
        this.enableAudioPlaying = z;
    }

    public void setEnableBDLinkSSDPCycleSearch(Boolean bool) {
        this.enableBDLinkSSDPCycleSearch = bool;
    }

    public void setEnableBDLinkSSDPSwitch(Boolean bool) {
        this.enableBDLinkSSDPSwitch = bool;
    }

    public void setEnableBDLinkSinkBroadcast(Boolean bool) {
        this.enableBDLinkSinkBroadcast = bool;
    }

    public void setEnableBDLinkSinkSSDPSwitch(Boolean bool) {
        this.enableBDLinkSinkSSDPSwitch = bool;
    }

    public void setEnableBDLinkSourceBroadcast(Boolean bool) {
        this.enableBDLinkSourceBroadcast = bool;
    }

    public void setEnableBLE(Boolean bool) {
        this.enableBLE = bool;
    }

    public void setEnableCallbackData(boolean z) {
        this.enableCallbackData = z;
    }

    public void setEnableCallbackPcm(boolean z) {
        this.enableCallbackPcm = z;
    }

    public void setEnableClearCurrentIpWhenNetLost(boolean z) {
        this.enableClearCurrentIpWhenNetLost = z;
    }

    public void setEnableDLNABroadCast(Boolean bool) {
        this.enableDLNABroadCast = bool;
    }

    public void setEnableDLNACache(Boolean bool) {
        this.enableDLNACache = bool;
    }

    public void setEnableDLNASearch(Boolean bool) {
        this.enableDLNASearch = bool;
    }

    public void setEnableDlnaNewDeviceOffline(Boolean bool) {
        this.enableDlnaNewDeviceOffline = bool;
    }

    public void setEnableFileLog(boolean z) {
        this.enableFileLog = z;
    }

    public void setEnablePlaying(boolean z) {
        this.enablePlaying = z;
    }

    public void setEnableVideoNativeDecode(boolean z) {
        this.enableVideoNativeDecode = z;
    }

    public void setExperiment(IExperiment iExperiment) {
        this.experiment = iExperiment;
    }

    public void setForceDnssd(Boolean bool) {
        this.forceDnssd = bool;
    }

    public void setForceJmDNS(Boolean bool) {
        this.forceJmDNS = bool;
    }

    public void setGetStateSetting(GetStateSetting getStateSetting) {
        this.getStateSetting = getStateSetting;
    }

    public void setHasInitByteSync(boolean z) {
        this.hasInitByteSync = z;
    }

    public void setHostAddressAdapter(IHostAddressAdapter iHostAddressAdapter) {
        this.hostAddressAdapter = iHostAddressAdapter;
    }

    public void setInitialMode(boolean z) {
        this.isInitialModeBind = z;
    }

    public void setInstallId(String str) {
        this.installId = str;
    }

    public void setLelinkAppId(String str) {
        this.lelinkAppId = str;
    }

    public void setLelinkAppSecret(String str) {
        this.lelinkAppSecret = str;
    }

    public void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        this.libraryLoader = iLibraryLoader;
    }

    public void setLocalProtocols(String str) {
        this.localProtocols = str;
    }

    public void setLogger(ILogger iLogger) {
        this.logger = iLogger;
    }

    public void setMonitor(IMonitor iMonitor) {
        this.monitor = iMonitor;
    }

    public void setNetAdapter(IHttpNetWork iHttpNetWork) {
        this.netAdapter = iHttpNetWork;
    }

    public void setPrivateChannel(String str) {
        this.privateChannel = str;
    }

    public void setProjectId(String str) {
        this.projectId = str;
    }

    public void setPullConfigDomain(String str) {
        this.pullConfigDomain = str;
    }

    public void setServiceId(int i) {
        this.serviceId = i;
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }

    public void setSmartViewReceiverId(String str) {
        this.smartViewReceiverId = str;
    }

    public void setStartUsbServer(boolean z) {
        this.startUsbServer = z;
    }

    public void setWifiAdapter(IWifiAdapter iWifiAdapter) {
        this.wifiAdapter = iWifiAdapter;
    }

    public void setWsChannelService(Object obj) {
        this.wsChannelService = obj;
    }

    public void setaId(String str) {
        this.aId = str;
    }

    public void setAppStateListener(IAppStateListener iAppStateListener) {
        this.appStateListenerRef = new WeakReference<>(iAppStateListener);
    }

    public void setCommonDataListener(IAppCommonDataListener iAppCommonDataListener) {
        this.commonDataListenerRef = new WeakReference<>(iAppCommonDataListener);
    }

    public void setSinkDataListener(ISinkDataListener iSinkDataListener) {
        this.sinkDataListenerRef = new WeakReference<>(iSinkDataListener);
    }

    public void addBindSdkInfoListener(IBindSdkInfoListener iBindSdkInfoListener) {
        if (this.bindSdkInfoListenerRefs == null) {
            this.bindSdkInfoListenerRefs = new ArrayList();
        }
        this.bindSdkInfoListenerRefs.add(new WeakReference<>(iBindSdkInfoListener));
    }

    public void addBindSdkInfoListeners(List<IBindSdkInfoListener> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<IBindSdkInfoListener> it = list.iterator();
            while (it.hasNext()) {
                addBindSdkInfoListener(it.next());
            }
        }
    }
}
