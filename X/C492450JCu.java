package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.MonitorConfigUrl;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitorService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492450JCu {
    public static final C492450JCu LIZ = new C492450JCu();

    public final synchronized BdpMonitor LIZIZ(Context context) {
        BdpMonitorService bdpMonitorService = (BdpMonitorService) BdpManager.getInst().getService(BdpMonitorService.class);
        if (bdpMonitorService == null) {
            return null;
        }
        BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
        if (bdpInfoService == null) {
            return null;
        }
        C492460JCv c492460JCvLIZ = LIZ(bdpInfoService);
        return bdpMonitorService.createMonitor(context, "2035", c492460JCvLIZ.LIZIZ, c492460JCvLIZ.LIZJ);
    }

    public static C492460JCv LIZ(BdpInfoService bdpInfoService) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BdpHostInfo hostInfo = bdpInfoService.getHostInfo();
        try {
            jSONObject.put("device_id", hostInfo.getDeviceId(""));
            jSONObject.put("channel", hostInfo.getChannel());
            jSONObject.put("host_aid", bdpInfoService.getHostInfo().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, bdpInfoService.getHostInfo().getVersionName());
            jSONObject.put("update_version_code", bdpInfoService.getHostInfo().getVersionCode());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.rep1.OneCardSDKMonitor", "cinp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("OneCardSDKMonitor", e.getMessage());
        }
        String[] reportUrls = MonitorConfigUrl.INSTANCE.getReportUrls();
        List configUrl = Arrays.asList(Arrays.copyOf(reportUrls, reportUrls.length));
        Intrinsics.checkExpressionValueIsNotNull(configUrl, "configUrl");
        return new C492460JCv(configUrl, jSONObject);
    }
}
