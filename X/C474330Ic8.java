package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.BaseBundleUpdateRecord;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.BdpPerfToolsUtils;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.bdp.serviceapi.defaults.cloudSync.BdpCloudSyncService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.event.BdpRouteType;
import com.bytedance.bdp.serviceapi.defaults.event.IErrorCodeEvent;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.entity.OatVerifyEntity;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ic8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474330Ic8 implements BdpPageTimelineService {
    public static int b = 1;
    public final ConcurrentHashMap<String, C474380IcD> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void launchSuccess(String routeId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        LIZ(routeId, true);
    }

    public final void LIZ(final String str, final boolean z) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C474380IcD c474380IcD = this.a.a.get(str);
                if (c474380IcD == null) {
                    String str2 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flushEvent no routeId:");
                    sb.append(str2);
                    sb.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#flushEvent routeId:");
                sb2.append(str);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                JSONArray jSONArray = c474380IcD.LIZIZ;
                if (z) {
                    this.a.a.remove(str);
                } else {
                    c474380IcD.LIZIZ = new JSONArray();
                }
                if (jSONArray.length() == 0) {
                    return;
                }
                C481720Io3 c481720Io3 = new C481720Io3("mp_page_timeline", null);
                c481720Io3.LIZIZ(str, "route_id");
                c481720Io3.LIZIZ(jSONArray.toString(), "points");
                c481720Io3.LIZIZ(c474380IcD.LIZJ, "_param_for_special");
                c481720Io3.LIZ();
                if (BdpPerfToolsUtils.IS_SAVE_PAGE_TIMELINE) {
                    BdpPerfToolsUtils.savePageTimeLine(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), str, jSONArray);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void bdpPluginReady(final String routeId, final long j) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0IcB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C474380IcD c474380IcD = this.a.a.get(routeId);
                if (c474380IcD == null) {
                    String str = routeId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdpPluginReady no routeId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#bdpPluginReady routeId:");
                sb2.append(routeId);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_bdp_plugin_ready");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                c474380IcD.LIZIZ.put(jSONObject);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void ttWebViewDownload(final String routeId, final long j) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0IcC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C474380IcD c474380IcD = this.a.a.get(routeId);
                if (c474380IcD == null) {
                    String str = routeId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttWebViewDownload no routeId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#ttWebViewDownload routeId:");
                sb2.append(routeId);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_bdp_download_ttwebview");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("duration", j);
                c474380IcD.LIZIZ.put(jSONObject);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void loadFailed(String routeId, IErrorCodeEvent errorCodeEvent) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
        LIZIZ(routeId, errorCodeEvent.getLoadFailedTypeName(), errorCodeEvent.getSubCode(), errorCodeEvent.getMsg(), errorCodeEvent.getDetailMsg(), errorCodeEvent.getCode(), errorCodeEvent.getExtraInfo());
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void loadFailed(String routeId, BdpLoadFailedType type, String msg) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ(routeId, type.name, "", msg, "", -1, null);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void loadFailed(String routeId, BdpLoadFailedType type, String msg, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ(routeId, type.name, "", msg, "", -1, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void bdpShowAndOpen(final String routeId, final SchemaInfo schemaInfo, final long j, final String str) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.containsKey(routeId)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#bdpShowAndOpen routeId:");
                    sb.append(routeId);
                    sb.append(" exist!");
                    BdpLogHelper.e("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                C474380IcD c474380IcD = new C474380IcD(routeId, schemaInfo.getAppId(), schemaInfo.getMpType());
                C474330Ic8 c474330Ic8 = this.a;
                c474330Ic8.a.put(routeId, c474380IcD);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#bdpShowAndOpen routeId:");
                sb2.append(routeId);
                sb2.append(" recordData:");
                sb2.append(str);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                C496801pr c496801pr = new C496801pr(str, j);
                JSONObject jSONObject = c496801pr.LIZLLL;
                if (jSONObject != null) {
                    c474380IcD.LIZIZ.put(jSONObject);
                }
                c474380IcD.LIZIZ.put(c496801pr.LIZJ);
                this.a.LIZ(routeId, false);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void routeStart(final String routeId, final SchemaInfo schemaInfo, final long j, final PreloadRecordUtil.RecordData recordData) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Object objOpt;
                Object objOpt2;
                Object objOpt3;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C474380IcD c474380IcD = this.a.a.get(routeId);
                if (c474380IcD == null) {
                    String str = routeId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#routeStart routeId:");
                    sb.append(str);
                    sb.append(" exist!");
                    BdpLogHelper.e("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#routeStart routeId:");
                sb2.append(routeId);
                sb2.append(" recordData:");
                sb2.append(recordData);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_route_start");
                jSONObject.put("timestamp", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_mp_id", schemaInfo.getAppId());
                String startPage = schemaInfo.getStartPage();
                String str2 = "";
                if (startPage == null) {
                    startPage = "";
                }
                jSONObject2.put("na_schema_start_page", startPage);
                JSONObject query = schemaInfo.getQuery();
                if (query != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) != null) {
                    str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                jSONObject2.put("na_schema_query", str2);
                jSONObject2.put("na_scene", schemaInfo.getScene());
                jSONObject2.put("na_launch_from", schemaInfo.getLaunchFrom());
                jSONObject2.put("na_location", schemaInfo.getLocation());
                JSONObject bdpLog = schemaInfo.getBdpLog();
                if (bdpLog != null) {
                    objOpt = bdpLog.opt("entrance_form");
                } else {
                    objOpt = null;
                }
                jSONObject2.put("na_entrance_from", objOpt);
                JSONObject bdpLog2 = schemaInfo.getBdpLog();
                if (bdpLog2 != null) {
                    objOpt2 = bdpLog2.opt("enter_from_merge");
                } else {
                    objOpt2 = null;
                }
                jSONObject2.put("na_enter_from_merge", objOpt2);
                JSONObject bdpLog3 = schemaInfo.getBdpLog();
                if (bdpLog3 != null) {
                    objOpt3 = bdpLog3.opt("enter_position");
                } else {
                    objOpt3 = null;
                }
                jSONObject2.put("na_enter_position", objOpt3);
                jSONObject2.put("na_mp_type", c474380IcD.LIZ);
                jSONObject2.put("na_mp_version_type", schemaInfo.getVersionType().name());
                jSONObject2.put("na_bdp_log", String.valueOf(schemaInfo.getBdpLog()));
                jSONObject2.put("na_bdp_sdk_version", BdpManager.getInst().getSDKInfo().getBdpSDKVersion());
                jSONObject2.put("vid", StringUtils.append(((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids(), Constants.ACCEPT_TIME_SEPARATOR_SP));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("params", jSONObject3);
                jSONObject3.put("start_from", "bdp_open");
                PreloadRecordUtil.RecordData recordData2 = recordData;
                if (recordData2 != null) {
                    jSONObject3.put("preload_duration", j - recordData2.timestamp);
                    jSONObject3.put("preload_app_count", recordData.preloadTimes);
                    jSONObject3.put("preload_trigger_sources", recordData.getTriggerSources());
                    jSONObject3.put("preload_canceled", recordData.cancelReason);
                    jSONObject2.put("na_preload_app_first_ts", recordData.timestamp);
                    jSONObject2.put("na_preload_process_id", recordData.processId);
                }
                long hostStartUpElapsedRealtime = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getHostStartUpElapsedRealtime();
                if (hostStartUpElapsedRealtime > 0) {
                    jSONObject3.put("host_boot_duration", System.currentTimeMillis() - hostStartUpElapsedRealtime);
                }
                int i = C474330Ic8.b;
                C474330Ic8.b = i + 1;
                jSONObject3.put("host_boot_count", i);
                jSONObject3.put("is_restart", String.valueOf(StringsKt__StringsJVMKt.equals$default(schemaInfo.getCustomField("bdp_launch_type"), "restart", false, 2, null)));
                jSONObject3.put("deep_clean_degrade_level", 2 - ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getPreDownloadLevel());
                String shellTechType = schemaInfo.getShellTechType();
                if (shellTechType != null && shellTechType.length() != 0) {
                    jSONObject3.put("shelled_tech_type", schemaInfo.getShellTechType());
                }
                BaseBundleUpdateRecord baseBundleUpdateRecord = BaseBundleUpdateRecord.INSTANCE;
                jSONObject3.put("send_bundle_update_time", baseBundleUpdateRecord.getSendBundleUpdateTime());
                jSONObject3.put("send_bundle_update_version", baseBundleUpdateRecord.getSendBundleUpdateVersion());
                JSONObject updateRecord = ((BdpCloudSyncService) BdpManager.getInst().getService(BdpCloudSyncService.class)).getUpdateRecord();
                if (updateRecord != null) {
                    try {
                        jSONObject3.put("na_cloud_request_record", updateRecord.optJSONArray("request_record"));
                        jSONObject3.put("na_cloud_push_record", updateRecord.optJSONArray("push_record"));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.ev.BdpPageTimelineServiceImpl$routeStart$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogHelper.e("PageTimeLineHost", e.getMessage());
                    }
                }
                c474380IcD.LIZIZ.put(jSONObject);
                this.a.LIZ(routeId, false);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void schemaError(final String routeId, final long j, String schema, final String mpType) {
        Object obj;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mpType, "mpType");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0IcA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.a.a.containsKey(routeId)) {
                    return;
                }
                C474380IcD c474380IcD = new C474380IcD(routeId, "no_appId", mpType);
                C474330Ic8 c474330Ic8 = this.a;
                c474330Ic8.a.put(routeId, c474380IcD);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#schemaError routeId:");
                sb.append(routeId);
                sb.append(" mpType:");
                sb.append(mpType);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_route_start");
                jSONObject.put("timestamp", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("start_from", "schema_error");
                c474380IcD.LIZIZ.put(jSONObject);
            }
        });
        BdpLoadFailedType.SchemaError schemaError = BdpLoadFailedType.SchemaError.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid schema：");
        sb.append(schema);
        String strRelease = StringBuilderCache.release(sb);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", 3118);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp1.ev.BdpPageTimelineServiceImpl", "schemaError", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        loadFailed(routeId, schemaError, strRelease, (JSONObject) obj2);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService
    public final void openActivity(final String routeId, final String startModel, final BdpRouteType routeType, final long j, final OatVerifyEntity oatVerifyEntity) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(startModel, "startModel");
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C474380IcD c474380IcD = this.a.a.get(routeId);
                if (c474380IcD == null) {
                    String str = routeId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openActivity no routeId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#openActivity routeId:");
                sb2.append(routeId);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_bdp_open_activity");
                jSONObject.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("wait_ipc_connect", j);
                OatVerifyEntity oatVerifyEntity2 = oatVerifyEntity;
                if (oatVerifyEntity2 != null) {
                    jSONObject2.put("oat_verify_duration", oatVerifyEntity2.getOatVerifyDuration());
                    jSONObject2.put("oat_verify_result", oatVerifyEntity2.getOatVerifyResult());
                    jSONObject2.put("switch_to_host", oatVerifyEntity2.getSwitchToHost() ? 1 : 0);
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("common", jSONObject3);
                jSONObject3.put("na_bdp_route_type", routeType.name);
                jSONObject3.put("na_start_mode", startModel);
                c474380IcD.LIZIZ.put(jSONObject);
            }
        });
    }

    public final void LIZIZ(final String str, final String str2, final String str3, final String str4, final String str5, final int i, final JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadFailed routeId=");
        sb.append(str);
        sb.append(" type=");
        sb.append(str2);
        sb.append(" msg=");
        sb.append(str4);
        BdpLogHelper.e("PageTimeLineHost", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C474380IcD c474380IcD = this.a.a.get(str);
                if (c474380IcD == null) {
                    String str6 = str;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadFailed no routeId:");
                    sb2.append(str6);
                    sb2.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "na_load_failed");
                jSONObject2.put("timestamp", jCurrentTimeMillis);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject2.put("params", jSONObject3);
                jSONObject3.put("error_code", i);
                jSONObject3.put("sub_error_code", str3);
                jSONObject3.put("error_msg", str4);
                jSONObject3.put("detail_msg", str5);
                JSONObject jSONObject4 = jSONObject;
                if (jSONObject4 != null) {
                    jSONObject3.put("extra_info", jSONObject4);
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject2.put("common", jSONObject5);
                jSONObject5.put("na_failed_type", str2);
                c474380IcD.LIZIZ.put(jSONObject2);
            }
        });
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnWorkerSingle(new Runnable() { // from class: X.0Ic4
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "error";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C474380IcD c474380IcD = this.a.a.get(str);
                if (c474380IcD == null) {
                    String str6 = str;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#collectEnd no routeId:");
                    sb2.append(str6);
                    sb2.append(" exist");
                    BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#collectEnd routeId:");
                sb3.append(str);
                BdpLogHelper.LIZ("PageTimeLineHost", StringBuilderCache.release(sb3));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "na_collect_end");
                jSONObject2.put("timestamp", jCurrentTimeMillis2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject2.put("params", jSONObject3);
                jSONObject3.put(MiPushCommandMessage.KEY_REASON, this.d);
                jSONObject3.put("sub_reason", str2);
                this.a.getClass();
                JSONObject jSONObject4 = new JSONObject();
                Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
                Intrinsics.checkNotNullExpressionValue(context, "context");
                jSONObject4.put("connect_type_name", bdpBpeaDeviceInfoService.getNewNetType(context, "bpea-miniapp_timeline_getNetworkType"));
                jSONObject3.put("network_quality_info", jSONObject4);
                c474380IcD.LIZIZ.put(jSONObject2);
                this.a.LIZ(str, true);
            }
        });
    }
}
