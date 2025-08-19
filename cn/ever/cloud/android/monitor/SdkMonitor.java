package cn.ever.cloud.android.monitor;

import android.content.Context;
import cn.ever.cloud.android.config.EventDepend;
import cn.ever.cloud.utils.DebugUtil;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.base.AppInfo;
import cn.ever.cloud.utils.monitor.SimpleMonitor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class SdkMonitor extends SimpleMonitor {
    public static final Companion Companion = new Companion();
    public final Context appContext;
    public final EventDepend eventDepend;

    public static final class Companion {

        public static final class MonitorUrl {
            public static final C0007Companion Companion = new C0007Companion();
            public final List<String> configUrl;
            public final List<String> reportUrl;

            public final List<String> getConfigUrl() {
                return this.configUrl;
            }

            public final List<String> getReportUrl() {
                return this.reportUrl;
            }

            /* renamed from: cn.ever.cloud.android.monitor.SdkMonitor$Companion$MonitorUrl$Companion, reason: collision with other inner class name */
            public static final class C0007Companion {
                private final MonitorUrl ofOversea() {
                    throw new IllegalStateException("unsupported oversea config!");
                }

                private final MonitorUrl ofDomestic() {
                    return new MonitorUrl(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings"}), CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect/"));
                }

                public final MonitorUrl of(boolean z) {
                    if (z) {
                        return ofOversea();
                    }
                    return ofDomestic();
                }
            }

            public MonitorUrl(List<String> list, List<String> list2) {
                this.configUrl = list;
                this.reportUrl = list2;
            }
        }
    }

    private final void setupSdkMonitor() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            AppInfo appInfo = AppInfo.INSTANCE;
            jSONObject.put("device_id", appInfo.getDid());
            jSONObject.put("channel", appInfo.getSf());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, appInfo.getSdkVersion());
            jSONObject.put("update_version_code", 5000090);
            jSONObject.put(Constants.PACKAGE_NAME, this.appContext.getPackageName());
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final boolean z = false;
        Companion.MonitorUrl monitorUrlOf = Companion.MonitorUrl.Companion.of(false);
        SDKMonitorUtils.setConfigUrl("2345", monitorUrlOf.getConfigUrl());
        SDKMonitorUtils.setDefaultReportUrl("2345", monitorUrlOf.getReportUrl());
        SDKMonitorUtils.initMonitor(this.appContext, "2345", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: cn.ever.cloud.android.monitor.SdkMonitor.setupSdkMonitor.1
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                if (z) {
                    HashMap map = new HashMap();
                    map.put("oversea", ProfileManager.VERSION);
                    return map;
                }
                return null;
            }
        });
    }

    @Override // cn.ever.cloud.utils.monitor.SimpleMonitor, cn.ever.cloud.utils.monitor.MonitorDelegate
    public void onEvent(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.eventDepend.onAppLopEventV3(eventName, jsonObject);
    }

    public SdkMonitor(Context appContext, EventDepend eventDepend) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventDepend, "eventDepend");
        this.appContext = appContext;
        this.eventDepend = eventDepend;
        try {
            setupSdkMonitor();
        } catch (Throwable th) {
            LogHelper.INSTANCE.e("EC_SdkMonitor", String.valueOf(th.getMessage()));
            if (DebugUtil.INSTANCE.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // cn.ever.cloud.utils.monitor.SimpleMonitor, cn.ever.cloud.utils.monitor.MonitorDelegate
    public void onSendMonitor(String serviceName, JSONObject numericJson, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(numericJson, "numericJson");
        SDKMonitorUtils.getInstance("2345").monitorDuration(serviceName, numericJson, jSONObject);
    }
}
