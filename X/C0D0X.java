package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.base.event.PdpFullNodeTraceSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D0X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0X {
    public static final /* synthetic */ int LIZ = 0;

    @SettingPanel("全链路trace监控开关")
    public static PdpFullNodeTraceSetting LIZ() {
        Object shopSetting;
        Object pdpFullNodeTraceSetting = new PdpFullNodeTraceSetting(true, true);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("full_node_trace_setting", PdpFullNodeTraceSetting.class, pdpFullNodeTraceSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    pdpFullNodeTraceSetting = OptSettingManager.getShopSetting("full_node_trace_setting", obj, pdpFullNodeTraceSetting);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("full_node_trace_setting", PdpFullNodeTraceSetting.class, pdpFullNodeTraceSetting, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    pdpFullNodeTraceSetting = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ba.ev.FullNodeTraceMonitor", "getPDP_FULL_NODE_TRACE_SETTING", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("full_node_trace_setting");
                if (shopSetting == null || !(shopSetting instanceof PdpFullNodeTraceSetting)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("full_node_trace_setting", PdpFullNodeTraceSetting.class, pdpFullNodeTraceSetting, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("full_node_trace_setting", obj2, pdpFullNodeTraceSetting);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("full_node_trace_setting", PdpFullNodeTraceSetting.class, pdpFullNodeTraceSetting, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sh.ba.ev.FullNodeTraceMonitor", "getPDP_FULL_NODE_TRACE_SETTING", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = pdpFullNodeTraceSetting;
                    }
                    C336040Czf.LIZLLL.put("full_node_trace_setting", shopSetting);
                }
                pdpFullNodeTraceSetting = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ba.ev.FullNodeTraceMonitor", "getPDP_FULL_NODE_TRACE_SETTING", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (PdpFullNodeTraceSetting) pdpFullNodeTraceSetting;
    }

    public static void LIZIZ(String serviceName, JSONObject jSONObject, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (!LIZ().getMonitorEnable()) {
            return;
        }
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            jSONObject.put("data_type", "commerce_data");
            iECMonitorService.monitorEvent(serviceName, jSONObject, null, null);
        }
        if (z && LIZ().getALogEnable()) {
            JSONObject jSONObject2 = new JSONObject();
            StringExtensionsKt.LIZIZ(jSONObject2, jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag(serviceName), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, 2, null);
        }
    }

    public static void LIZJ(String stage, String stage_status, String str, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(stage_status, "stage_status");
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ba.ev.FullNodeTraceMonitor", "reportFullNodeTrace", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        jSONObject.put("page_name", "pdp");
        jSONObject.put("stage", stage);
        jSONObject.put("stage_status", stage_status);
        if (str != null) {
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
        }
        LIZIZ("ec_full_node_trace", jSONObject, z);
    }
}
