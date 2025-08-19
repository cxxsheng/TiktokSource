package X;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.base.helper.StartUpModeHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.startupmode.AppStartUpModeConfig;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameStartUpManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GamePkgPreloadHandler;
import com.minigame.merge.miniapp.base.file.transfer.MiniGameUserDirTransferManager;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.manager.netapi.impl.SchemaCheckerRequester;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniGameSettings;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.entity.DisableStateEntity;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ipw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482890Ipw implements BdpApp {
    public static Boolean LIZ;

    public static void LIZ() {
        if (ProcessUtils.isMainProcess(HostAppInfoUtil.getHostApplication())) {
        } else {
            throw new RuntimeException("this method should be called in main process");
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final int[] getBdpAppTechTypes() {
        if (C482810Ipo.LJI()) {
            return new int[]{-1};
        }
        if (C482810Ipo.LIZLLL()) {
            return new int[]{2, 7, 17, 30};
        }
        return new int[]{2, 17, 30};
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        SchemaInfo schemaInfo;
        boolean z;
        boolean z2;
        boolean z3;
        BdpLogger.e("liguangquan", "minigame preload inner");
        LIZ();
        ExtraParams extraParamsCreate = null;
        if (bdpAppPreloadEntity != null) {
            schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
        } else {
            schemaInfo = null;
        }
        MiniGameInitMgr miniGameInitMgr = MiniGameInitMgr.INSTANCE;
        PreloadEntryType.PreloadApp preloadApp = PreloadEntryType.PreloadApp.INSTANCE;
        if (!miniGameInitMgr.sdkInitFromPreload(preloadApp, null, schemaInfo)) {
            return;
        }
        LIZ();
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        ArrayList arrayList = new ArrayList();
        if (bdpAppPreloadEntity != null) {
            SchemaInfo schemaInfoLIZ = C0IX0.LIZ.LIZ(hostApplication, bdpAppPreloadEntity.getSchemaInfo());
            arrayList.add(new BdpAppPreloadEntity(schemaInfoLIZ, bdpAppPreloadEntity.getOriginDownloadPriority()));
            AppStartUpModeConfig startUpConfigByBySchema = StartUpModeHelper.INSTANCE.getStartUpConfigByBySchema(schemaInfoLIZ);
            if ("host".equals(startUpConfigByBySchema.processMode)) {
                if (startUpConfigByBySchema.preload) {
                    z3 = true;
                    z = false;
                } else {
                    z = false;
                    z3 = false;
                }
            } else {
                z = true;
                z3 = false;
            }
            if (TextUtils.equals(schemaInfoLIZ.getAppId(), "tt8c3dfa801305686d")) {
                z3 = true;
            }
            if (schemaInfoLIZ.getTechType() == 7) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needPreloadEmptyProcess ");
        sb.append(z);
        sb.append(" unityGame?: ");
        sb.append(z2);
        BdpLogger.i("MiniGame", StringBuilderCache.release(sb));
        GamePkgPreloadHandler.LIZ(arrayList, ExtraParams.create(map), z2, bdpAppPreloadListener);
        MiniGameUserDirTransferManager.LIZJ(hostApplication);
        WebGLUserDirTransferManager.LIZ.getClass();
        WebGLUserDirTransferManager.LJ(hostApplication);
        if (z3) {
            BdpLogger.i("MiniGame", "needPreloadHostProcessAppContext");
            MiniGameContextCreator miniGameContextCreator = MiniGameContextCreator.getInstance();
            String str = preloadApp.name;
            if (map != null) {
                extraParamsCreate = ExtraParams.create(map);
            }
            AppContextManager.preloadContext(miniGameContextCreator, "", str, extraParamsCreate);
        }
        if (z) {
            MiniGameLaunchInfoPool.LJIILLIIL(hostApplication, 0, preloadApp);
            BdpLogger.i("MiniGame", "miniapp preload with preload process...");
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void open(final String str, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) throws JSONException {
        boolean z;
        int i;
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        if (schemaInfo != null && schemaInfo.isGame()) {
            LIZ();
            Object hostActivity = HostAppInfoUtil.getHostActivity();
            if (hostActivity == null) {
                hostActivity = HostAppInfoUtil.getHostApplication();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openV2 Context: ");
            sb.append(hostActivity);
            BdpLogger.i("MiniGame", StringBuilderCache.release(sb));
            long jNowDiff = TimeMeter.nowDiff(TimeMeter.currentMillis());
            if (SchemaChecker.INSTANCE.checkBdpSum(str) == SchemaInfo.BdpsumCheckResult.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            String routeId = bdpStartUpParam.getRouteId();
            SchemaInfo schemaInfo2 = SchemaInfo.parse(str);
            MiniAppVersionHelper.INSTANCE.updateCrashParams(schemaInfo2, null);
            if (LIZ == null) {
                HostAppInfoUtil.getHostApplication();
                LIZ = Boolean.valueOf(C485420Iu1.LIZ(false, GameSettings.BDP_AGGRESSIVE_LOG_REPORT, GameSettings.BdpAggressivLogReport.ENABLE_SCHEMA_ASSERT_REPORT));
            }
            if (LIZ.booleanValue() && !z) {
                HashMap map = new HashMap();
                map.put("schema", str);
                ((BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class)).ensureNotReachHere("schema_assert", map);
            }
            if (schemaInfo2 == null) {
                BdpLogger.e("MiniGame", "schemaInfo is null");
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onLaunchFinish(ErrorCode.MAIN.SCHEME_NULL_ERROR.getMonitorStatus(), "schemaInfo is null", null);
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", Integer.parseInt(ErrorCode.MAIN.SCHEME_NULL_ERROR.getCode()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.MiniGame", "rea1op", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error json ex: ");
                    sb2.append(e.getMessage());
                    BdpLogger.e("MiniGame", StringBuilderCache.release(sb2));
                }
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, BdpLoadFailedType.OtherFailed.INSTANCE, "schemaInfo is null", jSONObject);
                return;
            }
            MiniGameInitMgr.INSTANCE.sdkInitFromPreload(PreloadEntryType.Launch.INSTANCE, bdpStartUpParam, schemaInfo2);
            if (TextUtils.isEmpty(schemaInfo2.getAppId())) {
                BdpLogger.e("MiniGame", "scheme is not ok, appId is null");
                C482950Iq2.LIZLLL(schemaInfo2, null, null, null, null, 0L, "fail", "app_id is empty");
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onLaunchFinish(ErrorCode.MAIN.SCHEME_APPID_NULL.getMonitorStatus(), "app_id is empty", null);
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("error_code", Integer.parseInt(ErrorCode.MAIN.SCHEME_APPID_NULL.getCode()));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.MiniGame", "rea1op", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("error json ex: ");
                    sb3.append(e2.getMessage());
                    BdpLogger.e("MiniGame", StringBuilderCache.release(sb3));
                }
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, BdpLoadFailedType.OtherFailed.INSTANCE, "app_id is empty", jSONObject2);
                return;
            }
            final Application hostApplication = HostAppInfoUtil.getHostApplication();
            if (TextUtils.equals(schemaInfo2.getHost().getValue(), "microapp")) {
                i = 1;
            } else {
                i = 2;
            }
            if (schemaInfo2.isUnityGame()) {
                IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
                if (iBdpScGameService != null && iBdpScGameService.enablePreloadFenceDelay()) {
                    ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).tempBlockUnityWebglPreload();
                }
                i = 7;
            }
            C489060Izt.LIZIZ().getClass();
            DisableStateEntity disableStateEntityLIZ = C489060Izt.LIZ(i);
            if (disableStateEntityLIZ != null) {
                BdpLogger.e("MiniGame", "appbrand Disable:", disableStateEntityLIZ.getHintMessage(), disableStateEntityLIZ.getHintUrl());
                if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(hostApplication, str)) {
                    C491400J8t.LIZIZ(hostApplication, disableStateEntityLIZ);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("disable: ");
                sb4.append(disableStateEntityLIZ.getHintMessage());
                C482950Iq2.LIZLLL(schemaInfo2, null, null, null, null, 0L, "fail", StringBuilderCache.release(sb4));
                MiniGameSettings.INSTANCE.updateSettings(false, "miniapp_disable", false, 0L);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("error_code", Integer.parseInt(ErrorCode.MAIN.DEVICE_BLACK_LIST.getCode()));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.MiniGame", "rea1op", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("error json ex: ");
                    sb5.append(e3.getMessage());
                    BdpLogger.e("MiniGame", StringBuilderCache.release(sb5));
                }
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, BdpLoadFailedType.DisableSchema.INSTANCE, "appbrand disable:" + disableStateEntityLIZ.getHintMessage(), jSONObject3);
                return;
            }
            SchemaInfo schemaInfoLIZ = C0IX0.LIZ.LIZ(hostApplication, schemaInfo2);
            bdpStartUpParam.setStartMode("child_single");
            MiniGameStartUpManager.INSTANCE.open(schemaInfoLIZ, bdpStartUpParam, bdpAppStatusListener, jNowDiff);
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Iqn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new SchemaCheckerRequester().LIZ(hostApplication, str, StackUtil.getStackInfoFromThrowable(new Throwable(), 0, 10));
                }
            });
            return;
        }
        String code = ErrorCode.MAIN.SCHEME_NOT_MATCH.getCode();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("schema host is wrong， schema = ");
        sb6.append(str);
        C481550Inm.LIZLLL(null, code, StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("schema host is wrong， schema = ");
        sb7.append(str);
        BdpLogger.e("MiniGame", StringBuilderCache.release(sb7));
        ToastUtils.INSTANCE.showToast(HostAppInfoUtil.getHostApplication(), "参数异常，打开小游戏失败", 1);
    }
}
