package com.bytedance.android.ad.sdk.impl;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdSDKMonitorDepend implements IAdSDKMonitorDepend {
    @Override // com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend
    public final SDKMonitor registerSDKMonitor(int i, String sdkVersion, Map<String, String> map, List<String> list, List<String> list2) throws JSONException {
        Context applicationContext;
        List<String> listMutableListOf = list2;
        List<String> listMutableListOf2 = list;
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend == null || (applicationContext = iAppContextDepend.getApplicationContext()) == null) {
            return null;
        }
        String strValueOf = String.valueOf(i);
        if (listMutableListOf2 == null || listMutableListOf2.isEmpty()) {
            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("https://mon.zijieapi.com/monitor/collect/");
        }
        if (listMutableListOf == null || listMutableListOf.isEmpty()) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("https://mon.zijieapi.com/monitor/appmonitor/v2/settings");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sdk_version", sdkVersion);
        jSONObject.put("device_id", iAppContextDepend.getDeviceId());
        jSONObject.put("host_aid", iAppContextDepend.getAppId());
        jSONObject.put("channel", iAppContextDepend.getChannel());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, iAppContextDepend.getVersionName());
        jSONObject.put("update_version_code", iAppContextDepend.getUpdateVersionCode());
        jSONObject.put(Constants.PACKAGE_NAME, iAppContextDepend.getPackageName());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String value = entry.getValue();
                if (value != null && value.length() > 0) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        }
        SDKMonitorUtils.setConfigUrl(strValueOf, listMutableListOf);
        SDKMonitorUtils.setDefaultReportUrl(strValueOf, listMutableListOf2);
        SDKMonitorUtils.initMonitor(applicationContext, strValueOf, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0qdP
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }
        });
        SDKMonitor sDKMonitorUtils = SDKMonitorUtils.getInstance(strValueOf);
        Npth.registerSdk(i, sdkVersion);
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sdk_aid", i);
            jSONObject2.put("sdk_version", sdkVersion);
            jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, iAppContextDepend.getVersionCode());
            jSONObject2.put("update_version_code", iAppContextDepend.getUpdateVersionCode());
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            iAdEventDepend.onEventV3("sdk_session_launch", jSONObject2);
        }
        return sDKMonitorUtils;
    }
}
