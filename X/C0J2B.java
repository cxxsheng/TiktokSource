package X;

import Y.AObjectS493S0100000_11;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import Y.ARunnableS39S1000000_11;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.local.pluginloader.PluginLoader;
import com.byted.mgl.merge.local.pluginloader.PluginLogger;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted;
import com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt;
import com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard;
import com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeCtrlManager;
import com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.LaunchThreadPool;
import com.bytedance.minigame.merge.appbase.base.utils.EventHelper;
import com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.monitor.MiniGameIdleManager;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.page.MiniAnchorView;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.service.autojump.MiniGameAutoJumpService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.SafeBundle;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0J2B, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J2B extends AbstractC484000Irj implements DialogInterface.OnDismissListener, C0J3W, C0JSZ, IInterrupted, InterfaceC473960IbX, VolumeCtrlInterface {
    public String bubbleKey;
    public String coldLaunchRouteId;
    public BdpAwemeService.JsEventCallback couponJsEventCallback;
    public boolean isCoverByTransparentActivity;
    public boolean isFirstFramePaint;
    public boolean isFirstResume;
    public boolean isLightBackgroundPre;
    public boolean isResume;
    public C0JSS keyboardHeightProvider;
    public int mAdInterrupt;
    public boolean mAnchorInflate;
    public MiniAnchorView mAnchorView;
    public String mAnimation;
    public AudioManager mAudioManager;
    public FrameLayout mBannerAdContainer;
    public final C0J5D mContainerViewCallback;
    public int mGameInterrupt;
    public AbsGameLiveService mGameLiveService;
    public AbsBdpTitleBar mGameTitleBar;
    public BdpAppStatusListener mHostStatusListener;
    public boolean mIsMenuBtnEnable;
    public boolean mIsRunningKeyboardInputViewAnimation;
    public int mKeyboardHeight;
    public C489910J3a mKeyboardInputView;
    public boolean mLastKeyboardActive;
    public final BdpAppStatusListener mProxyStatusListener;
    public Runnable mRemoveLoadingLayoutRunnable;
    public C0J5K mRootLayout;
    public C305640Brj mVConsolePerformanceTv;
    public VolumeCtrlManager mVolumeCtrlMgr;

    public static /* synthetic */ void lambda$abandonAudioFocus$13(int i) {
    }

    public static /* synthetic */ void lambda$requestAudioFocus$12(int i) {
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getExternalCacheDir() {
        return null;
    }

    public int getRole() {
        return 0;
    }

    public Bitmap getSnapshot(boolean z) {
        return null;
    }

    @Override // X.C1CDR
    public ViewGroup getVideoAdContainer() {
        return null;
    }

    public boolean isValid() {
        return true;
    }

    public void onDOMReady() {
    }

    public void onEnvironmentReady() {
    }

    public void onFirstContentfulPaint(long j) {
    }

    public void onFirstScreenPaint(long j) {
    }

    public void onProgressChanged(int i) {
    }

    public void onStartLaunch(boolean z) {
    }

    public void onUpdateMiniAppLaunchConfig() {
    }

    @Override // X.InterfaceC489530J1o
    public void onUserInteraction() {
    }

    public void postError(String str) {
    }

    @Override // X.C1CDR
    public ViewGroup getBannerAdContainer() {
        return this.mBannerAdContainer;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public C0J50 getMiniAppContainerView() {
        return this.mRootLayout;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStop() {
        super.onStop();
    }

    private TextWatcher getTextWatcher() {
        return new TextWatcher() { // from class: X.0J2E
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("value", this.a.mKeyboardInputView.a.getText());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.MiniGameActivityProxy$4", "otecha1", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "MiniGameActivityProxy", e.getStackTrace());
                }
                ((JsRuntimeService) this.a.getMiniAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardInput", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firstFramePaint$2() {
        this.mVolumeCtrlMgr.onAppReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        this.keyboardHeightProvider.LIZJ();
    }

    public void doResume() {
        this.mVolumeCtrlMgr.onAppResume(this.mActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$15() {
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onWindowFocusChanged$18() {
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitorFirstPaint$16() {
        removeLoadingLayout();
        initAnchor();
        this.mRemoveLoadingLayoutRunnable = null;
    }

    private void stopMonitorFirstPaint() {
        Runnable runnable = this.mRemoveLoadingLayoutRunnable;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
            this.mRemoveLoadingLayoutRunnable = null;
        }
    }

    public void abandonAudioFocus() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.mAudioManager, new AudioManager.OnAudioFocusChangeListener() { // from class: X.0J3D
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                C0J2B.lambda$abandonAudioFocus$13(i);
            }
        });
    }

    public void doPause() throws JSONException {
        this.mVolumeCtrlMgr.onAppPause(this.mActivity);
        hideKeyboardInputWithoutAnimation();
    }

    @Override // X.InterfaceC489530J1o
    public void onAttachedToWindow() {
        BdpLogger.i("MiniGameActivityProxy", "mgl--- onAttachedToWindow");
    }

    private synchronized AbsGameLiveService ensureLiveService() {
        if (this.mGameLiveService == null) {
            this.mGameLiveService = (AbsGameLiveService) getMiniAppContext().getService(IGameLiveService.class);
        }
        return this.mGameLiveService;
    }

    private void initGameHealth() {
        if (this.mActivity != null && this.mRootLayout != null) {
            LaunchThreadPool.getInst().execute(new ARunnableS347S0100000_11(this, 2));
        }
    }

    private void initLoadingLayout() {
        BdpLogger.d("MiniGameActivityProxy", "initLoadingLayout ");
        this.mMiniGameLaunchViewService.addLaunchLoadingView(this.mRootLayout);
        BdpThreadUtil.runOnWorkThread(new ARunnableS347S0100000_11(this, 18));
    }

    private void initTeenMode() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, (AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class), 13));
    }

    private boolean isInHostStack() {
        FragmentActivity activity = getActivity();
        if (activity instanceof ActivityC489520J1n) {
            return ((ActivityC489520J1n) activity).isInHostStack();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firstFramePaint$1() {
        initKeyBoardInputView();
        this.mVolumeCtrlMgr.initController(GameVolController.tryNewInst(getMiniAppContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initLoadingLayout$11() {
        C492890JEm c492890JEmLIZ = C457000HpH.LIZ(getAppContext());
        if (this.isShowingLoadingView && c492890JEmLIZ != null) {
            this.mMiniGameLaunchViewService.showRightAgeImgTips(this.mActivity, c492890JEmLIZ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerCouponLynx$3() {
        ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).onCouponPageClose(getAppContext().getAppInfo().getAppId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$releaseFeedVideo$7() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS347S0100000_11(new IpcBaseCallback() { // from class: X.0J38
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                this.LIZ.lambda$releaseFeedVideo$6(i, str, (Long) obj);
            }
        }, 59));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeLoadingLayout$17() {
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).refreshBoxGuide(true);
    }

    private void onAppLaunch() {
        if (!this.isShowingLoadingView) {
            ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendHotAppLaunchTask().start();
        }
    }

    private void unregisterCouponLynx() {
        if (this.couponJsEventCallback != null) {
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", false, this.couponJsEventCallback);
            this.couponJsEventCallback = null;
        }
    }

    @Override // X.AbstractC484000Irj
    public boolean isShowingVideoAd() {
        return ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).isShowingVideoAd();
    }

    public boolean isVConsoleSwitchOn() {
        return ((DebugWebViewControl) getMiniAppContext().getService(DebugWebViewControl.class)).isVConsoleSwitchOn();
    }

    public void removeLoadingLayout() {
        this.isShowingLoadingView = false;
        this.mMiniGameLaunchViewService.removeLaunchLoadingView(new InterfaceC492980JEv() { // from class: X.0J3M
            @Override // X.InterfaceC492980JEv
            public final void finish() {
                this.LIZ.lambda$removeLoadingLayout$17();
            }
        });
        this.mIsMenuBtnEnable = true;
    }

    public void startMonitorFirstPaint() {
        if (getMiniAppContext().e.isLocalTest()) {
            BdpPool.cancelRunnable(this.mRemoveLoadingLayoutRunnable);
            ARunnableS347S0100000_11 aRunnableS347S0100000_11 = new ARunnableS347S0100000_11(this, 15);
            this.mRemoveLoadingLayoutRunnable = aRunnableS347S0100000_11;
            BdpPool.postMain(ImSdkSlowDbOpCostLimitSettings.DEFAULT, aRunnableS347S0100000_11);
        }
    }

    private void hideKeyboardInputViewWithAnimation() {
        C489910J3a c489910J3a;
        if (!this.mIsRunningKeyboardInputViewAnimation && (c489910J3a = this.mKeyboardInputView) != null && c489910J3a.getVisibility() != 8) {
            this.mIsRunningKeyboardInputViewAnimation = true;
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setFillBefore(true);
            alphaAnimation.setDuration(200L);
            alphaAnimation.setAnimationListener(new AnimationAnimationListenerC489890J2y(this));
            this.mKeyboardInputView.startAnimation(alphaAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAnchor() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity == null || this.mAnchorInflate) {
            return;
        }
        this.mAnchorInflate = true;
        ViewStub viewStub = (ViewStub) fragmentActivity.findViewById(R.id._4l2_res_0x7f0ac68d);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d258c);
            MiniAnchorView miniAnchorView = (MiniAnchorView) viewStub.inflate();
            this.mAnchorView = miniAnchorView;
            if (miniAnchorView != null) {
                miniAnchorView.setAppContext(getAppContext());
                this.mAnchorView.LJI();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initGameHealth$10() {
        ((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).init(this.mActivity, new C0J35((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class), getMiniAppContext()));
        initTeenMode();
        ((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).setupPolling();
    }

    private void onGameEnter() {
        ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).onGameEnter(getAppContext().getAppInfo().getAppId(), getAppContext().getAppInfo().getLaunchFrom(), this.bubbleKey);
    }

    private void registerCouponLynx() {
        if (this.couponJsEventCallback != null) {
            return;
        }
        this.couponJsEventCallback = new BdpAwemeService.JsEventCallback() { // from class: X.0J3C
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                this.LIZ.lambda$registerCouponLynx$4(str, jSONObject);
            }
        };
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", true, this.couponJsEventCallback);
    }

    private void releaseFeedVideo() {
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("bdp_open_game_release_video");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS347S0100000_11(new IpcBaseCallback() { // from class: X.0J37
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public final void onResponse(int i, String str, Object obj) {
                    this.LIZ.lambda$releaseFeedVideo$5(i, str, (Long) obj);
                }
            }, 60));
        } else {
            BdpPool.postMain(1000L, new ARunnableS347S0100000_11(this, 0));
        }
    }

    public void firstFramePaintKeyEvent() {
        ((GameTimeline) getMiniAppContext().getService(GameTimeline.class)).fp(this.coldLaunchRouteId, System.currentTimeMillis());
        statShowFirstPageEvent(getAppContext().getAppInfo().getSchemeInfo());
    }

    @Override // com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface
    public int getVolumeStreamType() {
        int innerVolStreamType = this.mVolumeCtrlMgr.getInnerVolStreamType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolumeStreamType");
        sb.append(innerVolStreamType);
        BdpLogger.d("MiniGameActivityProxy", StringBuilderCache.release(sb));
        return innerVolStreamType;
    }

    public void initVConsoleViews() {
        if (isVConsoleSwitchOn() && this.mActivity != null) {
            DebugWebViewControl debugWebViewControl = (DebugWebViewControl) getMiniAppContext().getService(DebugWebViewControl.class);
            debugWebViewControl.initVConsoleViews(getMiniAppContainerView(), new FrameLayout.LayoutParams(-1, -1));
            FixAndroidWebviewKeyBoard.assistActivity(this.mActivity, debugWebViewControl.getWebView());
        }
    }

    public void miniAppInstallSuccess() {
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxy_miniAppInstallSuccess");
        updateScreenOrientation(getMiniAppContext().e.isLandScape());
    }

    @Override // X.C1CDR
    public void onCloseVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mAdInterrupt);
    }

    @Override // X.C1CDR
    public void onShowVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).stop();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(new IInterrupted.Stub() { // from class: X.0J3P
            @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted.Stub, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
            public final boolean isValid() {
                return this.a.isShowingVideoAd();
            }

            {
                super(1);
            }
        }, this.mAdInterrupt);
    }

    private void initKeyBoardInputView() {
        BdpLogger.d("MiniGameActivityProxy", "initKeyBoardInputView ");
        this.mKeyboardInputView = new C489910J3a(this.mActivity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C496360JRv.LJII(this.mActivity), -2);
        layoutParams.gravity = 80;
        this.mKeyboardInputView.setVisibility(8);
        this.mRootLayout.addView(this.mKeyboardInputView, layoutParams);
        if (this.mKeyboardInputView.getEditText() != null) {
            this.mKeyboardInputView.setTextChangedListener(getTextWatcher());
        }
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).setRootViewRenderComplete();
    }

    private void overrideActivityExitAnimation() {
        int i;
        if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            if (getMiniAppContainerView() != null) {
                C491450J8y.LIZ(getActivity());
                return;
            } else {
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).overridePendingTransition(this.mActivity, R.anim.mgl_i_slide_none, R.anim.minigame_microapp_i_slide_in_bottom, 4, "game");
                return;
            }
        }
        BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
        FragmentActivity fragmentActivity = this.mActivity;
        if (!TextUtils.isEmpty(this.mAnimation) && this.mAnimation.equals(SchemaInfo.Animation.LEVEL.getValue())) {
            i = R.anim.minigame_microapp_i_slide_out_right;
        } else {
            i = R.anim.minigame_microapp_i_slide_in_bottom;
        }
        bdpGameHostBaseUIService.overridePendingTransition(fragmentActivity, R.anim.mgl_i_slide_none, i, 2, "game");
    }

    private void requestAudioFocus() {
        boolean z;
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        C0J5K c0j5k = this.mRootLayout;
        if (c0j5k != null && !c0j5k.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (zIsLaunchWithFloatStyle && z) {
            return;
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) HostAppInfoUtil.getHostApplication().getSystemService("audio");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.mAudioManager, new AudioManager.OnAudioFocusChangeListener() { // from class: X.0J3H
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                C0J2B.lambda$requestAudioFocus$12(i);
            }
        }, 3, 3);
    }

    public void hideKeyboardInputWithoutAnimation() throws JSONException {
        C489910J3a c489910J3a = this.mKeyboardInputView;
        if (c489910J3a != null && c489910J3a.getVisibility() != 8) {
            C496460JSf.LIZIZ(this.mKeyboardInputView.a, this.mActivity);
            this.mKeyboardInputView.setVisibility(8);
            BdpLogger.i("MiniGameActivityProxy", "keyboardInputView not null");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("value", this.mKeyboardInputView.a.getText().toString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.min30", "hikeyinpwitani", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "MiniGameActivityProxy", e.getStackTrace());
            }
            ((JsRuntimeService) getMiniAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onKeyboardComplete", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onBackPressed() {
        if (!dispatchBackPress()) {
            ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setStopReason("backpress");
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).beforeBackGround(100);
            BdpLogger.i("MiniGameActivityProxy", "onBackPressed");
            if (this.isShowingLoadingView) {
                this.mStarkTrace = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
            }
            ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).setExitReason(ExitReason.ANDROID_PHYSICAL_BACK_BTN, "");
            tryFinishApp(100);
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onDestroy() {
        super.onDestroy();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onDestroyActivity();
        C482310Ip0.LJJJJIZL(getAppContext(), "micro game onDestroy called");
        C0JSS c0jss = this.keyboardHeightProvider;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0jss);
        }
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mGameInterrupt);
        ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).setAbsGameTitleBar(null);
        ((MiniGameMenuToastService) getAppContext().getService(MiniGameMenuToastService.class)).stopListen();
        unregisterCouponLynx();
    }

    private boolean dispatchBackPress() {
        if (((GameAdManagerService) getMiniAppContext().getService(GameAdManagerService.class)).onBackPressed()) {
            BdpLogger.i("MiniGameActivityProxy", "GameAdManagerService interceptBackPress exitType:", 100);
            return true;
        }
        if (((ModalWebViewControl) getMiniAppContext().getService(ModalWebViewControl.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxy", "ModalWebViewControl interceptBackPress exitType:", 100);
            return true;
        }
        if (((ApiPermissionManager) getMiniAppContext().getService(ApiPermissionManager.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxy", "ApiPermissionManager interceptBackPress exitType:", 100);
            return true;
        }
        if (((ExitPopupCtxService) getMiniAppContext().getService(ExitPopupCtxService.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxy", "ExitPopupCtxService interceptBackPress exitType:", 100);
            return true;
        }
        if (!((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).onBackPressed(100)) {
            return false;
        }
        BdpLogger.i("MiniGameActivityProxy", "MoreGameManager interceptBackPress exitType:", 100);
        return true;
    }

    private void initTitleBar() {
        BdpLogger.d("MiniGameActivityProxy", "initTitleBar ");
        this.mGameTitleBar = MiniGameTitleBarKt.initTitleBarV2(getMiniAppContext(), this.mRootLayout, new AObjectS493S0100000_11(this, 3));
        AppConfig appConfigCache = ((PkgSources) getMiniAppContext().getService(PkgSources.class)).getAppConfigCache();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appConfig = ");
        sb.append(appConfigCache);
        sb.append(" when initTitleBar");
        BdpLogger.d("MiniGameActivityProxy", StringBuilderCache.release(sb));
        boolean zEquals = "light".equals(MiniGameUIExperiment.LIZ().LIZ());
        if (appConfigCache != null) {
            zEquals = "light".equals(appConfigCache.getMenuBarTheme(MiniGameUIExperiment.LIZ().LIZ()));
        }
        this.mGameTitleBar.setLightBackground(zEquals);
        this.isLightBackgroundPre = zEquals;
        this.mRootLayout.addView(this.mGameTitleBar.getRootView());
        BdpTitleBarService bdpTitleBarService = (BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class);
        FragmentActivity fragmentActivity = this.mActivity;
        BdpTitleBarService.Companion companion = BdpTitleBarService.Companion;
        AbsBdpTitleBar absBdpTitleBar = this.mGameTitleBar;
        companion.getClass();
        bdpTitleBarService.observeState(fragmentActivity, BdpTitleBarService.Companion.LIZ(absBdpTitleBar));
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onPause() throws JSONException {
        this.isResume = false;
        if (isShowingVideoAd()) {
            ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        }
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).unsubscribe();
        super.onPause();
        BdpLogger.d("MiniGameActivityProxy", "onPause ");
        C0JSS c0jss = this.keyboardHeightProvider;
        if (c0jss != null) {
            ((ArrayList) c0jss.LIZ).remove(this);
        }
        if (!((MiniGameAutoJumpService) getMiniAppContext().getService(MiniGameAutoJumpService.class)).needInterceptOnPause()) {
            ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).onPause();
        }
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onPauseActivity();
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && fragmentActivity.isFinishing()) {
            ((GameButtonManager) getMiniAppContext().getService(GameButtonManager.class)).set(null);
            ((GameBannerManager) getMiniAppContext().getService(GameBannerManager.class)).set(null);
        }
        notifyMinigameStatusChange(getAppContext().getAppInfo());
        try {
            abandonAudioFocus();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.min30", "opau", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameActivityProxy", "Abandon Audio Focus error");
        }
        ((GamePerfCollector) getMiniAppContext().getService(GamePerfCollector.class)).onPagePause(getRouteId());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ed  */
    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws org.json.JSONException {
        /*
            r6 = this;
            r5 = 1
            r6.isResume = r5
            super.onResume()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService> r0 = com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService r0 = (com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService) r0
            r0.subscribe()
            boolean r0 = r6.isShowingVideoAd()
            if (r0 == 0) goto L2a
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService> r0 = com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService r0 = (com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService) r0
            r0.stop()
        L2a:
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r2 = 0
            java.lang.String r0 = "onResume"
            r1[r2] = r0
            java.lang.String r4 = "MiniGameActivityProxy"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r4, r1)
            X.0Iso r0 = r6.getMiniAppContext()
            com.bytedance.minigame.merge.appbase.core.GameAppInfo r3 = r0.e
            java.lang.String r0 = "DISABLE_GAME_RESTART_NEW_TYPE_UNEXCEPT_NATIVE"
            org.json.JSONObject r1 = X.C472780IZd.LIZIZ(r0)
            if (r1 == 0) goto L5f
            java.lang.String r0 = "enable"
            boolean r0 = r1.optBoolean(r0, r5)
            if (r0 != 0) goto L5f
            com.bytedance.bdp.appbase.service.protocol.launch.RestartABHelper r0 = com.bytedance.bdp.appbase.service.protocol.launch.RestartABHelper.INSTANCE
            r0.getClass()
            kotlin.Lazy r0 = com.bytedance.bdp.appbase.service.protocol.launch.RestartABHelper.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Led
        L5f:
            com.tt.miniapp.container.LaunchData r0 = r6.getLaunchData()
            boolean r0 = r0.getRestartWithExistActivity()
            if (r0 == 0) goto Led
            boolean r0 = r6.isFirstResume
            if (r0 == 0) goto Led
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r0 = "restart do not update updateScreenOrientation"
            r1[r2] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r4, r1)
        L76:
            X.0J50 r0 = r6.getMiniAppContainerView()
            if (r0 == 0) goto L7f
            r0.LJII()
        L7f:
            X.0JSS r0 = r6.keyboardHeightProvider
            if (r0 == 0) goto L86
            r0.LIZ(r6)
        L86:
            X.0Iso r1 = r6.getMiniAppContext()
            java.lang.Class<com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService> r0 = com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService r0 = (com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService) r0
            r0.onResume()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.minigame.merge.miniapp.ad.GameAdManagerService> r0 = com.minigame.merge.miniapp.ad.GameAdManagerService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.ad.GameAdManagerService r0 = (com.minigame.merge.miniapp.ad.GameAdManagerService) r0
            r0.onResumeActivity()
            r6.notifyMinigameStatusChange(r3)
            java.util.concurrent.ExecutorService r3 = com.bytedance.bdp.appbase.base.bdptask.BdpPool.getIOExecutor()
            Y.ARunnableS347S0100000_11 r1 = new Y.ARunnableS347S0100000_11
            r0 = 20
            r1.<init>(r6, r0)
            r3.execute(r1)
            X.0Iso r1 = r6.getMiniAppContext()
            java.lang.Class<com.minigame.merge.miniapp.game.more.MoreGameManager> r0 = com.minigame.merge.miniapp.game.more.MoreGameManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.game.more.MoreGameManager r0 = (com.minigame.merge.miniapp.game.more.MoreGameManager) r0
            r0.refreshBoxGuide(r2)
            com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeCtrlManager r1 = r6.mVolumeCtrlMgr
            androidx.fragment.app.FragmentActivity r0 = r6.mActivity
            r1.onAppResume(r0)
            r6.hideKeyboardInputWithoutAnimation()
            androidx.fragment.app.FragmentActivity r1 = r6.mActivity
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r6.getAppContext()
            X.C489540J1p.LIZ(r1, r0)
            X.0Iso r1 = r6.getMiniAppContext()
            java.lang.Class<com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector> r0 = com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector r1 = (com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector) r1
            java.lang.String r0 = r6.getRouteId()
            r1.onPageResume(r0)
            r6.isFirstResume = r2
            return
        Led:
            boolean r0 = r6.isShowingVideoAd()
            if (r0 != 0) goto L76
            boolean r0 = r3.isLandScape()
            r6.updateScreenOrientation(r0)
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J2B.onResume():void");
    }

    public void firstFramePaint() throws JSONException {
        this.isFirstFramePaint = true;
        miniAppDownloadInstallProgress(100);
        this.mProxyStatusListener.onCustomEvent("key_app_on_fp", null);
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).onLoadGameJsSuccess();
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnGameRendered();
        ((MarkHelper) getMiniAppContext().getService(MarkHelper.class)).sendMarkSize();
        if (!((FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            ((GameGiftService) getMiniAppContext().getService(GameGiftService.class)).initFloatBall(this.mRootLayout);
        } else {
            ((GameGiftService) getMiniAppContext().getService(GameGiftService.class)).initRoot(this.mRootLayout);
        }
        BdpLogger.i("MiniGameActivityProxy", "check live");
        IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getMiniAppContext().getService(IGameLiveServiceV2.class);
        if (iGameLiveServiceV2.shouldUseNewGameLiveService()) {
            iGameLiveServiceV2.onFirstPaint();
        } else {
            ensureLiveService().onTimeToCheckLive(1);
        }
        BdpPool.runOnMain(new Runnable() { // from class: X.0J2L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchAlgorithmException {
                ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).preload(HostAppInfoUtil.getHostApplication(), this.a.getMiniAppContext());
                ((FavoriteGuideWidget) this.a.getMiniAppContext().getService(FavoriteGuideWidget.class)).preload(HostAppInfoUtil.getHostApplication());
                ((RevisitService) this.a.getMiniAppContext().getService(RevisitService.class)).preload(HostAppInfoUtil.getHostApplication());
                ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).recordLoginTime(this.a.getAppContext());
            }
        });
        ((AnnouncementService) getMiniAppContext().getService(AnnouncementService.class)).setFirstFrameReady(true);
        stopMonitorFirstPaint();
        ((GameTimeline) getMiniAppContext().getService(GameTimeline.class)).fp(this.coldLaunchRouteId, System.currentTimeMillis());
        if (getActivity() != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS39S1000000_11(getActivity().getClass().getSimpleName(), 2));
        }
        if (C482810Ipo.LIZ()) {
            BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 23));
        }
        BdpPool.postMain(new ARunnableS347S0100000_11(this, 25));
        ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).addEvent("stopLaunchTime");
        ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).endAutoTest();
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("TTAppbrandGameActivity_doraFirstFrame");
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).onFirstPaint();
        removeLoadingLayout();
        C485620IuL.LJIIIIZZ(getMiniAppContext().e, getScreenOrientationFromAppConfig(), "open", null, true);
        this.mMicroAppStartShowTimes = System.currentTimeMillis();
        statShowFirstPageEvent(getAppContext().getAppInfo().getSchemeInfo());
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new ARunnableS347S0100000_11(this, 26));
        }
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnGameFirstPaint();
        initGameHealth();
        notifyMinigameStatusChange(getAppContext().getAppInfo());
        ((AwemeFeedWidgetService) getAppContext().getService(AwemeFeedWidgetService.class)).firstPaintShow();
        ((MiniGameMenuToastService) getAppContext().getService(MiniGameMenuToastService.class)).startListen();
        ((LaunchTaskOptService) getAppContext().getService(LaunchTaskOptService.class)).onFp();
        ((MiniGameIdleManager) getAppContext().getService(MiniGameIdleManager.class)).startGameIdleService();
        C0J50 miniAppContainerView = getMiniAppContainerView();
        miniAppContainerView.getClass();
        BdpPool.runOnMain(new ARunnableS347S0100000_11(miniAppContainerView, 30));
        ((ShareService) getAppContext().getService(ShareService.class)).registerScreenshotObserver();
        ((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).tryStartCast();
        ((PreloadManager) getAppContext().getService(PreloadManager.class)).preloadMdl();
        releaseFeedVideo();
        if (((Boolean) MiniGameNextProcessOptAB.LIZ.getValue()).booleanValue() && ((Boolean) MiniGameNextProcessOptAB.LIZIZ.getValue()).booleanValue()) {
            C485620IuL.LJIIIZ(PageSessionHandleDelay.DEFAULT);
        }
        registerCouponLynx();
        onGameEnter();
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppDownloadInstallProgress(int i) {
        updateProgressTv(0, i);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTeenMode$9(AwemeMainIpcProvider awemeMainIpcProvider) {
        awemeMainIpcProvider.getTeenMode(getAppContext().getAppInfo().getAppId(), new IpcBaseCallback() { // from class: X.0J3L
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                this.LIZ.lambda$initTeenMode$8(i, str, (Boolean) obj);
            }
        });
    }

    public void addKeyBoardTextChangeListener(TextWatcher textWatcher) {
        C489910J3a c489910J3a = this.mKeyboardInputView;
        if (c489910J3a != null && c489910J3a.getEditText() != null && textWatcher != null) {
            this.mKeyboardInputView.setTextChangedListener(textWatcher);
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onConfigurationChanged(Configuration configuration) {
        MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.onConfigurationChanged(configuration);
        }
        ((ScreenOrientationService) getAppContext().getService(ScreenOrientationService.class)).onScreenOrientationChanged();
    }

    public void onJsCoreLoadSuccess(TimeMeter timeMeter) {
        LaunchThreadPool.getInst().execute(new ARunnableS150S0200000_11(this, timeMeter, 8));
        BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0J36
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.initVConsoleViews();
            }
        });
    }

    public void updateScreenOrientation(boolean z) {
        if (this.mActivity == null) {
            return;
        }
        if (z) {
            C496360JRv.LJIJI(0, this.mActivity, getMiniAppContext());
        } else {
            C496360JRv.LJIJI(1, this.mActivity, getMiniAppContext());
        }
    }

    private void notifyMinigameStatusChange(IAppInfo iAppInfo) throws JSONException {
        if (this.isFirstFramePaint) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("gameName", iAppInfo.getAppName());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.min30", "nomin2stacha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String appId = iAppInfo.getAppId();
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485730IuW(!this.isResume ? 1 : 0, appId, jSONObject));
        }
    }

    public void onContinue(int i) {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterForeground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterForeground();
        doResume();
        MiniGameEventBridge.INSTANCE.onGameDoResume(getAppContext().getAppInfo().getAppId());
        ensureLiveService().onGameResumed(i);
    }

    public void onInterrupt(int i) throws JSONException {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterBackground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterBackground();
        doPause();
        MiniGameEventBridge.INSTANCE.onGameDoPause(getAppContext().getAppInfo().getAppId());
        ensureLiveService().onGamePaused(i);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (isShowingVideoAd()) {
                C489540J1p.LIZ(this.mActivity, getAppContext());
            } else {
                BdpPool.postMain(1000L, new ARunnableS347S0100000_11(this, 19));
            }
        }
        this.mVolumeCtrlMgr.onWindowFocusChanged(z);
    }

    @Override // com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface
    public void setVolumeStreamType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolumeStreamType");
        sb.append(i);
        BdpLogger.d("MiniGameActivityProxy", StringBuilderCache.release(sb));
        this.mVolumeCtrlMgr.setInnerVolStreamType(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onJsCoreLoadSuccess$14(TimeMeter timeMeter) {
        BdpLogger.i("MiniGameActivityProxy", "onLoadSuccess");
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).addPoint("load_game_js_end");
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("JsTMGRuntime_StopLoadGameJs");
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).onMainJsLoaded();
        C482310Ip0.LJIILLIIL(getMiniAppContext(), "success", TimeMeter.stop(timeMeter), "");
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLoadState("rendering");
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).startRenderTime();
    }

    private void showKeyboardInputView(int i) {
        BdpLogger.d("MiniGameActivityProxy", "showKeyboardInputView ", Integer.valueOf(i));
        C489910J3a c489910J3a = this.mKeyboardInputView;
        if (c489910J3a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c489910J3a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C496360JRv.LJIIIIZZ(this.mActivity);
            layoutParams.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mKeyboardInputView, layoutParams);
        }
        C489910J3a c489910J3a2 = this.mKeyboardInputView;
        if (!c489910J3a2.a.hasFocus()) {
            c489910J3a2.a.requestFocus();
        }
        this.mKeyboardInputView.setVisibility(0);
        if (this.mLastKeyboardActive && this.mKeyboardHeight != 0) {
            this.mKeyboardInputView.d = false;
        }
    }

    public C1465405hh addExtContainerView(int i) {
        C1465405hh c1465405hh = new C1465405hh(this.mActivity);
        this.mRootLayout.addView(c1465405hh, i);
        ((GameButtonManager) getMiniAppContext().getService(GameButtonManager.class)).set(c1465405hh);
        C1465405hh c1465405hh2 = new C1465405hh(this.mActivity);
        int i2 = i + 1;
        this.mRootLayout.addView(c1465405hh2, i2);
        ((GameBannerManager) getMiniAppContext().getService(GameBannerManager.class)).set(c1465405hh2);
        FrameLayout frameLayout = new FrameLayout(this.mActivity);
        this.mBannerAdContainer = frameLayout;
        this.mRootLayout.addView(frameLayout, i2 + 1);
        return c1465405hh2;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoSuccess(IAppInfo iAppInfo) {
        super.requestAppInfoSuccess(iAppInfo);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("TTAppbrandGameActivity_requestAppInfoSuccess");
        if (isVConsoleSwitchOn()) {
            PerformanceService performanceService = (PerformanceService) getMiniAppContext().getService(PerformanceService.class);
            performanceService.cancelReportPerformance();
            performanceService.setReportPerformance(true);
            performanceService.setMinimumInterval(1000L);
            performanceService.startReportPerformance();
        }
        updateScreenOrientation(iAppInfo.isLandScape());
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnMetaReady();
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
        ((MiniGameAutoJumpService) getMiniAppContext().getService(MiniGameAutoJumpService.class)).tryAutoJump();
    }

    public void tryFinishApp(int i) {
        MiniGameEventBridge.INSTANCE.onGameExit(getAppContext().getAppInfo().getAppId());
        if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle() && this.mRootLayout != null && !C0J1Y.LJ(i)) {
            BdpLogger.i("MiniGameActivityProxy", "tryFinishApp isLaunchWithFloatStyle");
            this.mRootLayout.LJIIJ(i);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryFinishApp exitType: ");
            sb.append(i);
            BdpLogger.i("MiniGameActivityProxy", StringBuilderCache.release(sb));
            realFinishApp(i, i);
        }
        BdpAppStatusListener bdpAppStatusListener = this.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppExit(i);
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onNewIntent(Intent intent) {
        boolean booleanExtra;
        super.onNewIntent(intent);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxy_onNewIntent");
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        if (intent == null) {
            booleanExtra = false;
        } else {
            booleanExtra = intent.getBooleanExtra("MoveActivityToFrontSilent", false);
        }
        overrideActivityInAnimation(booleanExtra, true);
        Uri uri = (Uri) intent.getParcelableExtra("schema_entity");
        SafeBundle safeBundle = new SafeBundle((Bundle) intent.getParcelableExtra("mp_launch_extra"));
        if (safeBundle.getString("bdp_open_route_id", null) != null && uri != null) {
            SchemaInfo fromUriWithoutCheck = SchemaInfo.parseFromUriWithoutCheck(uri);
            if (fromUriWithoutCheck == null) {
                BdpLogger.e("MiniGameActivityProxy", "onNewIntent fail schemaEntity is null");
                return;
            }
            if (AppContextManager.getAppContextByAppId(fromUriWithoutCheck.getAppId()) != getAppContext()) {
                BdpLogger.e("MiniGameActivityProxy", "#onNewIntent(start up error null) get cache context error!");
                return;
            }
            if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                return;
            }
            boolean zRestartOnNewIntent = ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).restartOnNewIntent(fromUriWithoutCheck, LaunchData.createLaunchData(false, safeBundle));
            ((MiniGameAutoJumpService) getMiniAppContext().getService(MiniGameAutoJumpService.class)).tryAutoJump();
            if (zRestartOnNewIntent) {
                onAppLaunch();
                initAnchor();
                BdpLogger.i("MiniGameActivityProxy", "check live on new intent");
                if (!((IGameLiveServiceV2) getMiniAppContext().getService(IGameLiveServiceV2.class)).shouldUseNewGameLiveService()) {
                    ensureLiveService().onTimeToCheckLive(3);
                    return;
                }
                return;
            }
            return;
        }
        BdpLogger.e("MiniGameActivityProxy", "onNewIntent fail, intent == ", intent);
    }

    private void statShowFirstPageEvent(SchemaInfo schemaInfo) {
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).stopRenderTime();
        TimeMeter.stop(this.mLoadStartTime);
        if (this.mHasActivityStoped) {
            C482310Ip0.LJJIJL(getAppContext(), "success", 0L, "");
            C482310Ip0.LJJIII(getMiniAppContext(), 0L, 0L, 0L, this.mHasActivityStoped, this.mIsActivityRecreate, false, 0L, 0L);
        } else {
            ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).reportRenderTime("success", "");
            C482310Ip0.LJJIII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        }
        this.mLaunchDuration = this.mLoadingViewShowTimes.LIZ();
        C482310Ip0.LJJ(getMiniAppContext(), this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).isDomready = true;
        C482310Ip0.LJJIFFI(getAppContext(), schemaInfo, TimeMeter.nowAfterStart(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.nowAfterStart(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_preload_result", "success", this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        ((FavoriteService) getMiniAppContext().getService(FavoriteService.class)).refreshFavoriteList(true);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).flushCodeCache();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statShowFirstPageEvent: realLaunchTimeCost: ");
        sb.append(this.mLaunchDuration);
        sb.append(" prepareCost: ");
        sb.append(this.mPreparePluginCost);
        sb.append(" isPluginReady: ");
        sb.append(this.mPluginReadyBeforeOpen);
        sb.append(" launchCost: ");
        sb.append(this.mLaunchCost);
        BdpLogger.i("MiniGameActivityProxy", StringBuilderCache.release(sb));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerCouponLynx$4(String str, JSONObject jSONObject) {
        BdpPool.postLogic(500L, new ARunnableS347S0100000_11(this, 28));
    }

    public void onWindowSizeChange(int i, int i2) {
        ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendOnWindowResize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$20(final int i, final int i2) {
        if (this.isShowingLoadingView) {
            this.mStarkTrace = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
        }
        BdpPool.postMain(new Runnable() { // from class: X.0J3G
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$19(i, i2);
            }
        });
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        VolumeCtrlManager volumeCtrlManager;
        boolean z = false;
        if (isShowingVideoAd()) {
            return false;
        }
        if ((i != 24 && i != 25) || (volumeCtrlManager = this.mVolumeCtrlMgr) == null) {
            return false;
        }
        if (i == 24) {
            z = true;
        }
        return volumeCtrlManager.onVolumeKeyDown(z);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoFail(ErrorCode errorCode, String str) {
        super.requestAppInfoFail(errorCode, str);
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    public C0J2B(C484670Iso c484670Iso, FragmentActivity fragmentActivity) {
        super(c484670Iso, fragmentActivity);
        this.isFirstResume = true;
        this.mGameInterrupt = -1;
        this.mAdInterrupt = -1;
        this.coldLaunchRouteId = "";
        this.bubbleKey = "";
        this.mContainerViewCallback = new C0J5D() { // from class: X.0J3I
            @Override // X.C0J5D
            public final void finish(int i, int i2) {
                this.LIZ.lambda$new$20(i, i2);
            }
        };
        this.mProxyStatusListener = new C0J2C(this);
        BdpLogger.d("MiniGameActivityProxy", "MiniGameActivityProxy() ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$19(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mContainerViewCallback#finish exitType:");
        sb.append(i);
        sb.append(" originExitType: ");
        sb.append(i2);
        BdpLogger.i("MiniGameActivityProxy", StringBuilderCache.release(sb));
        realFinishApp(i, i2);
    }

    private void overrideActivityInAnimation(boolean z, boolean z2) {
        int i;
        if (!z) {
            if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                if (z2) {
                    C0J50 miniAppContainerView = getMiniAppContainerView();
                    if (miniAppContainerView != null) {
                        C491450J8y.LIZ(getActivity());
                        miniAppContainerView.LJIIIZ();
                        return;
                    } else {
                        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).overridePendingTransition(this.mActivity, R.anim.mgl_i_slide_in_top, R.anim.mgl_i_slide_none, 3, "game");
                        return;
                    }
                }
                C491450J8y.LIZ(getActivity());
                return;
            }
            BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
            FragmentActivity fragmentActivity = this.mActivity;
            if (!TextUtils.isEmpty(this.mAnimation) && this.mAnimation.equals(SchemaInfo.Animation.LEVEL.getValue())) {
                i = R.anim.minigame_microapp_i_slide_in_right;
            } else {
                i = R.anim.mgl_i_slide_in_top;
            }
            bdpGameHostBaseUIService.overridePendingTransition(fragmentActivity, i, R.anim.mgl_i_slide_none, 1, "game");
        }
    }

    public void onJsCoreLoadFail(Throwable th, TimeMeter timeMeter) throws NumberFormatException {
        ErrorCodeEvent errorCodeEvent;
        int i;
        C482310Ip0.LJJIIJ(getAppContext());
        C482310Ip0.LJIILLIIL(getMiniAppContext(), "fail", TimeMeter.stop(timeMeter), Log.getStackTraceString(th));
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("JsTMGRuntime_loadGameJsError", Log.getStackTraceString(th));
        if (th instanceof ErrorCodeEvent) {
            errorCodeEvent = (ErrorCodeEvent) th;
        } else {
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "game startup error", th, null);
        }
        try {
            i = Integer.parseInt(errorCodeEvent.errorCode.getCode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.min30", "onJsCoreLoadFail", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onJsCoreLoadFail parseInt error_code ex: ");
            sb.append(e.getMessage());
            BdpLogger.e("MiniGameActivityProxy", StringBuilderCache.release(sb));
            i = -1;
        }
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).loadFailed(this.coldLaunchRouteId, errorCodeEvent.toFailedType(LoadFailedType.JscFailed.INSTANCE), Log.getStackTraceString(errorCodeEvent), i);
        C481550Inm.LIZIZ(getAppContext(), errorCodeEvent.errorCode.getCode());
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_opt_block_alog_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BlockALog.unblock();
        }
    }

    @Override // X.C0JSZ
    public void onKeyboardHeightChanged(int i, int i2) {
        if (this.mActivity == null) {
            return;
        }
        boolean zLJIILIIL = C496360JRv.LJIILIIL(i);
        int iLIZLLL = i + C496360JRv.LIZLLL(this.mActivity);
        BdpLogger.i("MiniGameActivityProxy", "onKeyboardStateChanged , ", "active:", Boolean.valueOf(zLJIILIIL), Integer.valueOf(iLIZLLL));
        if (((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).onKeyboardChanged(zLJIILIIL, iLIZLLL) || ((DebugWebViewControl) getMiniAppContext().getService(DebugWebViewControl.class)).changeVConsoleBtnVisibility(zLJIILIIL)) {
            return;
        }
        if (this.mLastKeyboardActive == zLJIILIIL && this.mKeyboardHeight == iLIZLLL) {
            BdpLogger.d("MiniGameActivityProxy", "keyboard state not change!!");
            return;
        }
        this.mLastKeyboardActive = zLJIILIIL;
        this.mKeyboardHeight = iLIZLLL;
        C489910J3a c489910J3a = this.mKeyboardInputView;
        if (c489910J3a != null) {
            if (c489910J3a.d) {
                showKeyboardInputView(iLIZLLL);
                return;
            } else {
                if (zLJIILIIL) {
                    return;
                }
                hideKeyboardInputViewWithAnimation();
                C496460JSf.LIZIZ(this.mKeyboardInputView.a, this.mActivity);
                C489540J1p.LIZ(this.mActivity, getAppContext());
                return;
            }
        }
        BdpLogger.i("MiniGameActivityProxy", "keyboardInputView is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realFinishApp(int r24, int r25) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J2B.realFinishApp(int, int):void");
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) throws InterruptedException {
        int i;
        super.onCreate(schemaInfo, launchData);
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).updateCurUser(getMiniAppContext().e.getAppId());
        this.mRootLayout = new C0J5K(getActivity());
        String absolutePath = MglStorageUtils.getCtxFilesDir(getAppContext().getApplicationContext(), null).getAbsolutePath();
        String str = File.separator;
        if (!absolutePath.endsWith(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append(str);
            absolutePath = StringBuilderCache.release(sb);
        }
        PluginLoader.setFilePath(absolutePath);
        PluginLogger.setHostTag("AppbrandConstant");
        PluginLogger.setBdpAppContext(getAppContext());
        this.mAnimation = schemaInfo.getAnimation();
        this.bubbleKey = schemaInfo.getBubbleKey();
        this.mHostStatusListener = MiniAppStatusListenerManager.INSTANCE.createIpcStatusListener(schemaInfo.getAppId());
        this.coldLaunchRouteId = launchData.routeId;
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).startLaunch(schemaInfo, launchData, "activity");
        this.mProxyStatusListener.onCustomEvent("key_app_on_launch_start", null);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxy_onCreate");
        overrideActivityInAnimation(false, false);
        this.mVolumeCtrlMgr = new VolumeCtrlManager();
        View preloadedLoadingView = ((PreloadManager) getMiniAppContext().getService(PreloadManager.class)).getPreloadedLoadingView(2);
        if (preloadedLoadingView == null) {
            try {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.mActivity, LayoutInflater.from(HostAppInfoUtil.getHostApplication()).inflate(R.layout.__res_0x7f0d2589, (ViewGroup) null));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.min30", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("MiniGameActivityProxy", th);
                try {
                    BdpAppContext appContext = getAppContext();
                    C477550IhK c477550IhK = new C477550IhK();
                    ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 5001);
                    ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "microgame setContentView fail");
                    JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                    C477550IhK c477550IhK2 = new C477550IhK();
                    try {
                        ((ArrayMap) c477550IhK2.LIZIZ).put("throwable", th.toString());
                        C486640Ivz.LIZ(appContext, schemaInfo, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 1;
                }
                try {
                    i = 1;
                    try {
                        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_mp_show", "fail:TTAppbrandGameActivity  LayoutInflater resourceId error", this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
                        Thread.sleep(200L);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.min30", "oc", "java/lang/Exception", ProfileManager.VERSION);
                        Object[] objArr = new Object[i];
                        objArr[0] = th;
                        BdpLogger.e("MiniGameActivityProxy", objArr);
                        this.mActivity.finish();
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i = 1;
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.min30", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    Object[] objArr2 = new Object[i];
                    objArr2[0] = th;
                    BdpLogger.e("MiniGameActivityProxy", objArr2);
                    this.mActivity.finish();
                    return;
                }
                this.mActivity.finish();
                return;
            }
        } else {
            C496360JRv.LJIIZILJ(preloadedLoadingView);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this.mActivity, preloadedLoadingView);
        }
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(this.mActivity);
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setVolumeCtrlInterface(this);
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).bindManager(this);
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onCreateActivity();
        if (C0J32.LIZ()) {
            ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).registerInterceptor(new C2230931CDg(getAppContext()));
        }
        if (C0J32.LIZIZ()) {
            ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).registerInterceptor(new C2230941CDh(getAppContext()));
        }
        getAppContext().getService(AdApiService.class);
        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        EventHelper.reportSessionLaunch(schemaInfo, 2033, hostInfo.getPluginVersion());
        EventHelper.reportSessionLaunch(schemaInfo, 306228, hostInfo.getPluginVersion());
        C473260IaP c473260IaP = new C473260IaP("mp_load_start", getMiniAppContext(), schemaInfo, null);
        c473260IaP.LIZ.kv("mgl_load_view_state", Integer.valueOf(((PreloadManager) getAppContext().getService(PreloadManager.class)).getLoadViewState()));
        c473260IaP.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(this.mPluginReadyBeforeOpen));
        c473260IaP.LIZ();
        ((ViewGroup) this.mActivity.findViewById(R.id.q25)).addView(this.mRootLayout);
        this.mRootLayout.setWindowSizeListener(this);
        initTitleBar();
        if (!C482810Ipo.LIZ()) {
            initKeyBoardInputView();
            this.mVolumeCtrlMgr.initController(GameVolController.tryNewInst(getMiniAppContext()));
        }
        ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).setAbsGameTitleBar(this.mGameTitleBar);
        initLoadingLayout();
        this.keyboardHeightProvider = new C0JSS(this.mActivity);
        TimonTransmit.android_view_View_post(this.mRootLayout, new ARunnableS347S0100000_11(this, 3));
        ((PreloadManager) getMiniAppContext().getService(PreloadManager.class)).cleanPreloadPage();
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(this, this.mGameInterrupt);
        this.mRootLayout.LJ(getMiniAppContext(), ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig());
        this.mRootLayout.setCallback(this.mContainerViewCallback);
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).bindView(this, this.mProxyStatusListener);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_mp_show", "success", this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        requestAudioFocus();
    }

    @Override // X.InterfaceC489530J1o
    public boolean onActivityResult(int i, int i2, Intent intent) {
        BdpLogger.d("MiniGameActivityProxy", "onActivityResult", Integer.valueOf(i), Integer.valueOf(i));
        if (i == 14) {
            this.isCoverByTransparentActivity = false;
        }
        BdpLogger.logOrToast("MiniGameActivityProxy", "please use BdpActivityResultRequest.startForResult()");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTeenMode$8(int i, String str, Boolean bool) {
        if (i == 100 && bool != null) {
            if (bool.booleanValue()) {
                ((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).applyTeenTip(C496360JRv.LJIJJLI(R.string.__res_0x7f1157ff));
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTeenMode ipc error, code=");
            sb.append(i);
            sb.append(", msg=");
            sb.append(str);
            BdpLogger.e("MiniGameActivityProxy", StringBuilderCache.release(sb));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseFeedVideo$5(int i, String str, Long l) {
        if (l != null) {
            try {
                ((PerformanceService) getAppContext().getService(PerformanceService.class)).manualFlushPerf(l.longValue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.min30", "lambda$releaseFeedVideo$5", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report memory error:");
                sb.append(th.getMessage());
                BdpLogger.e("MiniGameActivityProxy", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseFeedVideo$6(int i, String str, Long l) {
        if (l != null) {
            try {
                ((PerformanceService) getAppContext().getService(PerformanceService.class)).manualFlushPerf(l.longValue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.min30", "lambda$releaseFeedVideo$6", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report 2 memory error:");
                sb.append(th.getMessage());
                BdpLogger.e("MiniGameActivityProxy", StringBuilderCache.release(sb));
            }
        }
    }

    private void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, boolean z, long j, long j2) {
        addMiniApkLaunchEvent(schemaInfo, str, str2, 0L, z, j, j2);
    }

    private void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, long j, boolean z, long j2, long j3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        long j4 = j;
        JSONObject extra = schemaInfo.getExtra();
        if (extra == null || (jSONObjectOptJSONObject = extra.optJSONObject("event_extra")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("miniapk_extra")) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ("mp_miniapk_mp_show".equals(str)) {
            long jOptLong = jSONObjectOptJSONObject2.optLong("launch_time", 0L);
            if (jOptLong <= 0) {
                return;
            } else {
                j4 = jCurrentTimeMillis - jOptLong;
            }
        }
        C482310Ip0.LJJIIJZLJL(getAppContext(), str, j4, jCurrentTimeMillis, str2, z, j2, j3);
    }
}
