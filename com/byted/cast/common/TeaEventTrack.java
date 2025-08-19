package com.byted.cast.common;

import O.O;
import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IAppCommonDataListener;
import com.byted.cast.common.api.IMonitor;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.ble.WifiUtils;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.sink.SinkModule;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class TeaEventTrack {
    public static String BYTECASTSDK_DEBUG_BDDLNA_BROWSE = "bytecastsdk_debug_bddlna_browse";
    public static String BYTECASTSDK_DEBUG_BDDLNA_PLAY_COMMAND = "bytecastsdk_debug_bddlna_play_command";
    public static String BYTECASTSDK_DEBUG_BDDLNA_PLAY_STASTE = "bytecastsdk_debug_bddlna_play_state";
    public static String BYTECASTSDK_INDICATOR_AUTH = "bytecastsdk_indicator_auth";
    public static String BYTECASTSDK_INDICATOR_AUTH_TIME = "bytecastsdk_indicator_auth_time";
    public static String BYTECASTSDK_INDICATOR_BDDLNA_PLAY = "bytecastsdk_indicator_bddlna_play";
    public static String BYTECASTSDK_INDICATOR_BDLE_ERROR = "bytecastsdk_indicator_bdle_error";
    public static String BYTECASTSDK_INDICATOR_BDLINK_PLAY = "bytecastsdk_indicator_bdlink_play";
    public static String BYTECASTSDK_INDICATOR_BDLINK_SEND_MESSAGE = "bytecastsdk_indicator_bdlink_send_message";
    public static String BYTECASTSDK_INDICATOR_BROWSE = "bytecastsdk_indicator_browse";
    public static String BYTECASTSDK_INDICATOR_BROWSE_PROTOCOL = "bytecastsdk_indicator_browse_protocol";
    public static String BYTECASTSDK_INDICATOR_BROWSE_TIME = "bytecastsdk_indicator_browse_time";
    public static String BYTECASTSDK_INDICATOR_CAST_TIME = "bytecastsdk_indicator_cast_time";
    public static String BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL = "bytecastsdk_indicator_connect_protocol";
    public static String BYTECASTSDK_INDICATOR_CONNECT_TIME = "bytecastsdk_indicator_connect_time";
    public static String BYTECASTSDK_INDICATOR_DRAMA = "bytecastsdk_indicator_drama";
    public static String BYTECASTSDK_INDICATOR_GET_DEVICE_INFO = "bytecastsdk_indicator_get_device_info";
    public static String BYTECASTSDK_INDICATOR_GET_MEDIA_INFO_PROTOCOL = "bytecastsdk_indicator_get_media_info_protocol";
    public static String BYTECASTSDK_INDICATOR_GRAY_CONFIG = "bytecastsdk_indicator_gray_config";
    public static String BYTECASTSDK_INDICATOR_LATENCY_TIME = "bytecastsdk_indicator_latency_time";
    public static String BYTECASTSDK_INDICATOR_LELINK_PLAY = "bytecastsdk_indicator_lelink_play";
    public static String BYTECASTSDK_INDICATOR_MDNS_DISCOVERY = "bytecastsdk_indicator_mdns_discovery";
    public static String BYTECASTSDK_INDICATOR_MDNS_GET_DEVICE_INFO = "bytecastsdk_indicator_mdns_get_device_info";
    public static String BYTECASTSDK_INDICATOR_MDNS_REGISTER = "bytecastsdk_indicator_mdns_register";
    public static String BYTECASTSDK_INDICATOR_MDNS_RESOLVE = "bytecastsdk_indicator_mdns_resolve";
    public static String BYTECASTSDK_INDICATOR_MDNS_SERVICE_FOUND = "bytecastsdk_indicator_mdns_service_found";
    public static String BYTECASTSDK_INDICATOR_MDNS_STOP_DISCOVERY = "bytecastsdk_indicator_mdns_stop_discovery";
    public static String BYTECASTSDK_INDICATOR_MDNS_UNREGISTER = "bytecastsdk_indicator_mdns_unregister";
    public static String BYTECASTSDK_INDICATOR_MINUTE_CATON = "bytecastsdk_indicator_minute_caton";
    public static String BYTECASTSDK_INDICATOR_MINUTE_CATON_TIME = "bytecastsdk_indicator_minute_caton_time";
    public static String BYTECASTSDK_INDICATOR_NETWORK = "bytecastsdk_indicator_network";
    public static String BYTECASTSDK_INDICATOR_PLAY_PROTOCOL = "bytecastsdk_indicator_play_protocol";
    public static String BYTECASTSDK_INDICATOR_PLAY_TIME = "bytecastsdk_indicator_play_time";
    public static String BYTECASTSDK_INDICATOR_PRIVATE_ERROR = "bytecastsdk_indicator_private_error";
    public static String BYTECASTSDK_INDICATOR_PRIVATE_RECEIVE = "bytecastsdk_indicator_private_receive";
    public static String BYTECASTSDK_INDICATOR_PRIVATE_SEND = "bytecastsdk_indicator_private_send";
    public static String BYTECASTSDK_INDICATOR_PUSH_TIME = "bytecastsdk_indicator_push_time";
    public static String BYTECASTSDK_INDICATOR_RECEIVER_CAST = "bytecastsdk_indicator_receiver_cast";
    public static String BYTECASTSDK_INDICATOR_RECEIVER_PLAY = "bytecastsdk_indicator_receiver_play";
    public static String BYTECASTSDK_INDICATOR_RECEIVER_PREEMPT = "bytecastsdk_indicator_receiver_preempt";
    public static String BYTECASTSDK_INDICATOR_RECEIVER_PUSH = "bytecastsdk_indicator_receiver_push";
    public static String BYTECASTSDK_INDICATOR_RECEIVER_SET_PREEMPT_MODE = "bytecastsdk_indicator_receiver_set_preempt_mode";
    public static String BYTECASTSDK_INDICATOR_SERVICE_RESTART = "bytecastsdk_indicator_service_restart";
    public static String BYTECASTSDK_INDICATOR_START_SERVER = "bytecastsdk_indicator_start_server";
    public static String BYTECASTSDK_INDICATOR_START_SERVER_ERROR = "bytecastsdk_indicator_start_server_error";
    public static String BYTECASTSDK_INDICATOR_TROUBLESHOOTING = "bytecastsdk_indicator_troubleshooting";
    public static volatile TeaEventTrack sInstance;
    public IAppCommonDataListener appCommonDataListener;
    public AppLogWrapper appLogWrapper;
    public final ContextManager.CastContext mCastContext;
    public DeviceTrackInfo mDeviceTrackInfo;
    public final CastLogger mLogger;
    public String mSourceDeviceTrackInfoListStr;
    public String projectId = "";
    public Boolean isSource = Boolean.TRUE;
    public String sessionID = "";
    public String browseId = "";
    public String connectId = "";
    public String castUrl = "";
    public String castProtocol = "";

    public static class DeviceTrackInfo {
        public String deviceBrand;
        public String deviceModel;
        public String deviceName;
        public String did;
        public String os;
        public String userId;
    }

    private boolean checkAppLogWrapperInitialized() {
        if (this.appLogWrapper == null) {
            synchronized (AppLogWrapper.class) {
                if (this.appLogWrapper == null) {
                    this.appLogWrapper = ContextManager.getAppLogWrapper(this.mCastContext);
                }
            }
        }
        if (this.appLogWrapper != null) {
            return true;
        }
        return false;
    }

    public static TeaEventTrack getInstance() {
        if (sInstance == null) {
            synchronized (TeaEventTrack.class) {
                if (sInstance == null) {
                    sInstance = new TeaEventTrack(null);
                }
            }
        }
        return sInstance;
    }

    public void setAppCommonDataListener(IAppCommonDataListener iAppCommonDataListener) {
        this.appCommonDataListener = iAppCommonDataListener;
    }

    public void setDeviceTrackInfo(DeviceTrackInfo deviceTrackInfo) {
        this.mDeviceTrackInfo = deviceTrackInfo;
    }

    public void setSourceDeviceTrackInfoListStr(String str) {
        this.mSourceDeviceTrackInfoListStr = str;
    }

    public static TeaEventTrack createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new TeaEventTrack(castContext);
    }

    public TeaEventTrack(ContextManager.CastContext castContext) {
        this.mLogger = ContextManager.getLogger(castContext);
        this.mCastContext = castContext;
    }

    public void trackMdnsServiceFound(String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("type", str);
        trackSourceEvent(BYTECASTSDK_INDICATOR_MDNS_SERVICE_FOUND, map);
    }

    public void trackSourceBDLinkPlayTrace(String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("node", str);
        trackSourceEvent("bytecastsdk_trace_bdlink_play", map);
    }

    public void initSessionID(String str) {
        Config initConfig = ContextManager.getConfigManager(this.mCastContext).getInitConfig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(initConfig.getDeviceId());
        sb.append(initConfig.getAppId());
        sb.append(System.currentTimeMillis());
        this.sessionID = MD5.hexdigest(StringBuilderCache.release(sb));
        this.projectId = str;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setSessionID :");
        sb2.append(this.sessionID);
        sb2.append(" projectId: ");
        sb2.append(this.projectId);
        castLogger.d("TeaEventTrack", StringBuilderCache.release(sb2));
    }

    private void fillSinkGeneralField(JSONObject jSONObject) throws JSONException {
        String licenseParam;
        String licenseParam2;
        String licenseParam3;
        Object obj;
        String localProtocols;
        Object obj2;
        String str;
        String str2;
        Map<String, Object> data;
        ICastAuth authManager = ContextManager.getAuthManager(this.mCastContext);
        Config initConfig = ContextManager.getConfigManager(this.mCastContext).getInitConfig();
        try {
            IAppCommonDataListener iAppCommonDataListener = this.appCommonDataListener;
            if (iAppCommonDataListener != null && (data = iAppCommonDataListener.getData()) != null) {
                for (Map.Entry<String, Object> entry : data.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("bct_session_id", this.sessionID);
            String str3 = "";
            if (authManager.getLicenseParam("license_id") == null) {
                licenseParam = "";
            } else {
                licenseParam = authManager.getLicenseParam("license_id");
            }
            jSONObject.put("license_id", licenseParam);
            if (authManager.getLicenseParam("business_id") == null) {
                licenseParam2 = "";
            } else {
                licenseParam2 = authManager.getLicenseParam("business_id");
            }
            jSONObject.put("business_id", licenseParam2);
            if (authManager.getLicenseParam("license_appid") == null) {
                licenseParam3 = "";
            } else {
                licenseParam3 = authManager.getLicenseParam("license_appid");
            }
            jSONObject.put("license_appid", licenseParam3);
            jSONObject.put("project_id", this.projectId);
            jSONObject.put("role", "sink");
            jSONObject.put("bct_sdk_version", "6.72.0.17");
            boolean zIsByteUserToB = PreferenceUtils.isByteUserToB();
            String str4 = ProfileManager.VERSION;
            if (!zIsByteUserToB) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_user_tob", obj);
            jSONObject.put("params_for_bytecast", "bytecastsdk");
            if (TextUtils.isEmpty(jSONObject.optString("browse_id"))) {
                if (TextUtils.isEmpty(this.browseId)) {
                    str2 = "";
                } else {
                    str2 = this.browseId;
                }
                jSONObject.put("browse_id", str2);
            }
            if (TextUtils.isEmpty(jSONObject.optString("cast_url"))) {
                if (TextUtils.isEmpty(this.castUrl)) {
                    str = "";
                } else {
                    str = this.castUrl;
                }
                jSONObject.put("cast_url", str);
            }
            if (TextUtils.isEmpty(jSONObject.optString("connect_id"))) {
                jSONObject.put("connect_id", this.connectId);
            }
            if (TextUtils.isEmpty(jSONObject.optString("cast_protocol"))) {
                jSONObject.put("cast_protocol", this.castProtocol);
            }
            String strOptString = jSONObject.optString("cast_protocol");
            Locale locale = Locale.ROOT;
            jSONObject.put("cast_protocol", strOptString.toLowerCase(locale));
            if (!TextUtils.isEmpty(jSONObject.optString("protocol"))) {
                jSONObject.put("protocol", jSONObject.optString("protocol").toLowerCase(locale));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(System.currentTimeMillis());
            jSONObject.put("bct_time_stamp", StringBuilderCache.release(sb));
            if (initConfig.getLocalProtocols() == null) {
                localProtocols = "";
            } else {
                localProtocols = initConfig.getLocalProtocols();
            }
            jSONObject.put("protocols_priority", localProtocols);
            jSONObject.put(com.xiaomi.mipush.sdk.Constants.PACKAGE_NAME, Constants.sAppContext.getPackageName());
            jSONObject.put("sink_ssdp_server", String.valueOf(DLNAOptionUtils.isEnableSinkSsdpServer(this.mCastContext)));
            jSONObject.put("sink_ssdp_broadcast", String.valueOf(DLNAOptionUtils.isEnableSinkBDLinkSSDPBroadcast(null)));
            jSONObject.put("enable_dlna_customized_service", String.valueOf(DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.mCastContext)));
            jSONObject.put("enable_dlna_low_performance_mode", String.valueOf(DLNAOptionUtils.isOpenDlnaLowPerformanceMode()));
            jSONObject.put("net_type", NetworkUtil.getCurrentNetworkType(Constants.sAppContext).toString());
            if (!NetworkUtil.isWifiProxy()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject.put("net_proxy_status", obj2);
            if (!NetworkUtil.isVpnInUse()) {
                str4 = "0";
            }
            jSONObject.put("net_vpn_status", str4);
            jSONObject.put("net_wifi_bandwidth", NetworkUtil.getWifiBandWidth());
            jSONObject.put("net_wifi_rtt", NetworkUtil.getWifiRTT());
            jSONObject.put("net_wifi_loss_rate", NetworkUtil.getWifiLossRate());
            if (!TextUtils.isEmpty(this.mSourceDeviceTrackInfoListStr)) {
                str3 = this.mSourceDeviceTrackInfoListStr;
            }
            jSONObject.put("source_device_info_list", str3);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private void fillSourceGeneralField(JSONObject jSONObject) throws JSONException {
        String licenseParam;
        String licenseParam2;
        String licenseParam3;
        Object obj;
        String localProtocols;
        boolean z;
        Object obj2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Map<String, Object> data;
        Config initConfig = ContextManager.getConfigManager(this.mCastContext).getInitConfig();
        ICastAuth authManager = ContextManager.getAuthManager(this.mCastContext);
        try {
            IAppCommonDataListener iAppCommonDataListener = this.appCommonDataListener;
            if (iAppCommonDataListener != null && (data = iAppCommonDataListener.getData()) != null) {
                for (Map.Entry<String, Object> entry : data.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("bct_session_id", this.sessionID);
            String str6 = "";
            if (authManager.getLicenseParam("license_id") == null) {
                licenseParam = "";
            } else {
                licenseParam = authManager.getLicenseParam("license_id");
            }
            jSONObject.put("license_id", licenseParam);
            if (authManager.getLicenseParam("business_id") == null) {
                licenseParam2 = "";
            } else {
                licenseParam2 = authManager.getLicenseParam("business_id");
            }
            jSONObject.put("business_id", licenseParam2);
            if (authManager.getLicenseParam("license_appid") == null) {
                licenseParam3 = "";
            } else {
                licenseParam3 = authManager.getLicenseParam("license_appid");
            }
            jSONObject.put("license_appid", licenseParam3);
            jSONObject.put("project_id", this.projectId);
            jSONObject.put("role", "source");
            jSONObject.put("bct_sdk_version", "6.72.0.17");
            boolean zIsByteUserToB = PreferenceUtils.isByteUserToB();
            String str7 = ProfileManager.VERSION;
            if (!zIsByteUserToB) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_user_tob", obj);
            jSONObject.put("params_for_bytecast", "bytecastsdk");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(System.currentTimeMillis());
            jSONObject.put("bct_time_stamp", StringBuilderCache.release(sb));
            if (initConfig.getLocalProtocols() == null) {
                localProtocols = "";
            } else {
                localProtocols = initConfig.getLocalProtocols();
            }
            jSONObject.put("protocols_priority", localProtocols);
            jSONObject.put("browse_id", this.browseId);
            jSONObject.put(com.xiaomi.mipush.sdk.Constants.PACKAGE_NAME, Constants.sAppContext.getPackageName());
            if (TextUtils.isEmpty(jSONObject.optString("cast_url"))) {
                jSONObject.put("cast_url", this.castUrl);
            }
            if (TextUtils.isEmpty(jSONObject.optString("connect_id"))) {
                jSONObject.put("connect_id", this.connectId);
            }
            if (TextUtils.isEmpty(jSONObject.optString("cast_protocol"))) {
                jSONObject.put("cast_protocol", this.castProtocol);
            }
            String strOptString = jSONObject.optString("cast_protocol");
            Locale locale = Locale.ROOT;
            jSONObject.put("cast_protocol", strOptString.toLowerCase(locale));
            ContextManager.CastContext castContext = this.mCastContext;
            if (castContext != null && castContext.isBleBrowse()) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("ble_browse", String.valueOf(z));
            jSONObject.put("ble_publish", String.valueOf(WifiUtils.isBlePublish()));
            jSONObject.put("enable_cache", String.valueOf(DLNAOptionUtils.isEnableCache(this.mCastContext)));
            jSONObject.put("enable_search", String.valueOf(DLNAOptionUtils.isEnableDlnaSearch(this.mCastContext)));
            jSONObject.put("enable_broadcast", String.valueOf(DLNAOptionUtils.isEnableBroadcastSearch(this.mCastContext)));
            jSONObject.put("enable_device_offline", String.valueOf(DLNAOptionUtils.isEnableDeviceOffline(this.mCastContext)));
            jSONObject.put("dlna_offline_interval", String.valueOf(DLNAOptionUtils.getDlnaOfflineInterval(this.mCastContext)));
            jSONObject.put("bdlink_offline_interval", String.valueOf(DLNAOptionUtils.getBdlinkDeviceOfflineDetectInterval(this.mCastContext)));
            jSONObject.put("bdlink_enable_quick_query", String.valueOf(DLNAOptionUtils.isEnableBdlinkQuickQuery(this.mCastContext)));
            jSONObject.put("bdlink_enable_disk_cache", String.valueOf(DLNAOptionUtils.isEnableBdlinkDiskCache(this.mCastContext)));
            jSONObject.put("ssdp_search", String.valueOf(DLNAOptionUtils.isEnableSsdpSearch(this.mCastContext)));
            jSONObject.put("ssdp_cycle_search", String.valueOf(DLNAOptionUtils.isEnableSsdpCycleSearch(this.mCastContext)));
            jSONObject.put("source_ssdp_broadcast", String.valueOf(DLNAOptionUtils.isEnableSourceBDLinkSSDPBroadcast(this.mCastContext)));
            jSONObject.put("enable_dlna_customized_service", String.valueOf(DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext)));
            jSONObject.put("net_type", NetworkUtil.getCurrentNetworkType(Constants.sAppContext).toString());
            if (!NetworkUtil.isWifiProxy()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            jSONObject.put("net_proxy_status", obj2);
            if (!NetworkUtil.isVpnInUse()) {
                str7 = "0";
            }
            jSONObject.put("net_vpn_status", str7);
            jSONObject.put("net_wifi_bandwidth", NetworkUtil.getWifiBandWidth());
            jSONObject.put("net_wifi_rtt", NetworkUtil.getWifiRTT());
            jSONObject.put("net_wifi_loss_rate", NetworkUtil.getWifiLossRate());
            if (!TextUtils.isEmpty(jSONObject.optString("protocol"))) {
                jSONObject.put("protocol", jSONObject.optString("protocol").toLowerCase(locale));
            }
            DeviceTrackInfo deviceTrackInfo = this.mDeviceTrackInfo;
            if (deviceTrackInfo == null) {
                str = "";
            } else {
                str = deviceTrackInfo.did;
            }
            jSONObject.put("sink_did", str);
            DeviceTrackInfo deviceTrackInfo2 = this.mDeviceTrackInfo;
            if (deviceTrackInfo2 == null) {
                str2 = "";
            } else {
                str2 = deviceTrackInfo2.userId;
            }
            jSONObject.put("sink_user_id", str2);
            DeviceTrackInfo deviceTrackInfo3 = this.mDeviceTrackInfo;
            if (deviceTrackInfo3 == null) {
                str3 = "";
            } else {
                str3 = deviceTrackInfo3.os;
            }
            jSONObject.put("sink_os", str3);
            DeviceTrackInfo deviceTrackInfo4 = this.mDeviceTrackInfo;
            if (deviceTrackInfo4 == null) {
                str4 = "";
            } else {
                str4 = deviceTrackInfo4.deviceModel;
            }
            jSONObject.put("sink_device_model", str4);
            DeviceTrackInfo deviceTrackInfo5 = this.mDeviceTrackInfo;
            if (deviceTrackInfo5 == null) {
                str5 = "";
            } else {
                str5 = deviceTrackInfo5.deviceBrand;
            }
            jSONObject.put("sink_device_brand", str5);
            DeviceTrackInfo deviceTrackInfo6 = this.mDeviceTrackInfo;
            if (deviceTrackInfo6 != null) {
                str6 = deviceTrackInfo6.deviceName;
            }
            jSONObject.put("sink_device_name", str6);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void trackSinkEvent(String str, JSONObject jSONObject) throws JSONException {
        fillSinkGeneralField(jSONObject);
        notifyEvent(str, jSONObject);
    }

    public void trackSourceEvent(String str, JSONObject jSONObject) throws JSONException {
        fillSourceGeneralField(jSONObject);
        notifyEvent(str, jSONObject);
    }

    public void trackSourceGetDeviceInfoEvent(String str, Map<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("state", str);
        if (map != null) {
            map2.putAll(map);
        }
        trackSourceEvent(BYTECASTSDK_INDICATOR_GET_DEVICE_INFO, map2);
    }

    public void trackDlnaBrowse(String str, HashMap<String, String> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put("state", str);
        map2.put("browse_protocol", "");
        if (map != null) {
            map2.putAll(map);
        }
        trackSourceEvent(BYTECASTSDK_DEBUG_BDDLNA_BROWSE, map2);
    }

    public void trackSinkReceiverCast(Boolean bool, int i) throws JSONException {
        HashMap map = new HashMap();
        if (bool.booleanValue()) {
            map.put("cast_type", "push");
        } else {
            map.put("cast_type", "mirror");
        }
        map.put("cast_protocol", SinkModule.getProtocolNameByID(i).toLowerCase(Locale.ROOT));
        trackSinkEvent(BYTECASTSDK_INDICATOR_RECEIVER_CAST, map);
    }

    public void trackSinkReceiverPlay(int i, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("cast_protocol", SinkModule.getProtocolNameByID(i).toLowerCase(Locale.ROOT));
        map.put("state", str);
        trackSinkEvent(BYTECASTSDK_INDICATOR_RECEIVER_PLAY, map);
    }

    public void trackSinkReceiverPreempt(String str, String str2) throws JSONException {
        String lowerCase;
        HashMap map = new HashMap();
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
        } else {
            lowerCase = "";
        }
        map.put("cast_protocol", lowerCase);
        map.put("state", str2);
        trackSinkEvent(BYTECASTSDK_INDICATOR_RECEIVER_PREEMPT, map);
    }

    public void trackSinkReceiverPreemptConfig(int i, int i2) throws JSONException {
        HashMap map = new HashMap();
        map.put("preempt_mode", String.valueOf(i));
        map.put("cast_max_num", String.valueOf(i2));
        trackSinkEvent(BYTECASTSDK_INDICATOR_RECEIVER_SET_PREEMPT_MODE, map);
    }

    public void trackSinkReceiverPush(String str, String str2) throws JSONException {
        HashMap map = new HashMap();
        map.put("cast_protocol", str.toLowerCase(Locale.ROOT));
        map.put("connect_id", str2);
        trackSinkEvent(BYTECASTSDK_INDICATOR_RECEIVER_PUSH, map);
    }

    private void notifyEvent(String str, JSONObject jSONObject) {
        boolean z;
        if (PreferenceUtils.isByteUserToB()) {
            if (checkAppLogWrapperInitialized()) {
                this.appLogWrapper.onEventV3(str, jSONObject);
                return;
            }
            return;
        }
        IMonitor monitor = ContextManager.getConfigManager(this.mCastContext).getInitConfig().getMonitor();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeaEventTrack -> iMonitor is null: ");
        if (monitor == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        castLogger.d("TeaEventTrack", StringBuilderCache.release(sb));
        if (monitor != null) {
            monitor.onAppLogEvent(str, jSONObject);
        }
    }

    public final void trackSinkEvent(String str, Map<String, String>... mapArr) throws JSONException {
        if (mapArr == null) {
            this.mLogger.e("TeaEventTrack", "trackSinkEvent ->  params is null");
            return;
        }
        HashMap map = new HashMap();
        for (Map<String, String> map2 : mapArr) {
            if (map2 != null) {
                map.putAll(map2);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            trackSinkEvent(str, jSONObject);
        } catch (Exception e) {
            this.mLogger.e("TeaEventTrack", O.C("trackSinkEvent -> ", e.getMessage()));
        }
    }

    public final void trackSourceEvent(String str, Map<String, String>... mapArr) throws JSONException {
        if (mapArr == null) {
            this.mLogger.e("TeaEventTrack", "trackSourceEvent ->  params is null");
            return;
        }
        HashMap map = new HashMap();
        for (Map<String, String> map2 : mapArr) {
            if (map2 != null) {
                map.putAll(map2);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            trackSourceEvent(str, jSONObject);
        } catch (Exception e) {
            this.mLogger.e("TeaEventTrack", O.C("trackSourceEvent -> ", e.getMessage()));
        }
    }

    private void addParametersToJSON(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 == null) {
            str2 = "";
        }
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void trackSinkStartServer(String str, String str2, Long l) throws JSONException {
        HashMap map = new HashMap();
        map.put("cast_protocol", str.toLowerCase(Locale.ROOT));
        map.put("state", str2);
        if (l != null) {
            map.put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        trackSinkEvent(BYTECASTSDK_INDICATOR_START_SERVER, map);
    }

    public void trackSourceMirrorEvent(String str, String str2, Long l) throws JSONException {
        HashMap map = new HashMap();
        map.put("cast_protocol", str.toLowerCase(Locale.ROOT));
        map.put("state", str2);
        if (l != null) {
            map.put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        trackSourceEvent(BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, map);
    }

    public void trackGrayConfigEvent(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configName :");
        sb.append(str2);
        sb.append(",content:");
        sb.append(str3);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, StringBuilderCache.release(sb));
        addParametersToJSON(jSONObject, "state", str);
        try {
            if (this.isSource.booleanValue()) {
                trackSourceEvent(BYTECASTSDK_INDICATOR_GRAY_CONFIG, jSONObject);
            } else {
                trackSinkEvent(BYTECASTSDK_INDICATOR_GRAY_CONFIG, jSONObject);
            }
        } catch (RuntimeException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trackGrayConfigEvent -> ");
            sb2.append(e.getMessage());
            castLogger.e("TeaEventTrack", StringBuilderCache.release(sb2));
        }
    }

    public void trackMdnsDiscovery(String str, String str2, String str3, String str4) throws JSONException {
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("err_code", str3);
        map.put("err_msg", str4);
        map.put("type", str2);
        trackSourceEvent(BYTECASTSDK_INDICATOR_MDNS_DISCOVERY, map);
    }

    public void trackMdnsRegisterEvent(String str, String str2, String str3, String str4) throws JSONException {
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("err_code", str3);
        map.put("err_msg", str4);
        map.put("type", str2);
        trackSinkEvent(BYTECASTSDK_INDICATOR_MDNS_REGISTER, map);
    }

    public void trackMdnsStopDiscovery(String str, String str2, String str3, String str4) throws JSONException {
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("err_code", str3);
        map.put("err_msg", str4);
        map.put("type", str2);
        trackSourceEvent(BYTECASTSDK_INDICATOR_MDNS_STOP_DISCOVERY, map);
    }

    public void trackMdnsUnregisterEvent(String str, String str2, String str3, String str4) throws JSONException {
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("err_code", str3);
        map.put("err_msg", str4);
        map.put("type", str2);
        trackSinkEvent(BYTECASTSDK_INDICATOR_MDNS_UNREGISTER, map);
    }

    public void trackCastCryptoEvent(String str, String str2, String str3, int i, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        addParametersToJSON(jSONObject, "state", str2);
        if (TextUtils.equals(str2, "failure")) {
            addParametersToJSON(jSONObject, "err_code", String.valueOf(i));
            addParametersToJSON(jSONObject, "err_msg", str4);
        }
        if (this.isSource.booleanValue()) {
            trackSourceEvent(str, jSONObject);
        } else {
            trackSinkEvent(str, jSONObject);
        }
    }

    public void trackMdnsResolve(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("err_code", str3);
        map.put("err_msg", str4);
        map.put("type", str2);
        map.put("mdns_is_retry", String.valueOf(z));
        trackSourceEvent(BYTECASTSDK_INDICATOR_MDNS_RESOLVE, map);
    }

    public void trackBDLinkSourceSendMessageEvent(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "message", str3);
        addParametersToJSON(jSONObject, "state", str);
        addParametersToJSON(jSONObject, "err_msg", str5);
        addParametersToJSON(jSONObject, "err_code", str4);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        try {
            trackSourceEvent(BYTECASTSDK_INDICATOR_BDLINK_SEND_MESSAGE, jSONObject);
        } catch (RuntimeException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trackBDLinkSourceSendMessageEvent -> ");
            sb.append(e.getMessage());
            castLogger.e("TeaEventTrack", StringBuilderCache.release(sb));
        }
    }

    public void trackMdnsGetDeviceInfo(String str, boolean z, long j, boolean z2, boolean z3, boolean z4) throws JSONException {
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("is_same_ip", String.valueOf(z));
        map.put("rtt", String.valueOf(j));
        map.put("is_use_attr_ip", String.valueOf(z2));
        map.put("is_use_ipv6", String.valueOf(z3));
        map.put("is_enable_ipv6", String.valueOf(z4));
        trackSourceEvent(BYTECASTSDK_INDICATOR_MDNS_GET_DEVICE_INFO, map);
    }
}
