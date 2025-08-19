package com.byted.cast.common;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IAppCommonDataListener;
import com.byted.cast.common.api.IMonitor;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.ble.WifiUtils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CastMonitor {
    public static String WifiP2PType = "";
    public static volatile Boolean isMonitorExist;
    public static volatile CastMonitor sInst;
    public IAppCommonDataListener appCommonDataListener;
    public Context context;
    public String deviceId;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public String protocols;
    public String HOST_AID = "1013";
    public String sessionID = "";
    public String appKey = "";
    public String projectId = "";
    public String role = "";
    public String sourceConnectID = "";
    public String browseId = "";
    public String castId = "";
    public String clientId = "";
    public final Map<String, Integer> mapAirplayTag = new HashMap<String, Integer>() { // from class: com.byted.cast.common.CastMonitor.2
        {
            put("AirPlay_Server_AuthSDK", 65537);
            put("AirPlay_Server_AuthElapsed", 65537);
            put("AirPlay_Server_Url_Succ", 65537);
            put("AirPlay_Server_Url_Elapsed", 65537);
            put("AirPlay_Server_Url_Play", 65537);
            put("AirPlay_Server_Url_Stop", 65537);
            put("AirPlay_Server_Cast_Succ", 65537);
            put("AirPlay_Server_Mirror_FPS", 65537);
            put("AirPlay_Server_Mirror_BitRate", 65537);
            put("AirPlay_Server_Mirror_Width", 65537);
            put("AirPlay_Server_Mirror_Height", 65537);
            put("AirPlay_Server_Mirror_CatonCnt", 65537);
            put("AirPlay_Server_Mirror_CatonDur", 65537);
            put("AirPlay_Server_Audio_SR", 65537);
            put("AirPlay_Server_Audio_VolInit", 65537);
            put("AirPlay_Server_Audio_VolCur", 65537);
            put("AirPlay_Server_Audio_BitRate", 65537);
            put("AirPlay_Server_Audio_CatonCnt", 65537);
            put("AirPlay_Server_Audio_CatonDur", 65537);
            put("Airplay_Server_Start", 65537);
            put("Airplay_Server_Stop", 65537);
            put("Raop_Rtp_Mirror_Thread_Time_Send", 65539);
            put("Raop_Rtp_Mirror_Thread_Time_Receive", 65539);
            put("Decode_Time", 65539);
            put("Airplay_On_Audio_Stream_Data", 65539);
        }
    };
    public JSONObject categoryAirLogMonitor = null;
    public int num = 0;
    public SourceMonitorUtils mSourceMonitor = new SourceMonitorUtils(this);

    public void setSessionID(String str) {
    }

    public String getSessionID() {
        return this.sessionID;
    }

    public SourceMonitorUtils getSourceMonitor() {
        return this.mSourceMonitor;
    }

    private CastMonitor getInst() {
        if (sInst == null) {
            if (!Constants.isDebugMode) {
                this.mLogger.e("Monitor", "Please use getInst with args method first.");
            } else {
                throw new IllegalArgumentException("Please use getInst with args method first.");
            }
        }
        return sInst;
    }

    public static CastMonitor getInstance() {
        if (sInst == null) {
            synchronized (CastMonitor.class) {
                if (sInst == null) {
                    sInst = new CastMonitor(null);
                }
            }
        }
        return sInst;
    }

    private void endAirLog() throws JSONException {
        if (isMonitorUtilsExist() && this.categoryAirLogMonitor != null) {
            JSONObject jSONObject = new JSONObject();
            addParametersToJSON(jSONObject, "session_id", this.sessionID);
            SDKMonitorUtils.getInstance("1014").monitorEvent("AirPlayMonitor", this.categoryAirLogMonitor, null, jSONObject);
            this.categoryAirLogMonitor = null;
        }
    }

    public static boolean isMonitorUtilsExist() {
        if (isMonitorExist == null) {
            synchronized (CastMonitor.class) {
                if (isMonitorExist == null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils");
                        isMonitorExist = Boolean.TRUE;
                    } catch (Throwable unused) {
                        Logger.w("Monitor", "no sdk monitor class found");
                        isMonitorExist = Boolean.FALSE;
                    }
                }
            }
        }
        if (isMonitorExist == Boolean.TRUE) {
            return true;
        }
        return false;
    }

    private void initSdkMonitor() throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("device id:");
        sb.append(this.deviceId);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
        addParametersToJSON(jSONObject, "device_id", this.deviceId);
        addParametersToJSON(jSONObject, "host_aid", this.HOST_AID);
        addParametersToJSON(jSONObject, "sdk_version", "6.72.0.17");
        addParametersToJSON(jSONObject, "channel", Utils.getAppName(this.context));
        addParametersToJSON(jSONObject, com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_APP_VERSION, Utils.getAppVersionName(this.context));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        SDKMonitorUtils.setConfigUrl("1014", UrlUtils.getDefaultMonitorConfigUrl());
        SDKMonitorUtils.setDefaultReportUrl("1014", UrlUtils.getDefaultMonitorReportUrl());
        SDKMonitorUtils.initMonitor(this.context.getApplicationContext(), "1014", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.byted.cast.common.CastMonitor.1
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return "";
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                HashMap map = new HashMap();
                map.put("host_aid", CastMonitor.this.HOST_AID);
                UrlUtils.setMapParams(map);
                return map;
            }
        });
    }

    public void setAppCommonDataListener(IAppCommonDataListener iAppCommonDataListener) {
        this.appCommonDataListener = iAppCommonDataListener;
    }

    public void setProtocols(String str) {
        this.protocols = str;
    }

    public static CastMonitor createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new CastMonitor(castContext);
    }

    public void sendEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "event", str);
        sendByteCastSinkEvent("BDDLNA_Send_Event", jSONObject, (String) null, (String) null);
    }

    public void sentByteCastSetDeviceNameEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "deviceName", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("ByteCast_Set_Device_Name", jSONObject, null);
    }

    public CastMonitor(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    public void sentBDCloudSinkRegisterListEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "bdCloudServiceInfos", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Get_Register_List", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDCloudSinkRegisterListEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSinkReceiveMessageEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "message", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Receive_Message", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSinkReceiveMessageEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSinkRegisterListEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "bdLinkServiceInfos", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Get_Register_List", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSinkRegisterListEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSourceReceiveMessageEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "message", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Receive_Message", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSourceReceiveMessageEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentByteCastGetDeviceInfoEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "deviceInfo", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("ByteCast_Get_Device_Info", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentByteCastGetDeviceInfoEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentByteCastSinkGetDeviceInfoEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "deviceInfo", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("ByteCast_Get_Device_Info", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentByteCastSinkGetDeviceInfoEvent: ");
        sb.append(str);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    private String getProtocolByEventName(String str) {
        String str2 = "BDDLNA";
        if (!str.contains("BDDLNA") && !str.contains("bddlna")) {
            str2 = "BDLink";
            if (!str.contains("BDLink") && !str.contains("bdlink")) {
                str2 = "ByteLink";
                if (!str.contains("ByteLink") && !str.contains("bytelink")) {
                    str2 = "AirPlay";
                    if (!str.contains("AirPlay") && !str.contains("airplay")) {
                        str2 = "CastProxy";
                        if (!str.contains("CastProxy") && !str.contains("castproxy")) {
                            str2 = "LeLink";
                            if (!str.contains("LeLink") && !str.contains("lelink")) {
                                if (!str.contains("VASTCAST") && !str.contains("v-cast")) {
                                    if (str.contains("BDCloud") || str.contains("bdcloud")) {
                                        return "bdcloud";
                                    }
                                    if (str.contains("USB")) {
                                        return "wired_android";
                                    }
                                    return "ByteCast";
                                }
                                return "VastCast";
                            }
                        }
                    }
                }
            }
        }
        return str2;
    }

    public void sendGrayConfigRequestEvent(String str) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject2, "config_name", str);
        addParametersToJSON(jSONObject2, "role", this.role);
        addParametersToJSON(jSONObject2, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "app_key", this.appKey);
        addParametersToJSON(jSONObject, "project_id", this.projectId);
        addParametersToJSON(jSONObject, "session_id", this.sessionID);
        addParametersToJSON(jSONObject, "connect_id", (String) null);
        addParametersToJSON(jSONObject, "cast_id", this.castId);
        addParametersToJSON(jSONObject, "client_id", this.clientId);
        addParametersToJSON(jSONObject, "cast_info", (String) null);
        addParametersToJSON(jSONObject, "player_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject);
        SDKMonitorUtils.getInstance("1014").monitorEvent("bytecast_gray_config_request", jSONObject2, null, jSONObject);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGrayConfigEvent:");
        sb.append("bytecast_gray_config_request");
        sb.append(", role:");
        sb.append(this.role);
        sb.append(", configName:");
        sb.append(str);
        sb.append(", data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    private String addAppCommonDataToJSON(JSONObject jSONObject) throws JSONException {
        boolean z;
        String strValueOf;
        String str;
        String strValueOf2 = String.valueOf(ContextManager.getNsdHelper(this.mCastContext).isEnableDnssd());
        String strValueOf3 = String.valueOf(ContextManager.getNsdHelper(this.mCastContext).isEnableJmdns());
        ContextManager.CastContext castContext = this.mCastContext;
        if (castContext != null && castContext.isBleBrowse()) {
            z = true;
        } else {
            z = false;
        }
        String strValueOf4 = String.valueOf(z);
        String strValueOf5 = String.valueOf(WifiUtils.isBlePublish());
        String strValueOf6 = String.valueOf(DLNAOptionUtils.isEnableCache(this.mCastContext));
        String strValueOf7 = String.valueOf(DLNAOptionUtils.isEnableDlnaSearch(this.mCastContext));
        String strValueOf8 = String.valueOf(DLNAOptionUtils.isEnableBroadcastSearch(this.mCastContext));
        String strValueOf9 = String.valueOf(DLNAOptionUtils.isEnableDeviceOffline(this.mCastContext));
        String strValueOf10 = String.valueOf(DLNAOptionUtils.getDlnaOfflineInterval(this.mCastContext));
        String strValueOf11 = String.valueOf(DLNAOptionUtils.getBdlinkDeviceOfflineDetectInterval(this.mCastContext));
        String strValueOf12 = String.valueOf(DLNAOptionUtils.isEnableBdlinkQuickQuery(this.mCastContext));
        ICastAuth authManager = ContextManager.getAuthManager(this.mCastContext);
        String licenseParam = authManager.getLicenseParam("license_id");
        String licenseParam2 = authManager.getLicenseParam("business_id");
        String licenseParam3 = authManager.getLicenseParam("license_appid");
        String licenseParam4 = authManager.getLicenseParam("channel_id");
        String strValueOf13 = String.valueOf(DLNAOptionUtils.isEnableBdlinkDiskCache(this.mCastContext));
        String strValueOf14 = String.valueOf(DLNAOptionUtils.isEnableSsdpSearch(this.mCastContext));
        String strValueOf15 = String.valueOf(DLNAOptionUtils.isEnableSsdpCycleSearch(this.mCastContext));
        String strValueOf16 = String.valueOf(DLNAOptionUtils.isEnableSinkSsdpServer(this.mCastContext));
        String strValueOf17 = String.valueOf(DLNAOptionUtils.isEnableSinkBDLinkSSDPBroadcast(null));
        String strValueOf18 = String.valueOf(DLNAOptionUtils.isEnableSourceBDLinkSSDPBroadcast(this.mCastContext));
        if (!TextUtils.equals(this.role, "source") && !TextUtils.equals(this.role, "default")) {
            strValueOf = String.valueOf(DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.mCastContext));
        } else {
            strValueOf = String.valueOf(DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext));
        }
        String strValueOf19 = String.valueOf(DLNAOptionUtils.isOpenDlnaLowPerformanceMode());
        addParametersToJSON(jSONObject, "browse_id", this.browseId);
        addParametersToJSON(jSONObject, "enable_cache", strValueOf6);
        addParametersToJSON(jSONObject, "enable_search", strValueOf7);
        addParametersToJSON(jSONObject, "enable_broadcast", strValueOf8);
        addParametersToJSON(jSONObject, "enable_dnssd", strValueOf2);
        addParametersToJSON(jSONObject, "enable_jmdns", strValueOf3);
        addParametersToJSON(jSONObject, "protocols", this.protocols);
        addParametersToJSON(jSONObject, "ble_browse", strValueOf4);
        addParametersToJSON(jSONObject, "ble_publish", strValueOf5);
        addParametersToJSON(jSONObject, "enable_device_offline", strValueOf9);
        addParametersToJSON(jSONObject, "dlna_offline_interval", strValueOf10);
        addParametersToJSON(jSONObject, "bdlink_offline_interval", strValueOf11);
        addParametersToJSON(jSONObject, "bdlink_enable_quick_query", strValueOf12);
        addParametersToJSON(jSONObject, "wifi_p2p_cast_type", WifiP2PType);
        addParametersToJSON(jSONObject, "license_id", licenseParam);
        addParametersToJSON(jSONObject, "business_id", licenseParam2);
        addParametersToJSON(jSONObject, "license_appid", licenseParam3);
        addParametersToJSON(jSONObject, "project_id", this.projectId);
        addParametersToJSON(jSONObject, "channel_id", licenseParam4);
        addParametersToJSON(jSONObject, "bdlink_enable_disk_cache", strValueOf13);
        addParametersToJSON(jSONObject, "ssdp_search", strValueOf14);
        addParametersToJSON(jSONObject, "ssdp_cycle_search", strValueOf15);
        addParametersToJSON(jSONObject, "sink_ssdp_server", strValueOf16);
        addParametersToJSON(jSONObject, "source_ssdp_broadcast", strValueOf18);
        addParametersToJSON(jSONObject, "sink_ssdp_broadcast", strValueOf17);
        addParametersToJSON(jSONObject, "enable_dlna_customized_service", strValueOf);
        addParametersToJSON(jSONObject, "enable_dlna_low_performance_mode", strValueOf19);
        addParametersToJSON(jSONObject, "cast_did", ContextManager.getConfigManager(this.mCastContext).getInitConfig().getOriginDeviceId());
        String string = NetworkUtil.getCurrentNetworkType(Constants.sAppContext).toString();
        boolean zIsWifiProxy = NetworkUtil.isWifiProxy();
        String str2 = ProfileManager.VERSION;
        if (!zIsWifiProxy) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!NetworkUtil.isVpnInUse()) {
            str2 = "0";
        }
        String wifiBandWidth = NetworkUtil.getWifiBandWidth();
        String wifiRTT = NetworkUtil.getWifiRTT();
        String wifiLossRate = NetworkUtil.getWifiLossRate();
        addParametersToJSON(jSONObject, "net_type", string);
        addParametersToJSON(jSONObject, "net_proxy_status", str);
        addParametersToJSON(jSONObject, "net_vpn_status", str2);
        addParametersToJSON(jSONObject, "net_wifi_bandwidth", wifiBandWidth);
        addParametersToJSON(jSONObject, "net_wifi_rtt", wifiRTT);
        addParametersToJSON(jSONObject, "net_wifi_loss_rate", wifiLossRate);
        IAppCommonDataListener iAppCommonDataListener = this.appCommonDataListener;
        if (iAppCommonDataListener == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        Map<String, Object> data = iAppCommonDataListener.getData();
        if (data != null && data.size() >= 1) {
            for (String str3 : data.keySet()) {
                try {
                    addParametersToJSON(jSONObject, str3, String.valueOf(data.get(str3)));
                } catch (Exception e) {
                    this.mLogger.e("Monitor", e.toString());
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void sendSinkEvent(String str, Map<String, String> map) throws JSONException {
        sendSinkEvent(str, map, null);
    }

    public void sentBDLinkRegisterEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Register", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkRegisterEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkRegisterSuccessEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Register_Success", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkRegisterSuccessEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSinkSendMessageEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Send_Message", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSinkSendMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSinkSendSuccessMessageEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Send_Message_Success", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSinkSendSuccessMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSourceSendMessageEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Send_Message", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSourceSendMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSourceSendSuccessMessageEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Send_Message_Success", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSourceSendSuccessMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkUnregisterEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Unregister", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkUnregisterEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkUnregisterSuccessEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Unregister_Success", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkUnregisterSuccessEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    private void saveAirlog(String str, String str2) throws JSONException {
        if (this.categoryAirLogMonitor == null) {
            this.categoryAirLogMonitor = new JSONObject();
        }
        Date localInstance = Date.getLocalInstance();
        this.num++;
        JSONObject jSONObject = this.categoryAirLogMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(localInstance.getDateString());
        sb.append(this.num);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(": ");
        sb2.append(str2);
        addParametersToJSON(jSONObject, strRelease, StringBuilderCache.release(sb2));
        int i = this.num;
        if ((i & 128) != 0) {
            this.num = i >> 8;
        }
    }

    public void sendByteCastAuthEvent(String str, int i) throws JSONException {
        HashMap map = new HashMap();
        map.put("init_mode", ProfileManager.VERSION);
        map.put("result", str);
        map.put("origin_from", "0");
        if (i != -1) {
            map.put("err_code", String.valueOf(i));
        }
        if (!TextUtils.equals(this.role, "source") && !TextUtils.equals(this.role, "default")) {
            sendSinkEvent("ByteCast_Auth", map);
        } else {
            sendSourceEvent("ByteCast_Auth", map, "");
        }
    }

    private String getServiceTypeByEventName(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            return str2;
        }
        if (str.contains("BDDLNA") || str.contains("bddlna") || str.contains("BDLink") || str.contains("bdlink")) {
            return "push";
        }
        if (!str.contains("ByteLink") && !str.contains("bytelink")) {
            if (str.contains("AirPlay") || str.contains("airplay")) {
                return "push|mirror";
            }
            if (str.contains("CastProxy") || str.contains("castproxy")) {
                return "proxy";
            }
            if (str.contains("LeLink") || str.contains("lelink")) {
                return "push|mirror";
            }
            if (str.contains("VASTCAST") || str.contains("v-cast")) {
                return "proxy";
            }
            if (str.contains("BDCloud") || str.contains("bdcloud")) {
                return "push";
            }
            return "ByteCast";
        }
        return "mirror";
    }

    public void sendAirLogMonitor(String str, String str2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        if (TextUtils.equals(str, "Airplay_On_Session_End")) {
            endAirLog();
        }
        if (this.mapAirplayTag.containsKey(str)) {
            if (this.mapAirplayTag.get(str).intValue() == 65537) {
                saveAirlog(str, str2);
                JSONObject jSONObject = new JSONObject();
                addParametersToJSON(jSONObject, "session_id", this.sessionID);
                addParametersToJSON(jSONObject, "cast_end", "sink");
                addParametersToJSON(jSONObject, "cast_protocol", "airplay");
                addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str2);
                addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
                addAppCommonDataToJSON(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                addParametersToJSON(jSONObject2, "session_id", this.sessionID);
                SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
                return;
            }
            if (this.mapAirplayTag.get(str).intValue() == 65539) {
                if (new Random().nextInt(100) >= 3) {
                    return;
                }
                saveAirlog(str, str2);
                return;
            } else {
                if (this.mapAirplayTag.get(str).intValue() != 65538) {
                    return;
                }
                saveAirlog(str, str2);
                return;
            }
        }
        saveAirlog(str, str2);
    }

    public void sendSinkEvent(String str, String str2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject, "role", "sink");
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", (String) null);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSinkEvent event:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str2);
        sb.append(", data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendSourceEvent(String str, String str2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject, "role", "source");
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", this.sourceConnectID);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSourceEvent event:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str2);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendToMetricEvent(String str, Map<String, String> map) throws JSONException {
        if (isMonitorUtilsExist() && map != null && map.size() >= 1) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
            addParametersToJSON(jSONObject, "role", this.role);
            addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
            addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
            addParametersToJSON(jSONObject2, "app_key", this.appKey);
            addParametersToJSON(jSONObject2, "project_id", this.projectId);
            addParametersToJSON(jSONObject2, "session_id", this.sessionID);
            addParametersToJSON(jSONObject2, "connect_id", this.sourceConnectID);
            addParametersToJSON(jSONObject2, "player_info", (String) null);
            addParametersToJSON(jSONObject2, "cast_info", (String) null);
            String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
            for (String str2 : map.keySet()) {
                try {
                    addParametersToJSON(jSONObject3, str2, String.valueOf(map.get(str2)));
                } catch (Exception e) {
                    this.mLogger.e("Monitor", e.toString());
                }
            }
            SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, jSONObject3, jSONObject2);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSourceToMetricEvent event:");
            sb.append(str);
            sb.append(",metric:");
            sb.append(jSONObject3);
            sb.append(",data:");
            sb.append(strAddAppCommonDataToJSON);
            castLogger.d("Monitor", StringBuilderCache.release(sb));
        }
    }

    public void sendCustomEvent(String str, String str2, String str3) throws JSONException {
        sendCustomEvent(str, str2, str3, null);
    }

    public void sendSourceEvent(String str, Map<String, String> map, String str2) throws JSONException {
        sendSourceEvent(str, map, null, str2);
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

    private void addParametersToJSON(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void init(Context context, String str, IMonitor iMonitor) throws JSONException {
        this.context = context;
        if (TextUtils.isEmpty(str)) {
            this.deviceId = "12345678901";
        } else {
            this.deviceId = str;
        }
        initSdkMonitor();
    }

    public void receiveAction(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "action", str);
        addParametersToJSON(jSONObject, "header", str2);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        sendByteCastSinkEvent("BDDLNA_Receive_Action", jSONObject, (String) null, (String) null);
    }

    public void receiveActionResponse(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "status_code", str);
        addParametersToJSON(jSONObject, "header", str2);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        sendByteCastSourceEvent("BDDLNA_Receive_Action_Response", jSONObject, null);
    }

    public void sendAction(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "action", str);
        addParametersToJSON(jSONObject, "header", str2);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        sendByteCastSourceEvent("BDDLNA_Send_Action", jSONObject, null);
    }

    public void sendByteCastNetworkEvent(String str, String str2, String str3) throws JSONException {
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str3);
        map.put("state", str);
        map.put("net_type", str2);
        if (!TextUtils.equals(this.role, "source") && !TextUtils.equals(this.role, "default")) {
            sendSinkEvent("bytecast_network", map);
        } else {
            sendSourceEvent("bytecast_network", map, "");
        }
    }

    public void sentBDLinkRegisterFailureEvent(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "statusCode", i);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Register_Failure", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkRegisterFailureEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkSourceSendFailureMessageEvent(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "statusCode", i);
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Send_Message_Failure", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSourceSendFailureMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sentBDLinkUnregisterFailureEvent(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "statusCode", i);
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str);
        addParametersToJSON(jSONObject, "serviceInfo", str2);
        addParametersToJSON(jSONObject, "role", "source");
        sendByteCastSourceEvent("BDLink_Unregister_Failure", jSONObject, null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkUnregisterFailureEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendCustomEvent(String str, String str2, String[][] strArr) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "who", str2);
        for (String[] strArr2 : strArr) {
            addParametersToJSON(jSONObject, strArr2[0], strArr2[1]);
            addParametersToJSON(jSONObject2, strArr2[0], strArr2[1]);
        }
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomEvent event:");
        sb.append(str);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, jSONObject2, null);
    }

    public void sendGrayConfigResponseEvent(String str, boolean z, String str2) throws JSONException {
        String str3;
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject2, "config_name", str);
        if (z) {
            str3 = "success";
        } else {
            str3 = "failure";
        }
        addParametersToJSON(jSONObject2, "result", str3);
        addParametersToJSON(jSONObject2, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject2, "role", this.role);
        addParametersToJSON(jSONObject2, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "app_key", this.appKey);
        addParametersToJSON(jSONObject, "project_id", this.projectId);
        addParametersToJSON(jSONObject, "session_id", this.sessionID);
        addParametersToJSON(jSONObject, "connect_id", (String) null);
        addParametersToJSON(jSONObject, "cast_id", this.castId);
        addParametersToJSON(jSONObject, "client_id", this.clientId);
        addParametersToJSON(jSONObject, "cast_info", (String) null);
        addParametersToJSON(jSONObject, "player_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject);
        SDKMonitorUtils.getInstance("1014").monitorEvent("bytecast_gray_config_response", jSONObject2, null, jSONObject);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGrayConfigEvent:");
        sb.append("bytecast_gray_config_response");
        sb.append(", role:");
        sb.append(this.role);
        sb.append(", configName:");
        sb.append(str);
        sb.append(", isSuccess:");
        sb.append(z);
        sb.append(", content:");
        sb.append(str2);
        sb.append(", data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendByteCastSourceEvent(String str, JSONObject jSONObject, String str2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject, "role", "source");
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", this.sourceConnectID);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", str2);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        if (!"BDDLNA_Send_Action".equals(str) && !"BDDLNA_Receive_Action_Response".equals(str) && !"BDDLNA_Receive_Event".equals(str)) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendByteCastSourceEvent event:");
            sb.append(str);
            sb.append(", session_id:");
            sb.append(this.sessionID);
            sb.append(",connect_id:");
            sb.append(this.sourceConnectID);
            sb.append(", cast_id:");
            sb.append(this.castId);
            sb.append(", client_id:");
            sb.append(this.clientId);
            sb.append(",playerInfo:");
            sb.append(str2);
            sb.append(",data:");
            sb.append(strAddAppCommonDataToJSON);
            castLogger.d("Monitor", StringBuilderCache.release(sb));
        }
    }

    public void sendSinkEvent(String str, Map<String, String> map, Map<String, String> map2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "role", "sink");
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addParametersToJSON(jSONObject, entry.getKey(), entry.getValue());
            }
        }
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", (String) null);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                addParametersToJSON(jSONObject2, entry2.getKey(), entry2.getValue());
            }
        }
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSinkEvent event:");
        sb.append(str);
        sb.append(", params:");
        sb.append(map);
        sb.append(", extraParams:");
        sb.append(map2);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendSourceEvent(String str, String str2, String str3) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject, "role", "source");
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        if (TextUtils.isEmpty(str3)) {
            str3 = this.sourceConnectID;
        }
        addParametersToJSON(jSONObject2, "connect_id", str3);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSourceEvent event:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str2);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void receiveEvent(String str, long j, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, UserBox.TYPE, str);
        addParametersToJSON(jSONObject, "seq", String.valueOf(j));
        addParametersToJSON(jSONObject, "name", str2);
        addParametersToJSON(jSONObject, "value", str3);
        sendByteCastSourceEvent("BDDLNA_Receive_Event", jSONObject, null);
    }

    public void initSessionID(String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(System.currentTimeMillis());
        this.sessionID = MD5.hexdigest(StringBuilderCache.release(sb));
        this.appKey = str2;
        this.HOST_AID = str2;
        this.projectId = str3;
        this.role = str4;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setSessionID :");
        sb2.append(this.sessionID);
        sb2.append(" ,AppKey: ");
        sb2.append(this.appKey);
        sb2.append(", projectId: ");
        sb2.append(this.projectId);
        castLogger.d("Monitor", StringBuilderCache.release(sb2));
    }

    public void sendByteCastSinkEvent(String str, JSONObject jSONObject, String str2, String str3) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject, "role", "sink");
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", str2);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "cast_info", str3);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendByteCastSinkEvent event:");
        sb.append(str);
        sb.append(", connectId:");
        sb.append(str2);
        sb.append(",castInfo:");
        sb.append(str3);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendByteCastSourceEvent(String str, String str2, String str3, String str4) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject2, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject2, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject2, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject2, "role", "source");
        addParametersToJSON(jSONObject2, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "app_key", this.appKey);
        addParametersToJSON(jSONObject, "project_id", this.projectId);
        addParametersToJSON(jSONObject, "session_id", this.sessionID);
        if (TextUtils.isEmpty(str4)) {
            str4 = this.sourceConnectID;
        }
        addParametersToJSON(jSONObject, "connect_id", str4);
        addParametersToJSON(jSONObject, "cast_id", this.castId);
        addParametersToJSON(jSONObject, "client_id", this.clientId);
        addParametersToJSON(jSONObject, "player_info", str3);
        addParametersToJSON(jSONObject, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject2, null, jSONObject);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendByteCastSourceEvent event:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str2);
        sb.append(",playerInfo:");
        sb.append(str3);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendByteCastSinkEvent(String str, String str2, String str3, String str4) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject2, MiPushMessage.KEY_CONTENT, str2);
        addParametersToJSON(jSONObject2, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject2, "protocol", getProtocolByEventName(str));
        addParametersToJSON(jSONObject2, "role", "sink");
        addParametersToJSON(jSONObject2, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "app_key", this.appKey);
        addParametersToJSON(jSONObject, "project_id", this.projectId);
        addParametersToJSON(jSONObject, "session_id", this.sessionID);
        addParametersToJSON(jSONObject, "connect_id", str3);
        addParametersToJSON(jSONObject, "cast_id", this.castId);
        addParametersToJSON(jSONObject, "client_id", this.clientId);
        addParametersToJSON(jSONObject, "cast_info", str4);
        addParametersToJSON(jSONObject, "player_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject2, null, jSONObject);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendByteCastSinkEvent event:");
        sb.append(str);
        sb.append(", connectId:");
        sb.append(str3);
        sb.append(",castInfo:");
        sb.append(str4);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendCustomEvent(String str, String str2, String str3, String str4) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        addParametersToJSON(jSONObject, "role", str);
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str2, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str2));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", str4);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str2, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomEvent event:");
        sb.append(str2);
        sb.append(", role:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str3);
        sb.append(", connectID:");
        sb.append(str4);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendSourceEvent(String str, Map<String, String> map, Map<String, String> map2, String str2) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject, "role", "source");
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addParametersToJSON(jSONObject, entry.getKey(), entry.getValue());
            }
        }
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        if (TextUtils.isEmpty(str2)) {
            str2 = this.sourceConnectID;
        }
        addParametersToJSON(jSONObject2, "connect_id", str2);
        addParametersToJSON(jSONObject2, "cast_id", this.castId);
        addParametersToJSON(jSONObject2, "client_id", this.clientId);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                addParametersToJSON(jSONObject2, entry2.getKey(), entry2.getValue());
            }
        }
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSourceEvent event:");
        sb.append(str);
        sb.append(", params:");
        sb.append(map);
        sb.append(", extraParams:");
        sb.append(map2);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendByteCastCryptoEvent(String str, String str2, String str3, int i, String str4) throws JSONException {
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str3);
        map.put("state", str2);
        if (TextUtils.equals(str2, "failure")) {
            map.put("err_code", String.valueOf(i));
            map.put("err_msg", str4);
        }
        if (!TextUtils.equals(this.role, "source") && !TextUtils.equals(this.role, "default")) {
            sendSinkEvent(str, map);
        } else {
            sendSourceEvent(str, map, "");
        }
    }

    public void sentBDLinkSinkSendFailureMessageEvent(int i, String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "statusCode", i);
        addParametersToJSON(jSONObject, "err_code", str3);
        addParametersToJSON(jSONObject, "err_msg", str4);
        addParametersToJSON(jSONObject, "messageString", str2);
        addParametersToJSON(jSONObject, "serviceInfo", str);
        addParametersToJSON(jSONObject, "role", "sink");
        sendByteCastSinkEvent("BDLink_Send_Message_Failure", jSONObject, (String) null, (String) null);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentBDLinkSinkSendFailureMessageEvent: ");
        sb.append(str2);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendCustomEvent(String str, String str2, String str3, String str4, String str5) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, MiPushMessage.KEY_CONTENT, str3);
        addParametersToJSON(jSONObject, "role", str);
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str2, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str2));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "project_id", this.projectId);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", str4);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        addParametersToJSON(jSONObject2, "browse_id", str5);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str2, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomEvent event:");
        sb.append(str2);
        sb.append(", role:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str3);
        sb.append(", connectID:");
        sb.append(str4);
        sb.append(", browse_id:");
        sb.append(str5);
        sb.append(",data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendCustomExtraEvent(String str, String str2, String str3, String str4, String str5) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        addParametersToJSON(jSONObject, "role", str);
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str5, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str5));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject2, "app_key", this.appKey);
        addParametersToJSON(jSONObject2, "session_id", this.sessionID);
        addParametersToJSON(jSONObject2, "connect_id", str4);
        addParametersToJSON(jSONObject2, "player_info", (String) null);
        addParametersToJSON(jSONObject2, "cast_info", (String) null);
        addParametersToJSON(jSONObject2, MiPushMessage.KEY_CONTENT, str3);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject2);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str2, jSONObject, null, jSONObject2);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomExtraEvent protocol:");
        sb.append(getProtocolByEventName(str5));
        sb.append(", event:");
        sb.append(str2);
        sb.append(", role:");
        sb.append(str);
        sb.append(", content:");
        sb.append(str3);
        sb.append(", connectID:");
        sb.append(str4);
        sb.append(", data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendRawEvent(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str3) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        addParametersToJSON(jSONObject, "role", str);
        addParametersToJSON(jSONObject, "service_type", getServiceTypeByEventName(str3, null));
        addParametersToJSON(jSONObject, "protocol", getProtocolByEventName(str3));
        addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
        addParametersToJSON(jSONObject3, "app_key", this.appKey);
        addParametersToJSON(jSONObject3, "session_id", this.sessionID);
        addParametersToJSON(jSONObject3, "player_info", (String) null);
        addParametersToJSON(jSONObject3, "cast_info", (String) null);
        String strAddAppCommonDataToJSON = addAppCommonDataToJSON(jSONObject3);
        SDKMonitorUtils.getInstance("1014").monitorEvent(str2, jSONObject, jSONObject2, jSONObject3);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRawEvent protocol:");
        sb.append(getProtocolByEventName(str3));
        sb.append(", event:");
        sb.append(str2);
        sb.append(", role:");
        sb.append(str);
        sb.append(", data:");
        sb.append(strAddAppCommonDataToJSON);
        castLogger.d("Monitor", StringBuilderCache.release(sb));
    }

    public void sendByteCastAuthEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        addParametersToJSON(jSONObject, "isUserToB", str2);
        addParametersToJSON(jSONObject, "result", String.valueOf(str3));
        addParametersToJSON(jSONObject, "appId", str4);
        addParametersToJSON(jSONObject, "projectId", str5);
        addParametersToJSON(jSONObject, "businessId", str6);
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(str7)) {
            addParametersToJSON(jSONObject2, "error", str7);
        }
        addParametersToJSON(jSONObject, MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        sendCustomEvent(this.role, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
