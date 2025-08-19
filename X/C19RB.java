package X;

import O.O;
import Y.AObjectS319S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ManifestData;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* renamed from: X.19RB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19RB extends C1IMX {
    public EffectManager a;

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final int liveId() {
        return 1;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final void initHostJsbRegister() {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean isStrictMode() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final void refreshClientABTestValues() throws ExecutionException, InterruptedException {
        ExperimentManager.LJ();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final int appId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String appName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final Context context() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final String getInstallId() {
        return DeviceRegisterManager.getInstallId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final String getNearbyCityCode() {
        return C1006140cBF.LJI();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getServerDeviceId() {
        return DeviceRegisterManager.getDeviceId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final int getTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getVersionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final String getXTTToken() {
        return TTTokenManager.LJFF();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final int hostAppId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isFoldDevice() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    public C19RB() {
        LiveOuterService.LLLLLLIL().LLIILZL();
        C2329561G0p.LIZ.registerResourceFinder();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final int appIcon() {
        LiveHostOuterService.LJ().getAppIcon();
        return R.mipmap.__res_0x7f0e0004;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getDevicePlatform() {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return "Android_Pad";
        }
        return "Android";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final String getPackageName() {
        return AppContextManager.INSTANCE.getApplicationContext().getPackageName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final void initDownloadableModelSupport() {
        if (ServiceManagerExt.getOrNull(IExternalService.class) != null) {
            AVExternalServiceImpl.LIZ().initDownloadableModelSupport();
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final void initDownloadableModelSupportSafely() {
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() != null) {
            companion.getOrNull().initDownloadableModelSupport();
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isBoe() {
        return LiveHostOuterService.LJ().enableBoe();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isNeedProtectUnderage() {
        return LiveHostOuterService.LJ().isNeedProtectUnderage();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean isPpe() {
        return LiveHostOuterService.LJ().enablePpe();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isTransparentStatusBar() {
        if (C14HE.LJIIJJI() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final void linkNSForLive() {
        if (OldPluginService.createIPluginServicebyMonsterPlugin(false) != null) {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).linkNSForLive();
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean userFirstLaunch() {
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        return C1252150ia2.LIZ;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final C933930aIm getCurrentLocation() {
        C933930aIm c933930aIm = new C933930aIm();
        c933930aIm.LIZ = C1006140cBF.LIZJ();
        c933930aIm.LIZIZ = C1006140cBF.LJFF();
        return c933930aIm;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final String getEffectSDKVersion() {
        if (ServiceManagerExt.getOrNull(IExternalService.class) != null) {
            return ((IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)).getEffectSDKVersion();
        }
        return "";
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final C933930aIm getNearByLocation() {
        C933930aIm c933930aIm = new C933930aIm();
        c933930aIm.LIZ = C1006140cBF.LJI();
        String strLJIILJJIL = C1006140cBF.LJIILJJIL();
        if (TextUtils.isEmpty(strLJIILJJIL)) {
            strLJIILJJIL = C1006140cBF.LJFF();
        }
        c933930aIm.LIZIZ = strLJIILJJIL;
        return c933930aIm;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final Interceptor getSandboxInterceptor() {
        if (ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class) != null) {
            return ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class)).getSandboxInterceptor();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final int getUpdateVersionCode() {
        try {
            return ManifestData.getInt(context(), "UPDATE_VERSION_CODE");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv117", "guvecod", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean hasSandboxRecord() {
        if (ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class) != null) {
            return ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class)).hasDevelopModeFileMark();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean isOpSandboxDevMode() {
        if (ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class) != null) {
            return ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class)).isDevelopMode();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final Locale currentLocale() {
        Resources resources = ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getResources();
        if (resources != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                return resources.getConfiguration().getLocales().get(0);
            }
            return resources.getConfiguration().locale;
        }
        return Locale.getDefault();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final C19RC getHostBoeParams() {
        return new C19RC(LocalTest.get().enableBoe(), LocalTest.get().enablePpe(), LocalTest.get().getBoeLane(), LocalTest.get().getPpeLane());
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final HostLargeFontParam getHostLargeFontModeParams() {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            return new HostLargeFontParam(iLargeFontModeServiceLIZ.isViewZoomEnable(), iLargeFontModeServiceLIZ.isLargeFontMode(), iLargeFontModeServiceLIZ.getFontMode().getViewZoom(), iLargeFontModeServiceLIZ.getFontMode().getFontScale());
        }
        return new HostLargeFontParam();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final EffectManager getEffectManager() {
        if (this.a == null) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService == null) {
                ToolsLogUtil.LIZIZ("LiveAppContext, get effect manager wrong, service is null");
                return null;
            }
            iExternalService.abilityService().effectService().buildEffectPlatform(context(), new IAVEffectService.IAVEffectReadyCallback() { // from class: X.0xVU
                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
                public final void finish(Object obj) {
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    C0GU1 c0gu1 = (C0GU1) obj;
                    if (c0gu1 != null) {
                        taskCompletionSource2.trySetResult(c0gu1.getEffectManager());
                    } else {
                        taskCompletionSource2.LIZIZ(new RuntimeException("Decompress failed"));
                    }
                }
            }, new AObjectS319S0100000_28(iExternalService, 5));
            try {
                Task task = taskCompletionSource.getTask();
                task.waitForCompletion();
                if (task.isFaulted()) {
                    ToolsLogUtil.LIZIZ(O.C("So decompress: LiveAppContext, get effect manager wrong, error: ", Log.getStackTraceString(task.getError())));
                } else {
                    this.a = (EffectManager) task.getResult();
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv117", "gefman", "java/lang/InterruptedException", ProfileManager.VERSION);
                ToolsLogUtil.LIZIZ(O.C("So decompress: LiveAppContext, get effect manager wrong, ", e.getMessage(), "at ", Log.getStackTraceString(e)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.a;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final boolean isOscarRun(Context context) {
        return LocalTest.get().isOscarRun(context);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final Map<String, Object> getSettings(List<String> list) {
        if (MainServiceImpl.createIMainServicebyMonsterPlugin(false) != null) {
            return MainServiceImpl.createIMainServicebyMonsterPlugin(false).getSettings(list);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final boolean isMpInSandboxMode(String str) {
        if (ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class) != null) {
            return ((IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(IOpenPlatformDevelopModeService.class)).isSandboxMpInDevelopMode(str);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final void formatEnterDetail(Context context, HashMap<String, String> map) throws NumberFormatException {
        long j;
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        String str = map.get("aid");
        if (str != null && !str.isEmpty()) {
            try {
                j = Long.parseLong(map.get("start_time"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv117", "forendet", "java/lang/Exception", ProfileManager.VERSION);
                j = 0;
            }
            detailFeedParam.setAid(str);
            if (j > 0) {
                C1093580eSH.LIZIZ.LIZLLL().trySaveRecord(str, j);
            }
            detailFeedParam.setEnterFrom(map.get("enter_from"));
            detailFeedParam.logExtra.putAll(map);
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.buildRoute(context);
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.open();
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public final <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z) {
        C0QEZ c0qez = clientABTestKey.LJ;
        if (c0qez != null) {
            try {
                if (c0qez.LIZ == 1 && c0qez.LIZIZ != null) {
                    return (T) ConfigCenter.getInstance().getValueByKey(clientABTestKey.LIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv117", "gcliabtesva", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getClientABTestValue error--msg=");
                sb.append(e.getMessage());
                C1EWF.LIZIZ(6, "LiveAppContext", StringBuilderCache.release(sb));
            }
        }
        return (T) ExperimentManager.getExperimentValue(clientABTestKey.LIZ, clientABTestKey.LIZIZ, clientABTestKey.LIZJ, clientABTestKey.LIZLLL, z);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final Object getUgSettingsByKey(int i, String str) {
        if (LuckyDogSDKApiManager.getInstance() != null) {
            LuckyDogSDKApiManager.getInstance().getClass();
            if (LuckyDogSDKApiManager.LIZIZ() != null) {
                if (i == 0) {
                    LuckyDogSDKApiManager.getInstance().getClass();
                    return LuckyDogSDKApiManager.LIZIZ().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, str);
                }
                if (i == 1) {
                    LuckyDogSDKApiManager.getInstance().getClass();
                    return LuckyDogSDKApiManager.LIZIZ().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, str);
                }
                if (i == 2) {
                    LuckyDogSDKApiManager.getInstance().getClass();
                    return LuckyDogSDKApiManager.LIZIZ().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.POLL, str);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    public final void getUgSettingsByKey(int i, List<String> list, final InterfaceC462501kK interfaceC462501kK) {
        ILuckyDogCommonSettingsService.Channel channel;
        if (interfaceC462501kK == null) {
            C1EWF.LIZIZ(6, "getUgSettingsByKey", "ugSettingCallback is null");
            return;
        }
        if (LuckyDogSDKApiManager.getInstance() != null) {
            LuckyDogSDKApiManager.getInstance().getClass();
            if (LuckyDogSDKApiManager.LIZIZ() != null) {
                if (i == 0) {
                    channel = ILuckyDogCommonSettingsService.Channel.STATIC;
                } else if (i == 1) {
                    channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                } else if (i == 2) {
                    channel = ILuckyDogCommonSettingsService.Channel.POLL;
                } else {
                    interfaceC462501kK.LIZ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUgSettingsByKey channel 0/1/2 is error, channel = ");
                    sb.append(i);
                    C1EWF.LIZIZ(6, "getUgSettingsByKey", StringBuilderCache.release(sb));
                    return;
                }
                LuckyDogSDKApiManager.getInstance().getClass();
                LuckyDogSDKApiManager.LIZIZ().getSettingsByKey(channel, list, new InterfaceC463101kQ() { // from class: X.01kP
                    @Override // X.InterfaceC463101kQ
                    public final void LIZ(Map map) {
                        interfaceC462501kK.LIZ(map);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("success: STATIC callback is success, size = ");
                        sb2.append(map.size());
                        C1EWF.LIZIZ(4, "getUgSettingsByKey", StringBuilderCache.release(sb2));
                    }
                });
                return;
            }
        }
        interfaceC462501kK.LIZ(null);
        C1EWF.LIZIZ(6, "getUgSettingsByKey", "LuckyDogSDKApiManager getSettingsService is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[PHI: r0
      0x0047: PHI (r0v12 T) = (r0v11 T), (r0v15 T) binds: [B:14:0x003b, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.bytedance.android.livehostapi.foundation.IHostContext, com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getHostABValue(java.lang.String r2, java.lang.String r3, T r4, T r5) {
        /*
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = X.C01ZJ.LIZ
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "douyin_enterprise_verify_setting"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService r0 = com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl.LJJJJLL()
            if (r0 == 0) goto L24
            boolean r0 = r0.LJJI()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 != 0) goto L47
        L24:
            return r4
        L25:
            java.lang.String r0 = "poi_local_living_room_close_rights"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.poi.service.IPoiLiveService r0 = com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate.LJIL()
            if (r0 == 0) goto L24
            boolean r0 = r0.LJIIIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 != 0) goto L47
            return r4
        L3e:
            java.util.Map<java.lang.String, java.lang.Object> r0 = X.C01ZJ.LIZ
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L24
            return r0
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19RB.getHostABValue(java.lang.String, java.lang.String, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
