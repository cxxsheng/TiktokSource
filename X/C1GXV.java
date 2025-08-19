package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.lynx_helper.LynxMonitorHelper;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.lynx.tasm.LynxView;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GXV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXV {
    public static final C1GXV LIZ = new C1GXV();
    public static final boolean LIZIZ;

    static {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LIZIZ = boolLIZ.booleanValue();
    }

    public final void LIZIZ(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        if (LIZIZ) {
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig("", new HybridMonitorDefault());
            lynxViewMonitorConfig.setEnableMonitor(LiveInitSettingKeys.get_LIVW_WEBVIEW_MONITOR_CONFIG().LJ());
            lynxViewMonitorConfig.setVirtualAID("2021");
            LynxViewMonitorHelper.registerLynxMonitor(lynxView, lynxViewMonitorConfig);
            return;
        }
        LynxMonitorConfig lynxMonitorConfig = new LynxMonitorConfig("", new TTLiveWebViewMonitorDefault());
        C1GYW _livw_webview_monitor_config = LiveInitSettingKeys.get_LIVW_WEBVIEW_MONITOR_CONFIG();
        lynxMonitorConfig.setEnableMonitor(_livw_webview_monitor_config.LJ());
        lynxMonitorConfig.setEnablePerfReport(_livw_webview_monitor_config.LIZLLL());
        lynxMonitorConfig.setEnableBlankReport(_livw_webview_monitor_config.LIZ());
        lynxMonitorConfig.setEnableJsbReport(_livw_webview_monitor_config.LIZJ());
        lynxMonitorConfig.setEnableFetchReport(_livw_webview_monitor_config.LIZIZ());
        lynxMonitorConfig.setVirtualAID("2021");
        LynxMonitorHelper.registerLynxMonitor(lynxView, lynxMonitorConfig);
    }

    public final void LIZ(Map paramsMap, LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (LIZIZ) {
            for (Map.Entry entry : ((HashMap) paramsMap).entrySet()) {
                LynxViewMonitor.Companion.getINSTANCE().LIZ(lynxView, (String) entry.getKey(), entry.getValue().toString());
            }
            return;
        }
        for (Map.Entry entry2 : ((HashMap) paramsMap).entrySet()) {
            LynxMonitor lynxMonitor = LynxMonitor.LJIIIIZZ;
            String str = (String) entry2.getKey();
            String string = entry2.getValue().toString();
            LynxMonitorConfig lynxMonitorConfigLIZ = lynxMonitor.LIZ.LIZ(lynxView);
            if (lynxMonitorConfigLIZ != null && lynxMonitorConfigLIZ.getEnableMonitor()) {
                LynxMonitor.LJ().getClass();
                C2338211GXw c2338211GXwLIZJ = lynxMonitor.LIZIZ.LIZJ(lynxView);
                if (c2338211GXwLIZJ == null) {
                    c2338211GXwLIZJ = lynxMonitor.LIZIZ.LIZIZ(lynxView);
                }
                if (c2338211GXwLIZJ.LJI == null) {
                    c2338211GXwLIZJ.LJI = new JSONObject();
                }
                C1GVX.LJII(c2338211GXwLIZJ.LJI, str, string);
            }
        }
    }
}
