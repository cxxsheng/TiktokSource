package X;

import Y.ACallableS398S0100000_11;
import Y.ARunnableS78S0300000_11;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LanguageUtils;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.HeartBeatPoint;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Irj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC484000Irj implements InterfaceC489530J1o, InterfaceC482120Ioh, C1CDR {
    public boolean isShowingLoadingView;
    public FragmentActivity mActivity;
    public C484670Iso mAppContext;
    public TimeMeter mEntranceClickTimeMeter;
    public long mForegroundTime;
    public boolean mHasActivityStoped;
    public boolean mIsActivityRecreate;
    public long mLaunchCost;
    public LaunchData mLaunchData;
    public long mLaunchDuration;
    public C484070Irq mLaunchProfileTime;
    public long mLaunchStartTime;
    public TimeMeter mLoadStartTime;
    public C484070Irq mLoadingViewShowTimes;
    public long mMicroAppStartShowTimes;
    public MiniGameLaunchViewService mMiniGameLaunchViewService;
    public TimeMeter mOnActivityStartTime;
    public boolean mPluginReadyBeforeOpen;
    public long mPreparePluginCost;
    public SchemaInfo mSchemaEntity;
    public String mStarkTrace;

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ ApplicationInfo getApplicationInfo() {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ File getCacheDir() {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ int getEngineCode() {
        return 0;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ File getExternalCacheDir() {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ File getExternalFilesDir(String str) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ File getFilesDir() {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public C0J50 getMiniAppContainerView() {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ String getPackageCodePath() {
        return null;
    }

    public String getRenderType() {
        return "standard";
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ String getSharedPreferencesName(String str) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ Resources.Theme getTheme(Resources.Theme theme) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext) {
        return false;
    }

    public boolean isShowingVideoAd() {
        return false;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ Boolean onKeyUp(int i, KeyEvent keyEvent) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ void onLowMemory() {
    }

    public void onMemoryWarning(int i) {
    }

    @Override // X.InterfaceC489530J1o
    public void onNewIntent(Intent intent) {
    }

    @Override // X.InterfaceC489530J1o
    public void onPostCreate(Bundle bundle) {
    }

    @Override // X.InterfaceC489530J1o
    public void onStart() {
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ Boolean onTouchEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.InterfaceC489530J1o
    public /* synthetic */ void onTrimMemory(int i) {
    }

    @Override // X.InterfaceC489530J1o
    public void onWindowFocusChanged(boolean z) {
    }

    public FragmentActivity getActivity() {
        return this.mActivity;
    }

    public LaunchData getLaunchData() {
        return this.mLaunchData;
    }

    public long getLaunchDuration() {
        return this.mLaunchDuration;
    }

    public C484670Iso getMiniAppContext() {
        return this.mAppContext;
    }

    public SchemaInfo getSchemaEntity() {
        return this.mSchemaEntity;
    }

    @Override // X.InterfaceC2230901CDd
    public BdpAppContext getAppContext() {
        return getMiniAppContext();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getMiniAppContext().getService(AdContextService.class);
    }

    public LaunchScheduler getLaunchScheduler() {
        return (LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class);
    }

    public String getRouteId() {
        LaunchData launchData = this.mLaunchData;
        if (launchData != null) {
            return launchData.routeId;
        }
        return "";
    }

    @Override // X.InterfaceC489530J1o
    public void onPause() {
        BdpLogger.i("BaseActivityProxy", "onPause");
        ((FavoriteGuideWidget) getMiniAppContext().getService(FavoriteGuideWidget.class)).dismissFavoriteGuide(0);
    }

    public Integer getScreenOrientationFromAppConfig() {
        AppConfig appConfigCache = ((PkgSources) getMiniAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            if ("portrait".equals(appConfigCache.getScreenOrientation())) {
                return 0;
            }
            return 1;
        }
        return null;
    }

    @Override // X.InterfaceC482120Ioh
    public void notOnline() {
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_NotOnline");
        C483410Iqm c483410IqmLIZ = C483410Iqm.LIZ();
        c483410IqmLIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c483410IqmLIZ.LIZ);
        sb.append("/appoffline");
        String strRelease = StringBuilderCache.release(sb);
        ErrorCode.META meta = ErrorCode.META.NOT_ONLINE;
        onLaunchFail("not_online", strRelease, meta.getCode(), meta.getDesc());
    }

    @Override // X.InterfaceC489530J1o
    public void onDestroy() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && (fragmentActivity instanceof ActivityC489520J1n) && ((MiniGameViewService) this.mAppContext.getService(MiniGameViewService.class)).dispatchBdpContextDestroy(((ActivityC489520J1n) this.mActivity).isInHostStack())) {
            return;
        }
        BdpLogger.i("BaseActivityProxy", "onDestroy");
        this.mAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // X.InterfaceC482120Ioh
    public void metaExpired() {
        AppBrandLogger.d("BaseActivityProxy", "metaExpired");
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "qr_code_expired", "qr_code_expired", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!getMiniAppContext().e.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("BaseActivityProxy_MetaExpired");
        C484670Iso c484670Iso = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.QRCODE_EXPIRED;
        C481550Inm.LIZLLL(c484670Iso, meta.getCode(), meta.getDesc());
        runOnUIThreadQuickly(new Runnable() { // from class: X.0Inr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481550Inm.LIZIZ(this.a.getMiniAppContext(), ErrorCode.META.QRCODE_EXPIRED.getCode());
            }
        });
    }

    @Override // X.InterfaceC482120Ioh
    public void mismatchHost() {
        AppBrandLogger.d("BaseActivityProxy", "mismatchHost");
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "mismatch_host", "mismatch_host", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_NotSupport");
        C484670Iso c484670Iso = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.HOST_MISMATCH;
        C481550Inm.LIZLLL(c484670Iso, meta.getCode(), meta.getDesc());
        showUnSupportView(this.mActivity, getMiniAppContext().e.getSchemeInfo().toSchema(), new InterfaceC484080Irr() { // from class: X.0Irl
            @Override // X.InterfaceC484080Irr
            public final void proceed() {
                AbstractC484000Irj abstractC484000Irj = this.LIZ;
                if (abstractC484000Irj.mActivity != null) {
                    C484090Irs.LIZ = "others";
                    C484090Irs.LIZIZ = true;
                    ((LaunchScheduler) abstractC484000Irj.getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "mismatchHost");
                }
            }
        });
    }

    @Override // X.InterfaceC482120Ioh
    public void noPermission() {
        AppBrandLogger.d("BaseActivityProxy", "noPermission ");
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "no_permission", "no_permission", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!getMiniAppContext().e.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_NoPermission");
        C484670Iso c484670Iso = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.PERMISSION_DENY;
        C481550Inm.LIZLLL(c484670Iso, meta.getCode(), meta.getDesc());
        runOnUIThreadQuickly(new Runnable() { // from class: X.0Inq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481550Inm.LIZIZ(this.a.getMiniAppContext(), ErrorCode.META.PERMISSION_DENY.getCode());
            }
        });
    }

    public void setActivityTaskDescription() {
        FragmentActivity fragmentActivity;
        final GameAppInfo gameAppInfo = getMiniAppContext().e;
        if (gameAppInfo != null && (fragmentActivity = this.mActivity) != null) {
            if (((fragmentActivity instanceof ActivityC489520J1n) && ((ActivityC489520J1n) fragmentActivity).isInHostStack()) || ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isViewModeLaunch()) {
                return;
            }
            C1803860wvt c1803860wvt = new C1803860wvt(new InterfaceC1793710wfW<Bitmap>() { // from class: X.0Iru
                @Override // X.InterfaceC1793710wfW
                public final Bitmap fun() {
                    if (!TextUtils.isEmpty(gameAppInfo.getIcon())) {
                        try {
                            byte[] image = ImageUtil.readImage(gameAppInfo.getIcon());
                            if (image != null && image.length > 0) {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(image, 0, image.length);
                            }
                            return null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.BaseActivityProxy$5", "fun", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.stacktrace(6, "BaseActivityProxy", e.getStackTrace());
                            return null;
                        }
                    }
                    return null;
                }
            });
            c1803860wvt.LIZ = ThreadPools.longIO();
            c1803860wvt.LIZIZ = ThreadPools.ui();
            c1803860wvt.LIZ(new AbstractC484300IsD<Bitmap>() { // from class: X.0Irm
                @Override // X.InterfaceC1803900wvx
                public final void onError(Throwable th) {
                    this.LIZIZ.mActivity.setTaskDescription(new ActivityManager.TaskDescription(gameAppInfo.getAppName()));
                }

                @Override // X.InterfaceC1803900wvx
                public final void onSuccess(Object obj) {
                    Bitmap bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        this.LIZIZ.mActivity.setTaskDescription(new ActivityManager.TaskDescription(gameAppInfo.getAppName(), bitmap));
                    } else {
                        onError(new NullPointerException("bitmap == null"));
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC482120Ioh
    public void showNotSupportView() {
        AppBrandLogger.d("BaseActivityProxy", "showNotSupportView");
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "old_js_sdk", "old_js_sdk", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        GameAppInfo gameAppInfo = getMiniAppContext().e;
        if (!gameAppInfo.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_NotSupport");
        C484670Iso c484670Iso = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.JSON_ERROR;
        C481550Inm.LIZLLL(c484670Iso, meta.getCode(), meta.getDesc());
        showUnSupportView(this.mActivity, gameAppInfo.getSchemeInfo().toSchema(), new InterfaceC484080Irr() { // from class: X.0Irk
            @Override // X.InterfaceC484080Irr
            public final void proceed() {
                AbstractC484000Irj abstractC484000Irj = this.LIZ;
                if (abstractC484000Irj.mActivity != null) {
                    C484090Irs.LIZ = "others";
                    C484090Irs.LIZIZ = true;
                    ((LaunchScheduler) abstractC484000Irj.getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "showNotSupportView");
                }
            }
        });
    }

    @Override // X.InterfaceC482120Ioh
    public void offline() {
        AppBrandLogger.d("BaseActivityProxy", BuiltinFetcher.BUILTIN_DIR);
        GameAppInfo gameAppInfo = getMiniAppContext().e;
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "mp_offline", "mp_offline", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!gameAppInfo.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_offline");
        C484670Iso c484670Iso = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.OFFLINE;
        C481550Inm.LIZLLL(c484670Iso, meta.getCode(), meta.getDesc());
        if (this.mActivity != null) {
            C484090Irs.LIZ = "others";
            C484090Irs.LIZIZ = true;
            if (!isHandledAppDisablePage(this.mActivity, gameAppInfo.getSchemeInfo())) {
                BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
                FragmentActivity fragmentActivity = this.mActivity;
                StringBuilder sb = StringBuilderCache.get();
                C483410Iqm c483410IqmLIZ = C483410Iqm.LIZ();
                c483410IqmLIZ.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c483410IqmLIZ.LIZ);
                sb2.append("/appdown");
                sb.append(StringBuilderCache.release(sb2));
                sb.append("?");
                sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                bdpRouterService.jumpToWebView(fragmentActivity, StringBuilderCache.release(sb), this.mActivity.getResources().getString(R.string.__res_0x7f115a45), true);
            }
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, BuiltinFetcher.BUILTIN_DIR);
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onResume() {
        BdpLogger.i("BaseActivityProxy", "onResume");
        ((ShortcutService) getMiniAppContext().getService(ShortcutService.class)).doResumeActivity();
        MiniAppStatusService miniAppStatusService = (MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class);
        C486620Ivx foreBackgroundManager = miniAppStatusService.getForeBackgroundManager();
        GameAppInfo gameAppInfo = getMiniAppContext().e;
        MetaInfo metaInfo = gameAppInfo.getMetaInfo();
        if (!miniAppStatusService.getMiniAppLaunchConfig().isViewModeLaunch()) {
            C0J9U.LJFF(new ARunnableS78S0300000_11(this, metaInfo, gameAppInfo, 0), ThreadPools.longIO(), true);
        }
        FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class);
        if (!(!foreBackgroundManager.LIZIZ) && !feedDirectPlayCardService.getEnterFromFeedDirectPlay()) {
            foreBackgroundManager.LIZJ();
            AppBrandLogger.i("BaseActivityProxy", "resumeWhenForeground");
            ((JsRuntimeService) getMiniAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onBackFromFloatPage", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
            return;
        }
        this.mAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_RESUME);
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).onShow();
        this.mOnActivityStartTime.start();
        C484070Irq c484070Irq = this.mLoadingViewShowTimes;
        if (!c484070Irq.LIZJ) {
            c484070Irq.LIZIZ = SystemClock.elapsedRealtime();
            c484070Irq.LIZJ = true;
        }
        getAdContextService().resetStartTime();
        final BdpAppContext appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        if (!appContext.getAppInfo().isPlayableGame()) {
            C0J9U.LJFF(new Runnable() { // from class: X.0IpK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_enter", appContext, null, null);
                    c473260IaPLIZ.LIZ.kv("launch_type", appContext.getAppInfo().getLaunchType());
                    c473260IaPLIZ.LIZ.kv("is_outer", appContext.getAppInfo().getIsOuter());
                    c473260IaPLIZ.LIZ.kv("enter_type", ((FeedDirectPlayCardService) appContext.getService(FeedDirectPlayCardService.class)).getPlayCardInfo().optString("enter_type"));
                    c473260IaPLIZ.LIZ.addKVJsonObject(((OriginHelper) appContext.getService(OriginHelper.class)).getOriginJson());
                    c473260IaPLIZ.LIZ();
                    ((HeartBeatPoint) appContext.getService(HeartBeatPoint.class)).start();
                }
            }, ThreadPools.longIO(), true);
        }
        if (!this.isShowingLoadingView) {
            C485620IuL.LJIIIIZZ(gameAppInfo, getScreenOrientationFromAppConfig(), "open", null, gameAppInfo.isGame());
            this.mMicroAppStartShowTimes = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onStop() {
        Long longOrNull;
        String strOptString;
        long jLongValue;
        String strOptString2;
        Long longOrNull2;
        String strOptString3;
        BdpLogger.i("BaseActivityProxy", "onStop");
        if (!((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ) {
            BdpLogger.i("BaseActivityProxy", "stopWhenBackground");
            return;
        }
        this.mAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_STOP);
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).onHide();
        if (C484090Irs.LIZIZ && !TextUtils.equals(C484090Irs.LIZ, "others")) {
            C484090Irs.LIZ = "others";
        }
        LoadStateManager loadStateManager = (LoadStateManager) getMiniAppContext().getService(LoadStateManager.class);
        String renderType = getRenderType();
        if (!TextUtils.isEmpty(loadStateManager.getRenderType())) {
            renderType = loadStateManager.getRenderType();
        }
        long jStop = TimeMeter.stop(this.mOnActivityStartTime);
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", jStop);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.ev.AdHostEventHelper", "stayPageEvent", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put ad stay page params error, msg=");
            sb.append(e);
            BdpLogger.e("AdHostEventHelper", StringBuilderCache.release(sb));
        }
        if (schemeInfo != null) {
            JSONObject bdpLog = schemeInfo.getBdpLog();
            if (bdpLog != null && (strOptString3 = bdpLog.optString("cid")) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString3);
            } else {
                longOrNull = null;
            }
            JSONObject adParams = schemeInfo.getAdParams();
            if (adParams == null || (strOptString = adParams.optString("log_extra")) == null) {
                JSONObject bdpLog2 = schemeInfo.getBdpLog();
                if (bdpLog2 != null) {
                    strOptString = bdpLog2.optString("log_extra");
                } else {
                    strOptString = null;
                }
            }
            JSONObject bdpLog3 = schemeInfo.getBdpLog();
            if (bdpLog3 != null && (strOptString2 = bdpLog3.optString("group_id")) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2)) != null) {
                jLongValue = longOrNull2.longValue();
            } else {
                jLongValue = 0;
            }
            if (longOrNull != null && strOptString != null) {
                ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).onAdHostEvent("stay_page", strOptString, longOrNull.longValue(), jLongValue, jSONObject);
            }
        }
        BdpAppContext appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        if (!appContext.getAppInfo().isPlayableGame()) {
            C473260IaP c473260IaP = new C473260IaP("mp_exit", appContext, null, null);
            c473260IaP.LIZ.kv("block_gid", ((DiversionTool) appContext.getService(DiversionTool.class)).getBlockGid());
            c473260IaP.LIZ.kv("exit_type", C484090Irs.LIZ);
            c473260IaP.LIZ.kv("launch_type", appContext.getAppInfo().getLaunchType());
            c473260IaP.LIZ.kv("duration", Long.valueOf(jStop));
            c473260IaP.LIZ.kv("load_state", ((LoadStateManager) appContext.getService(LoadStateManager.class)).getLoadState());
            c473260IaP.LIZ.kv("progress", Integer.valueOf(((LaunchScheduler) appContext.getService(LaunchScheduler.class)).getLaunchProgress()));
            c473260IaP.LIZ.kv("bonus_ad_play_cnt", Integer.valueOf(((AdContextService) appContext.getService(AdContextService.class)).getVideoAdPlayCount()));
            c473260IaP.LIZ.kv("bonus_ad_play_finish_cnt", Integer.valueOf(((AdContextService) appContext.getService(AdContextService.class)).getVideoAdPlayFinishCount()));
            c473260IaP.LIZ.kv("feature", ((AdContextService) appContext.getService(AdContextService.class)).getAdFeature());
            c473260IaP.LIZ.kv("is_outer", appContext.getAppInfo().getIsOuter());
            c473260IaP.LIZ.kv("render_type", renderType);
            c473260IaP.LIZ.kv("enter_type", ((FeedDirectPlayCardService) appContext.getService(FeedDirectPlayCardService.class)).getPlayCardInfo().optString("enter_type"));
            c473260IaP.LIZ.addKVJsonObject(((OriginHelper) appContext.getService(OriginHelper.class)).getOriginJson());
            if (((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).isFromUG(appContext.getAppInfo().getLaunchFrom())) {
                c473260IaP.LIZIZ(1, "growth_deepevent");
            }
            SchemaInfo schemeInfo2 = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null) {
                c473260IaP.LIZIZ(schemeInfo2.getCustomField("bdp_log"), "search_params");
            }
            c473260IaP.LIZ();
            ((HeartBeatPoint) appContext.getService(HeartBeatPoint.class)).stop();
        }
        getAdContextService().initAdCount();
        GameAppInfo gameAppInfo = getMiniAppContext().e;
        if (!gameAppInfo.isGame()) {
            C483990Iri.LIZJ(this.mAppContext, false);
        }
        this.mHasActivityStoped = true;
        C484090Irs.LIZIZ = true;
        C485620IuL.LJIIIIZZ(gameAppInfo, getScreenOrientationFromAppConfig(), "close", ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getStopReason(), gameAppInfo.isGame());
        recordMiniAppUsage(gameAppInfo, this.mMicroAppStartShowTimes);
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setStopReason("");
        C484070Irq c484070Irq = this.mLoadingViewShowTimes;
        if (c484070Irq.LIZJ) {
            c484070Irq.LIZ += SystemClock.elapsedRealtime() - c484070Irq.LIZIZ;
            c484070Irq.LIZJ = false;
        }
        BdpAppMonitor.flush();
        AppBrandLogger.flush();
    }

    @Override // X.InterfaceC489530J1o
    public Boolean setRequestedOrientation(int i) {
        return Boolean.FALSE;
    }

    private void reportInitResult(final SchemaInfo schemaInfo) {
        final long totalDuration = ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).getTotalDuration();
        C0J9U.LJFF(new Runnable() { // from class: X.0Iq1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SchemaInfo schemaInfo2 = schemaInfo;
                String appId = schemaInfo2.getAppId();
                String launchFrom = schemaInfo.getLaunchFrom();
                String scene = schemaInfo.getScene();
                String subScene = MiniAppSchemaParseHelper.INSTANCE.getSubScene(schemaInfo);
                schemaInfo.isGame();
                C482950Iq2.LIZLLL(schemaInfo2, appId, launchFrom, scene, subScene, totalDuration, "success", "success");
            }
        }, ThreadPools.defaults(), true);
    }

    private void runOnUIThreadQuickly(Runnable runnable) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMain();
        builder.head();
        builder.runnable(runnable);
        builder.start();
    }

    public AbstractC484000Irj(C484670Iso c484670Iso) {
        this.mLoadingViewShowTimes = new C484070Irq();
        this.mMicroAppStartShowTimes = 0L;
        this.mHasActivityStoped = false;
        this.mLaunchProfileTime = new C484070Irq();
        this.isShowingLoadingView = true;
        this.mIsActivityRecreate = false;
        this.mPluginReadyBeforeOpen = false;
        this.mPreparePluginCost = -1L;
        this.mLaunchCost = -1L;
        this.mLaunchStartTime = 0L;
        this.mForegroundTime = 0L;
        this.mAppContext = c484670Iso;
        this.mMiniGameLaunchViewService = (MiniGameLaunchViewService) getAppContext().getService(MiniGameLaunchViewService.class);
    }

    @Override // X.InterfaceC482120Ioh
    public void requestAppInfoSuccess(IAppInfo iAppInfo) {
        String strValueOf;
        TimeLogger timeLogger = (TimeLogger) getMiniAppContext().getService(TimeLogger.class);
        String[] strArr = new String[3];
        strArr[0] = "BaseActivityProxy_requestAppInfoSuccess";
        strArr[1] = "getFrom:";
        if (iAppInfo.getMetaInfo() == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(iAppInfo.getMetaInfo().fromType);
        }
        strArr[2] = strValueOf;
        timeLogger.logTimeDuration(strArr);
        GameAppInfo gameAppInfo = this.mAppContext.e;
        this.mMiniGameLaunchViewService.updateGameInfo(new C492880JEl(gameAppInfo.getAppName(), gameAppInfo.getIcon(), gameAppInfo.getLoadingBg(), MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(gameAppInfo.getSchemeInfo())));
        setActivityTaskDescription();
    }

    public void updateProgressTv(int i, int i2) {
        if (this.isShowingLoadingView) {
            this.mMiniGameLaunchViewService.setGameLoadingProgressViewVisibility(i);
            this.mMiniGameLaunchViewService.updateGameLoadProgress(i2);
        }
    }

    private boolean isHandledAppDisablePage(Activity activity, SchemaInfo schemaInfo) {
        if (activity != null && schemaInfo != null) {
            return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(activity, schemaInfo.toSchema());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0(MetaInfo metaInfo, GameAppInfo gameAppInfo) {
        boolean z;
        if (metaInfo != null && metaInfo.isSpecial) {
            z = true;
        } else {
            z = false;
        }
        C483820IrR.LJII(gameAppInfo.getAppId(), getAppContext().getUniqueId(), true, gameAppInfo.isGame(), z);
    }

    public AbstractC484000Irj(C484670Iso c484670Iso, FragmentActivity fragmentActivity) {
        this.mLoadingViewShowTimes = new C484070Irq();
        this.mMicroAppStartShowTimes = 0L;
        this.mHasActivityStoped = false;
        this.mLaunchProfileTime = new C484070Irq();
        this.isShowingLoadingView = true;
        this.mIsActivityRecreate = false;
        this.mPluginReadyBeforeOpen = false;
        this.mPreparePluginCost = -1L;
        this.mLaunchCost = -1L;
        this.mLaunchStartTime = 0L;
        this.mForegroundTime = 0L;
        this.mActivity = fragmentActivity;
        this.mAppContext = c484670Iso;
    }

    public static void recordMiniAppUsage(final GameAppInfo gameAppInfo, final long j) {
        AppBrandLogger.d("BaseActivityProxy", "appid = ", gameAppInfo.getAppId(), "starttime = ", Long.valueOf(j));
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0J7m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (HostAppInfoUtil.getHostApplication() == null) {
                    AppBrandLogger.e("BaseActivityProxy", "recordMiniappUsage context == null");
                    return;
                }
                if (TextUtils.isEmpty(gameAppInfo.getAppId())) {
                    return;
                }
                C491120J7r c491120J7r = new C491120J7r();
                c491120J7r.LIZ = gameAppInfo.getAppId();
                c491120J7r.LIZLLL = gameAppInfo.getScene();
                c491120J7r.LJ = MiniAppSchemaParseHelper.INSTANCE.getSubScene(gameAppInfo.getSchemeInfo());
                long jCurrentTimeMillis = 0;
                if (j != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
                c491120J7r.LIZJ = Long.valueOf(jCurrentTimeMillis);
                c491120J7r.LIZIZ = Long.valueOf(j);
                C0H3S c0h3s = C491150J7u.LIZ.LIZ;
                c0h3s.LIZ();
                ContentValues contentValues = new ContentValues();
                contentValues.put("appID", c491120J7r.LIZ);
                contentValues.put("startTime", c491120J7r.LIZIZ);
                contentValues.put("duration", c491120J7r.LIZJ);
                contentValues.put(Scene.SCENE_SERVICE, c491120J7r.LIZLLL);
                contentValues.put("subScene", c491120J7r.LJ);
                c0h3s.LIZIZ.insert("TB_USAGE_RECODR", null, contentValues);
                c0h3s.LIZIZ();
            }
        });
        c1803860wvt.LIZ = ThreadPools.longIO();
        c1803860wvt.LIZ(null);
    }

    @Override // X.InterfaceC489530J1o
    public void onStartActivityForResult(Intent intent, int i) {
        AppBrandLogger.i("BaseActivityProxy", "onStartActivityForResult");
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppDownloadInstallFail(ErrorCode errorCode, String str) {
        updateProgressTv(8, 0);
        C484670Iso miniAppContext = getMiniAppContext();
        long jStop = TimeMeter.stop(this.mLoadStartTime);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniAppDownloadInstallFail ");
        sb.append(str);
        C482310Ip0.LJJII(miniAppContext, jStop, "download_fail", StringBuilderCache.release(sb), this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!isHandledAppDisablePage(this.mActivity, getMiniAppContext().e.getSchemeInfo())) {
            C481550Inm.LIZJ(getMiniAppContext(), errorCode.getCode(), str);
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        BdpLogger.i("BaseActivityProxy", "onCreate");
        this.mSchemaEntity = schemaInfo;
        this.mLaunchData = launchData;
        this.mOnActivityStartTime = new TimeMeter();
        this.mLaunchStartTime = System.currentTimeMillis();
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("baseActivityProxy onCreate");
        this.mLoadStartTime = TimeMeter.newAndStart();
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLoadStartTime(this.mLoadStartTime);
        initMpValOnCreate(schemaInfo, launchData);
        reportInitResult(schemaInfo);
        this.mMiniGameLaunchViewService = (MiniGameLaunchViewService) getAppContext().getService(MiniGameLaunchViewService.class);
    }

    @Override // X.InterfaceC482120Ioh
    public void requestAppInfoFail(final ErrorCode errorCode, final String str) {
        AppBrandLogger.e("BaseActivityProxy", "requestAppInfoFail ", str, new Throwable());
        C484670Iso miniAppContext = getMiniAppContext();
        long jStop = TimeMeter.stop(this.mLoadStartTime);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAppInfoFail ");
        sb.append(str);
        C482310Ip0.LJJII(miniAppContext, jStop, "meta_request_fail", StringBuilderCache.release(sb), this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!getMiniAppContext().e.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("BaseActivityProxy_requestAppInfoFail", str);
        if (!isHandledAppDisablePage(this.mActivity, getMiniAppContext().e.getSchemeInfo())) {
            runOnUIThreadQuickly(new Runnable() { // from class: X.0Ins
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C481550Inm.LIZJ(this.c.getMiniAppContext(), errorCode.getCode(), str);
                }
            });
        } else {
            if (this.mActivity == null) {
                return;
            }
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "requestAppInfoFail");
        }
    }

    private void initMpValOnCreate(SchemaInfo schemaInfo, LaunchData launchData) throws JSONException {
        int i;
        long jCurrentMillis = TimeMeter.currentMillis();
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getMiniAppContext().getService(MpTimeLineReporterService.class);
        if (launchData != null) {
            this.mPluginReadyBeforeOpen = true;
            long startTimestamp = launchData.getStartTimestamp();
            if (startTimestamp != -1) {
                this.mLaunchCost = TimeMeter.currentMillis() - startTimestamp;
            }
            this.mIsActivityRecreate = launchData.getFromHistory();
            long startUptime = launchData.getStartUptime();
            long startActivityCpuTime = launchData.getStartActivityCpuTime();
            long startActivityTs = launchData.getStartActivityTs();
            TimeLogger timeLogger = (TimeLogger) getMiniAppContext().getService(TimeLogger.class);
            timeLogger.logTimeDuration("open schema:", String.valueOf(startTimestamp - timeLogger.getStartTimeStamp()));
            if (!this.mIsActivityRecreate) {
                jCurrentMillis = launchData.getEntranceClickUptime();
                C484070Irq c484070Irq = this.mLaunchProfileTime;
                if (!c484070Irq.LIZJ) {
                    c484070Irq.LIZIZ = startUptime;
                    c484070Irq.LIZJ = true;
                }
                if (startUptime > 0) {
                    getLaunchScheduler().setLaunchOpenSchemaTime(startUptime);
                }
            } else {
                C484070Irq c484070Irq2 = this.mLaunchProfileTime;
                if (!c484070Irq2.LIZJ) {
                    c484070Irq2.LIZIZ = SystemClock.elapsedRealtime();
                    c484070Irq2.LIZJ = true;
                }
                getLaunchScheduler().setLaunchOpenSchemaTime(SystemClock.elapsedRealtime());
            }
            mpTimeLineReporterService.addPoint("activity_on_create_begin", new ACallableS398S0100000_11(this, 2));
            if (startActivityTs != -1 && startActivityCpuTime != -1) {
                i = 0;
                mpTimeLineReporterService.addPoint("start_activity", startActivityTs, startActivityCpuTime, null);
                mpTimeLineReporterService.onStartActivity();
            } else {
                i = 0;
            }
            ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).startUpAbFlag = i;
            ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).addEvent("startLaunchTime", (startTimestamp - System.currentTimeMillis()) + SystemClock.elapsedRealtime());
            ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).addEvent("startActivityTime", (startActivityTs - System.currentTimeMillis()) + SystemClock.elapsedRealtime());
        } else {
            BdpAppContext appContext = getAppContext();
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 1005);
            JSONObject jSONObjectLIZ = c477550IhK.LIZ();
            C477550IhK c477550IhK2 = new C477550IhK();
            ((ArrayMap) c477550IhK2.LIZIZ).put("scheme", schemaInfo.toSchema());
            C486640Ivz.LIZ(appContext, schemaInfo, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
        }
        this.mEntranceClickTimeMeter = TimeMeter.newAndStart(jCurrentMillis);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setMglPluginReadyBeforeOpen(this.mPluginReadyBeforeOpen);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLaunchProfileTime(this.mLaunchProfileTime);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setEntranceClickMeterTime(this.mEntranceClickTimeMeter);
    }

    @Override // X.InterfaceC489530J1o
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        BdpLogger.d("BaseActivityProxy", "requestCode", Integer.valueOf(i));
        BdpLogger.logOrToast("BaseActivityProxy", "please use AuthorizeManager.requestSystemPermission()");
    }

    private void showUnSupportView(Activity activity, String str, InterfaceC484080Irr interfaceC484080Irr) {
        if (activity == null || TextUtils.isEmpty(str) || !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(activity, str)) {
            BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/obj/unsupported.html?");
            sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            bdpRouterService.jumpToWebView(activity, StringBuilderCache.release(sb), "", true);
        }
        interfaceC484080Irr.proceed();
    }

    private void onLaunchFail(String str, String str2, final String str3, String str4) {
        AppBrandLogger.i("BaseActivityProxy", "launchFail resultType", str);
        C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), str, str4, this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!getMiniAppContext().e.isGame()) {
            C483990Iri.LIZIZ(this.mAppContext, TimeMeter.stop(this.mLoadStartTime));
        }
        C481550Inm.LIZLLL(this.mAppContext, str3, str4);
        if (TextUtils.isEmpty(str2)) {
            runOnUIThreadQuickly(new Runnable() { // from class: X.0Irp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C481550Inm.LIZIZ(this.b.getMiniAppContext(), str3);
                }
            });
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (!isHandledAppDisablePage(activity, getMiniAppContext().e.getSchemeInfo())) {
            BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("?");
            sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            bdpRouterService.jumpToWebView(activity, StringBuilderCache.release(sb), "", true);
        }
        C484090Irs.LIZ = "others";
        C484090Irs.LIZIZ = true;
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "not_online");
    }
}
