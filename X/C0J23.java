package X;

import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import Y.ATListenerS619S0100000_11;
import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.TimeMeter;
import org.json.JSONException;

/* renamed from: X.0J23, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J23 extends C0J2B {
    public TMGRuntime a;
    public SurfaceView b;
    public AbsGameLiveService c;
    public View d;
    public TTGameStuckDetector e;
    public boolean f;
    public Bitmap g;
    public final Object h;
    public RemoteDebugStatusView i;

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final int getRole() {
        return 0;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext) {
        return false;
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final boolean isValid() {
        return true;
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onDOMReady() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onEnvironmentReady() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onFirstContentfulPaint(long j) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onFirstScreenPaint(long j) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onProgressChanged(int i) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onStartLaunch(boolean z) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onUpdateMiniAppLaunchConfig() {
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onUserInteraction() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void postError(String str) {
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final C0J50 getMiniAppContainerView() {
        return this.mRootLayout;
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void miniAppInstallSuccess() {
        super.miniAppInstallSuccess();
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onAttachedToWindow() {
        BdpLogger.i("NormalMiniGameActivity", "mgl--- onAttachedToWindow");
    }

    public final synchronized AbsGameLiveService ensureLiveService() {
        if (this.c == null) {
            this.c = (AbsGameLiveService) getMiniAppContext().getService(IGameLiveService.class);
        }
        return this.c;
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onPause() throws JSONException {
        super.onPause();
        View view = this.d;
        if (view != null && view.getVisibility() != 0) {
            C0J9U.LJFF(new ARunnableS347S0100000_11(this, 22), ThreadPools.defaults(), true);
        }
    }

    @Override // X.C0J2B
    public final void doPause() throws JSONException {
        super.doPause();
        try {
            TMGRuntime tMGRuntime = this.a;
            if (tMGRuntime != null) {
                tMGRuntime.LJFF.pause();
            }
            this.e.setPause(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.min23", "dopau", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("NormalMiniGameActivity", "dora onPause exception", th);
        }
    }

    @Override // X.C0J2B
    public final void doResume() {
        try {
            TMGRuntime tMGRuntime = this.a;
            if (tMGRuntime != null) {
                tMGRuntime.LJFF.resume();
            }
            this.e.setPause(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.min23", "dores3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("NormalMiniGameActivity", "dora resume exception", e);
        }
        BdpPool.postMain(100L, new ARunnableS347S0100000_11(this, 24));
        C0J9U.LJFF(new Runnable() { // from class: X.0J25
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a.h) {
                    this.a.g = null;
                }
            }
        }, ThreadPools.defaults(), true);
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final void onContinue(int i) {
        super.onContinue(i);
        doResume();
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final void onInterrupt(int i) throws JSONException {
        super.onInterrupt(i);
        doPause();
    }

    @Override // X.C0J2B, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onConfigurationChanged(Configuration configuration) {
        MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.onConfigurationChanged(configuration);
        }
        ((ScreenOrientationService) getAppContext().getService(ScreenOrientationService.class)).onScreenOrientationChanged();
    }

    @Override // X.C0J2B
    public final void onJsCoreLoadSuccess(TimeMeter timeMeter) {
        super.onJsCoreLoadSuccess(timeMeter);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new C0J2R(this));
    }

    @Override // X.C0J2B, X.InterfaceC473960IbX
    public final Bitmap getSnapshot(boolean z) {
        TMGRuntime tMGRuntime = this.a;
        if (tMGRuntime == null) {
            return null;
        }
        IMglGameEngineAbility iMglGameEngineAbility = tMGRuntime.LJFF;
        synchronized (this.h) {
            Bitmap bitmap = this.g;
            if (bitmap != null && z) {
                return bitmap.copy(bitmap.getConfig(), true);
            }
            if (!this.f) {
                this.f = true;
                iMglGameEngineAbility.post(new ARunnableS150S0200000_11(this, iMglGameEngineAbility, 14));
            }
            try {
                this.h.wait();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.min23", "gsn", "java/lang/InterruptedException", ProfileManager.VERSION);
                BdpLogger.e("NormalMiniGameActivity", "getSnapshot", e);
            }
            Bitmap bitmap2 = this.g;
            if (bitmap2 == null) {
                return null;
            }
            return bitmap2.copy(bitmap2.getConfig(), true);
        }
    }

    @Override // X.C0J2B, X.C0J3W
    public final void onWindowSizeChange(int i, int i2) {
        ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendOnWindowResize();
    }

    public C0J23(C484670Iso c484670Iso, FragmentActivity fragmentActivity) {
        super(c484670Iso, fragmentActivity);
        this.h = new Object();
        BdpLogger.d("NormalMiniGameActivity", "NormalMiniGameActivity() ");
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public final void requestAppInfoFail(ErrorCode errorCode, String str) {
        super.requestAppInfoFail(errorCode, str);
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    @Override // X.C0J2B
    public final void realFinishApp(int i, int i2) {
        try {
            TMGRuntime tMGRuntime = this.a;
            if (tMGRuntime != null) {
                tMGRuntime.LJFF.pause();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.min23", "rea1fin1app", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("NormalMiniGameActivity", th);
        }
        super.realFinishApp(i, i2);
        if ((!C0J1Y.LJFF(i2) && !C0JTV.LIZIZ()) || !BlankScreenUtil.LIZLLL()) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, Long.valueOf(SystemClock.elapsedRealtime()), 12));
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onCreate(SchemaInfo schemaInfo, LaunchData launchData) throws InterruptedException {
        super.onCreate(schemaInfo, launchData);
        try {
            TMGRuntime tMGRuntime = (TMGRuntime) ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            this.a = tMGRuntime;
            IMglGameEngineAbility iMglGameEngineAbility = tMGRuntime.LJFF;
            ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).setCurGameEngine(iMglGameEngineAbility.getEngineType(), iMglGameEngineAbility.version());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current game engine is: ");
            sb.append(iMglGameEngineAbility.getEngineType().getType());
            BdpLogger.i("NormalMiniGameActivity", StringBuilderCache.release(sb));
            TTGameStuckDetector tTGameStuckDetector = new TTGameStuckDetector(getMiniAppContext(), iMglGameEngineAbility);
            this.e = tTGameStuckDetector;
            this.a.LJIIJ(tTGameStuckDetector);
            ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).setGameEngine(iMglGameEngineAbility);
            ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("TTAppbrandGameActivity_doraInitFinish");
            BdpLogger.d("NormalMiniGameActivity", "set firstPaintCallback");
            this.a.LJIIIZ(new InterfaceC472470IXy() { // from class: X.0J26
                @Override // X.InterfaceC472470IXy
                public final void firstPaintCallback() throws JSONException {
                    this.LIZ.firstFramePaint();
                }
            });
            BdpLogger.d("NormalMiniGameActivity", "mgl--- initGameView start");
            this.b = this.a.LJIIIIZZ();
            this.a.LJII(getMiniAppContext());
            FrameLayout.LayoutParams layoutParams = this.a.LJII;
            if (layoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            }
            if (this.a.LJIILL) {
                this.mRootLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            C496360JRv.LJIIZILJ(this.b);
            this.mRootLayout.addView(this.b, 0);
            View view = new View(this.mActivity);
            view.setBackgroundColor(R.attr.cacheColorHint);
            this.mRootLayout.addView(view, 1, new FrameLayout.LayoutParams(-1, -1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS619S0100000_11(this, 3));
            View view2 = new View(this.mActivity);
            this.d = view2;
            FrameLayout.LayoutParams layoutParams2 = this.a.LJII;
            if (layoutParams2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
            this.mRootLayout.addView(this.d, 2);
            C1465405hh c1465405hhAddExtContainerView = addExtContainerView(3);
            IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getMiniAppContext().getService(IGameLiveServiceV2.class);
            Object gameEngineApp = this.a.LJFF.getGameEngineApp();
            if (gameEngineApp != null && !iGameLiveServiceV2.shouldUseNewGameLiveService()) {
                ensureLiveService().onActivityCreate(this.mActivity, this.a.LIZ, gameEngineApp, c1465405hhAddExtContainerView);
            }
            BdpLogger.i("NormalMiniGameActivity", "mgl--- initGameView end");
            ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setMiniAppContainerView(this.mRootLayout);
            Chain<Object> chainCreate = Chain.create();
            chainCreate.postOnMain();
            chainCreate.waitIfAbsent(this.a.LJIJ).map((ICnCall<N, N>) new ICnCall() { // from class: X.0J1t
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    C0J23 c0j23 = this.LIZ;
                    c0j23.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        if (c0j23.i == null) {
                            c0j23.i = new RemoteDebugStatusView(c0j23.getMiniAppContext());
                        }
                        if (c0j23.i.getParent() == null) {
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                            layoutParams3.gravity = 8388611;
                            layoutParams3.topMargin = LivePhotoEditExperiments.DEFAULT;
                            c0j23.mRootLayout.addView(c0j23.i, layoutParams3);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            }).start();
            BdpLogger.d("NormalMiniGameActivity", "mgl--- executeGameApp start");
            startMonitorFirstPaint();
            BdpLogger.i("NormalMiniGameActivity", "exeGameApp");
            final TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).loadStartGameServiceTask().certain(new ICertainCall() { // from class: X.0J24
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public final Object call(Object obj, Throwable th, Flow flow) throws NumberFormatException {
                    C0J23 c0j23 = this.LIZ;
                    TimeMeter timeMeter = timeMeterNewAndStart;
                    Throwable th2 = (Throwable) obj;
                    c0j23.getClass();
                    if (th == null && (th = th2) == null) {
                        c0j23.miniAppDownloadInstallProgress(95);
                        c0j23.onJsCoreLoadSuccess(timeMeter);
                        return null;
                    }
                    c0j23.miniAppDownloadInstallProgress(90);
                    c0j23.onJsCoreLoadFail(th, timeMeter);
                    return null;
                }
            }).start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.min23", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("NormalMiniGameActivity", "loadJsRuntime error", th);
            this.mActivity.finish();
        }
    }
}
