package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.report.MonitorReportService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.monitor.report.MonitorDataCollectService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@Deprecated(message = "小程序小游戏融合底座上不再通过 slardar 消费性能相关的数据")
/* renamed from: X.0JGE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGE implements C0JGL {
    public final BdpAppContext LIZ;

    @Override // X.C0JGL
    public final void LIZIZ(List<? extends C0JGN> list, C0JGS c0jgs) {
    }

    public final C0JGH LIZJ() {
        IAppInfo appInfo = this.LIZ.getAppInfo();
        C0JGH c0jgh = new C0JGH();
        if (appInfo != null) {
            c0jgh.LIZ = appInfo.getAppId();
            appInfo.isGame();
            c0jgh.LIZIZ = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundleVerString();
        }
        return c0jgh;
    }

    public C0JGE(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @Override // X.C0JGL
    public final void LIZ(List<? extends C0JGN> tasks) {
        boolean zBooleanValue;
        Object objValueOf;
        Object objValueOf2;
        Boolean boolHostOnForeground;
        String str;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tasks: ");
        sb.append(tasks.size());
        BdpLogger.d("tmg_MonitorDataPacker", StringBuilderCache.release(sb));
        C0JGH c0jghLIZJ = LIZJ();
        C0JGH c0jghLIZJ2 = LIZJ();
        int size = tasks.size();
        for (int i = 0; i < size; i++) {
            tasks.get(i).LIZIZ(c0jghLIZJ, c0jghLIZJ2, true);
        }
        if (!((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ) {
            c0jghLIZJ = c0jghLIZJ2;
        }
        C0JGJ monitorCategory = ((MonitorDataCollectService) this.LIZ.getService(MonitorDataCollectService.class)).getMonitorCategory();
        JSONObject jSONObject = new JSONObject();
        String appId = this.LIZ.getAppInfo().getAppId();
        String str2 = "";
        if (appId == null) {
            appId = "";
        }
        jSONObject.put("mp_id", appId);
        String appName = this.LIZ.getAppInfo().getAppName();
        if (appName == null) {
            appName = "";
        }
        jSONObject.put("mp_name", appName);
        jSONObject.put("lib_version", ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundleVerString());
        MetaInfo metaInfo = this.LIZ.getAppInfo().getMetaInfo();
        if (metaInfo != null && (str = metaInfo.version) != null) {
            str2 = str;
        }
        jSONObject.put("mp_version", str2);
        jSONObject.put("tech_type", this.LIZ.getAppInfo().getType());
        jSONObject.put("sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZ.getAppInfo().getScene());
        jSONObject.put("location", this.LIZ.getAppInfo().getLocation());
        jSONObject.put("load_result", monitorCategory.LIZIZ);
        jSONObject.put("orientation", this.LIZ.getAppInfo().isLandScape() ? 1 : 0);
        jSONObject.put("is_bg", !((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ);
        try {
            boolHostOnForeground = C483820IrR.LIZIZ().hostOnForeground();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "hosofor3", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "hostOnForeground ipc fail", e);
        }
        if (boolHostOnForeground == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolHostOnForeground.booleanValue();
        }
        jSONObject.put("is_host_bg", !zBooleanValue);
        if (!StringsKt__StringsKt.isBlank(monitorCategory.LIZJ)) {
            jSONObject.put("error_msg", monitorCategory.LIZJ);
        }
        C0JGI monitorMetric = ((MonitorDataCollectService) this.LIZ.getService(MonitorDataCollectService.class)).getMonitorMetric();
        JSONObject jSONObject2 = new JSONObject();
        Float fValueOf = Float.valueOf(0.0f);
        jSONObject2.put("cpu_rate", fValueOf);
        jSONObject2.put("max_cpu_rate", fValueOf);
        float f = 0L;
        jSONObject2.put("java_memory", Float.valueOf(f / monitorMetric.LIZJ));
        jSONObject2.put("memory_rate", fValueOf);
        jSONObject2.put("total_pss", Float.valueOf(f / monitorMetric.LIZJ));
        jSONObject2.put("dalvik_pss", Float.valueOf(f / monitorMetric.LIZJ));
        jSONObject2.put("native_pss", Float.valueOf(f / monitorMetric.LIZJ));
        jSONObject2.put("duration", (System.currentTimeMillis() - monitorMetric.LIZIZ) / 1000);
        jSONObject2.put("warm_cache_count", 1);
        jSONObject2.put("rtc_engine_count", 0);
        jSONObject2.put("js_lock_count", 0);
        jSONObject2.put("ad_show_count", 0);
        jSONObject2.put("shared_count", 0);
        jSONObject2.put("record_count", 0);
        jSONObject2.put("draw_call", Float.valueOf(c0jghLIZJ.LJII));
        int refreshRate = DevicesUtil.getRefreshRate(this.LIZ.getCurrentActivity());
        float f2 = c0jghLIZJ.LJI;
        float f3 = refreshRate;
        if (f2 > f3) {
            objValueOf = Integer.valueOf(refreshRate);
        } else {
            objValueOf = Float.valueOf(f2);
        }
        jSONObject2.put("gamefps", objValueOf);
        float f4 = c0jghLIZJ.LIZLLL;
        if (f4 > 0.0f) {
            if (f4 > f3) {
                objValueOf2 = Integer.valueOf(refreshRate);
            } else {
                objValueOf2 = Float.valueOf(f4);
            }
            jSONObject2.put("fps", objValueOf2);
        }
        ((MonitorReportService) this.LIZ.getService(MonitorReportService.class)).reportMonitorEvent("mp_in_game_monitor", jSONObject, jSONObject2, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("category=");
        sb2.append(jSONObject);
        sb2.append(" metric=");
        sb2.append(jSONObject2);
        BdpLogger.d("tmg_MonitorDataPacker", StringBuilderCache.release(sb2));
    }
}
