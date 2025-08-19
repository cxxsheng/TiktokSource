package com.byted.cast.proxy;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.proxy.impl.Utils;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class CastProxyMonitor {
    public static volatile Boolean isMonitorExist;
    public String appName;
    public String appVersionName;
    public String deviceId;
    public String hostAid;
    public IMonitor monitor;
    public String packageName;
    public IServerListener serverListener;

    public static class CastProxyMonitorHolder {
        public static final CastProxyMonitor instance = new CastProxyMonitor();
    }

    public static CastProxyMonitor getInstance() {
        return CastProxyMonitorHolder.instance;
    }

    public CastProxyMonitor() {
        this.hostAid = "1013";
    }

    private List<String> getDefaultMonitorConfigUrl() {
        return Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings");
    }

    private List<String> getDefaultMonitorReportUrl() {
        return Arrays.asList("https://mon.snssdk.com/monitor/collect/");
    }

    public static boolean isMonitorUtilsExist() {
        if (isMonitorExist == null) {
            synchronized (CastProxyMonitor.class) {
                if (isMonitorExist == null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils");
                        isMonitorExist = Boolean.TRUE;
                    } catch (Throwable unused) {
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

    private String getAppName(Context context) {
        if (context == null) {
            return "Unknown";
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "Unknown";
        }
    }

    private String getAppVersionName(Context context) {
        if (context == null) {
            return "Unknown";
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "Unknown";
        }
    }

    private void addCommonData(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put("request_id", Utils.requestId);
        map.put("output_resolution", Utils.outputResolution);
        map.put("appId", this.hostAid);
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        map.put("packageName", this.packageName);
        map.put("cast_protocol", "castproxy");
        map.put("cast_proxy_version", "1.0");
        map.put("params_for_bytecast", "bytecastsdk");
    }

    private void initSdkMonitor(Context context) throws JSONException {
        if (isMonitorUtilsExist() && context != null) {
            JSONObject jSONObject = new JSONObject();
            addParametersToJSON(jSONObject, "device_id", this.deviceId);
            addParametersToJSON(jSONObject, "host_aid", this.hostAid);
            addParametersToJSON(jSONObject, "sdk_version", "1.0");
            addParametersToJSON(jSONObject, "channel", this.appName);
            addParametersToJSON(jSONObject, Constants.EXTRA_KEY_APP_VERSION, this.appVersionName);
            addParametersToJSON(jSONObject, "time_stamp", String.valueOf(System.currentTimeMillis()));
            SDKMonitorUtils.setConfigUrl("8188", getDefaultMonitorConfigUrl());
            SDKMonitorUtils.setDefaultReportUrl("8188", getDefaultMonitorReportUrl());
            SDKMonitorUtils.initMonitor(context.getApplicationContext(), "8188", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.byted.cast.proxy.CastProxyMonitor.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public String getSessionId() {
                    return "";
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public Map<String, String> getCommonParams() {
                    HashMap map = new HashMap();
                    map.put("host_aid", CastProxyMonitor.this.hostAid);
                    return map;
                }
            });
        }
    }

    public void notifyResizeFpsEvent(ArrayList<Integer> arrayList) throws JSONException {
        if (arrayList != null && !arrayList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                int iIntValue = arrayList.get(i4).intValue();
                i += iIntValue;
                if (i4 == 0) {
                    sb.append(iIntValue);
                    i2 = iIntValue;
                    i3 = iIntValue;
                } else {
                    if (iIntValue < i3) {
                        i3 = iIntValue;
                    }
                    if (iIntValue > i2) {
                        i2 = iIntValue;
                    }
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(iIntValue);
                }
            }
            HashMap map = new HashMap();
            map.put("fps_max", String.valueOf(i2));
            map.put("fps_min", String.valueOf(i3));
            map.put("fps_avg", String.valueOf(i / size));
            map.put("fps_array", sb.toString());
            notifyEvent("bytecastsdk_indicator_resize_fps", map);
        }
    }

    public void notifyError(int i, String str) throws JSONException {
        notifyError(i, str, "");
    }

    public void notifyEvent(String str, Map<String, String> map) throws JSONException {
        addCommonData(map);
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.onEvent(str, map);
        }
        monitorSlardarEvent(str, map);
    }

    public void notifyMediaCodecEncodeError(int i, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(i));
        map.put("error_msg", str);
        notifyEvent("bytecastsdk_indicator_mediacodec_encode_error", map);
    }

    private void monitorSlardarEvent(String str, Map<String, String> map) throws JSONException {
        if (!isMonitorUtilsExist()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addParametersToJSON(jSONObject, entry.getKey(), entry.getValue());
            }
        }
        SDKMonitorUtils.getInstance("8188").monitorEvent(str, jSONObject, null, null);
    }

    public void init(Context context, Config config) throws JSONException {
        if (context != null) {
            this.packageName = context.getPackageName();
            this.appName = getAppName(context);
            this.appVersionName = getAppVersionName(context);
        }
        if (config != null) {
            this.hostAid = config.getAppId();
            this.deviceId = config.getDeviceId();
            this.monitor = config.getMonitor();
            this.serverListener = config.getServerListener();
        }
        initSdkMonitor(context);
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

    public void notifyError(int i, String str, String str2) throws JSONException {
        IServerListener iServerListener = this.serverListener;
        if (iServerListener != null) {
            iServerListener.onError(i, str);
        }
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(i));
        map.put("error_msg", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put(MiPushMessage.KEY_EXTRA, str2);
        }
        notifyEvent("bytecastsdk_indicator_castproxy_error", map);
    }

    public void notifyInitMediaCodecEvent(int i, int i2, int i3, boolean z, String str) throws JSONException {
        HashMap map = new HashMap();
        map.put("width", String.valueOf(i));
        map.put("height", String.valueOf(i2));
        map.put("frame_rate", String.valueOf(i3));
        map.put("success", String.valueOf(z));
        map.put("error_msg", str);
        notifyEvent("bytecastsdk_indicator_resize_init_mediacodec", map);
    }
}
