package Y;

import X.AnimationAnimationListenerC489890J2y;
import X.C0ILU;
import X.C0IO8;
import X.C0IO9;
import X.C0IQ1;
import X.C0IZ9;
import X.C0J23;
import X.C0J27;
import X.C0J2B;
import X.C0J2P;
import X.C0J2Q;
import X.C0J2R;
import X.C0J9U;
import X.C0JFO;
import X.C0JGA;
import X.C0JTV;
import X.C10923048w;
import X.C305640Brj;
import X.C468760IJr;
import X.C468770IJs;
import X.C473260IaP;
import X.C482310Ip0;
import X.C485620IuL;
import X.C489900J2z;
import X.C492900JEn;
import X.C493450JGq;
import X.C496360JRv;
import X.InterfaceC492940JEr;
import X.InterfaceC494530JKu;
import X.RunnableC492810JEe;
import Y.ARunnableS347S0100000_11;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.GameModuleManagerServiceImpl;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.feedback.entrance.FAQActivity;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ARunnableS347S0100000_11 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$releaseFeedVideo$7();
    }

    public static final void run$10(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$startMonitorFirstPaint$25();
    }

    public static final void run$11(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$releaseFeedVideo$15();
    }

    public static final void run$12(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$firstFramePaint$8();
    }

    public static final void run$13(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$firstFramePaint$9();
    }

    public static final void run$14(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$firstFramePaint$10();
    }

    public static final void run$15(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$startMonitorFirstPaint$16();
    }

    public static final void run$17(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((GameModuleManagerServiceImpl) aRunnableS347S0100000_11.l0).lambda$getGameActivity$2();
    }

    public static final void run$18(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$initLoadingLayout$11();
    }

    public static final void run$19(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$onWindowFocusChanged$18();
    }

    public static final void run$2(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$initGameHealth$10();
    }

    public static final void run$20(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$onResume$15();
    }

    public static final void run$23(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$firstFramePaint$1();
    }

    public static final void run$25(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$firstFramePaint$2();
    }

    public static final void run$26(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).initAnchor();
    }

    public static final void run$28(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$registerCouponLynx$3();
    }

    public static final void run$3(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J2B) aRunnableS347S0100000_11.l0).lambda$onCreate$0();
    }

    public static final void run$37(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0J27) aRunnableS347S0100000_11.l0).getClass();
    }

    public static final void run$43(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((TTVideoEngineMonitor) aRunnableS347S0100000_11.l0).lambda$startObserve$0();
    }

    public static final void run$44(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((TTVideoEngineMonitor) aRunnableS347S0100000_11.l0).lambda$postRunCrosstalkCheck$1();
    }

    public static final void run$45(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((TTVideoEngineMonitor) aRunnableS347S0100000_11.l0).lambda$postRunCrosstalkCheck$2();
    }

    public static final void run$47(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((TTVideoEngineMonitor) aRunnableS347S0100000_11.l0).lambda$postRunCrosstalkCheck$1();
    }

    public static final void run$5(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((GameModuleManagerServiceImpl) aRunnableS347S0100000_11.l0).lambda$getGameActivity$1();
    }

    public static final void run$6(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$onJsCoreLoadSuccess$18();
    }

    public static final void run$7(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$registerCouponLynx$11();
    }

    public static final void run$9(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS347S0100000_11.l0).lambda$initGameHealth$20();
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                run$45(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                run$46(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                run$47(this);
                break;
            case 48:
                run$48(this);
                break;
            case 49:
                run$49(this);
                break;
            case 50:
                run$50(this);
                break;
            case 51:
                run$51(this);
                break;
            case 52:
                run$52(this);
                break;
            case 53:
                run$53(this);
                break;
            case 54:
                run$54(this);
                break;
            case 55:
                run$55(this);
                break;
            case 56:
                run$56(this);
                break;
            case 57:
                run$57(this);
                break;
            case 58:
                run$58(this);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                run$59(this);
                break;
            case 60:
                run$60(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$46(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((TTVideoEngineImpl) aRunnableS347S0100000_11.l0).LLJLL();
    }

    public static final void run$35(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C492900JEn) aRunnableS347S0100000_11.l0).LIZ.n.setVisibility(0);
    }

    public static final void run$36(ARunnableS347S0100000_11 aRunnableS347S0100000_11) throws JSONException {
        C0J2B c0j2b = ((AnimationAnimationListenerC489890J2y) aRunnableS347S0100000_11.l0).a;
        c0j2b.mIsRunningKeyboardInputViewAnimation = false;
        c0j2b.hideKeyboardInputWithoutAnimation();
    }

    public static final void run$38(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((AppbrandLiveWindow) aRunnableS347S0100000_11.l0).LJII(6, "正在加载...", false);
    }

    public static final void run$40(ARunnableS347S0100000_11 aRunnableS347S0100000_11) throws Throwable {
        TTVideoEngineImpl tTVideoEngineImpl = (TTVideoEngineImpl) aRunnableS347S0100000_11.l0;
        tTVideoEngineImpl.LJLLILLLL(tTVideoEngineImpl.u7);
    }

    public static final void run$52(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        Function1 workload = (Function1) aRunnableS347S0100000_11.l0;
        Intrinsics.checkNotNullParameter(workload, "$workload");
        workload.invoke(Boolean.FALSE);
    }

    public static final void run$53(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0IO8 c0io8 = (C0IO8) aRunnableS347S0100000_11.l0;
        c0io8.LJ = c0io8.LIZ(c0io8.LIZ);
    }

    public static final void run$54(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0IO9) aRunnableS347S0100000_11.l0).LIZ.LJ(1);
    }

    public static final void run$55(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0IO9) aRunnableS347S0100000_11.l0).LIZ.LJFF(1);
    }

    public static final void run$56(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0IO9) aRunnableS347S0100000_11.l0).LIZ.LJ(2);
    }

    public static final void run$57(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((C0IO9) aRunnableS347S0100000_11.l0).LIZ.LJFF(2);
    }

    public static final void run$59(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C485620IuL.LIZLLL().registerGCCallback((IpcBaseCallback) aRunnableS347S0100000_11.l0);
    }

    public static final void run$60(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C485620IuL.LIZLLL().releaseHostVideo((IpcBaseCallback) aRunnableS347S0100000_11.l0);
    }

    public static final void run$24(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J23 c0j23 = (C0J23) aRunnableS347S0100000_11.l0;
        View view = c0j23.d;
        if (view != null) {
            view.setVisibility(8);
            c0j23.d.setBackground(null);
        }
    }

    public static final void run$33(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((RunnableC492810JEe) aRunnableS347S0100000_11.l0).b.LIZ.k.setImageResource(R.drawable.__res_0x7f0845d4);
    }

    public static final void run$34(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        ((RunnableC492810JEe) aRunnableS347S0100000_11.l0).b.LIZ.k.setImageResource(R.drawable.__res_0x7f0845d4);
    }

    public static final void run$1(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J27 c0j27 = (C0J27) aRunnableS347S0100000_11.l0;
        C0JFO.LJIIJ(c0j27.f.getCurrentActivity(), c0j27.f, new InterfaceC494530JKu() { // from class: X.0J2r
            @Override // X.InterfaceC494530JKu
            public final void firstFrame(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstFrame config = ");
                sb.append(str);
                BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
            }
        });
        BdpPool.getIOExecutor().execute(new ARunnableS347S0100000_11(c0j27, 4));
    }

    public static final void run$22(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J23 c0j23 = (C0J23) aRunnableS347S0100000_11.l0;
        Bitmap snapshot = c0j23.getSnapshot(true);
        if (snapshot != null) {
            C0J9U.LIZLLL(new ARunnableS150S0200000_11(c0j23, new BitmapDrawable(c0j23.getAppContext().getApplicationContext().getResources(), snapshot), 15), true);
        }
    }

    public static final void run$31(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        LaunchLoadingView launchLoadingView = (LaunchLoadingView) aRunnableS347S0100000_11.l0;
        launchLoadingView.A = 0;
        launchLoadingView.B = 0;
        launchLoadingView.h.setText(LaunchLoadingView.LIZ(0));
        C10923048w c10923048w = launchLoadingView.v;
        if (c10923048w != null) {
            ObjectAnimator objectAnimator = c10923048w.b;
            if (objectAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProgressAnimator");
                objectAnimator = null;
            }
            objectAnimator.cancel();
        }
        launchLoadingView.b = false;
        launchLoadingView.f8316m.setVisibility(4);
        launchLoadingView.h.setVisibility(0);
        TextView textView = launchLoadingView.w;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public static final void run$32(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        LaunchLoadingView launchLoadingView = (LaunchLoadingView) aRunnableS347S0100000_11.l0;
        ViewGroup.LayoutParams layoutParams = launchLoadingView.k.getLayoutParams();
        launchLoadingView.r.getCurrentActivity();
        layoutParams.height = (int) C496360JRv.LIZIZ(36.0f);
        launchLoadingView.r.getCurrentActivity();
        layoutParams.width = (int) C496360JRv.LIZIZ(98.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(launchLoadingView.k, layoutParams);
        launchLoadingView.k.setImageResource(R.drawable.__res_0x7f0845d3);
    }

    public static final void run$39(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        if (((C493450JGq) aRunnableS347S0100000_11.l0).LIZ.LJFF != null && (!((MiniAppStatusService) r1.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ)) {
            ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).destroyLiveWindowView();
        }
    }

    public static final void run$48(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        PerformanceService performanceService = (PerformanceService) aRunnableS347S0100000_11.l0;
        if (!performanceService.isReportPerformance() && !C0JTV.LIZIZ() && !performanceService.getAppContext().getAppInfo().isLocalTest()) {
            performanceService.cancelReportPerformance();
        } else {
            performanceService.startReportPerformance();
        }
    }

    public static final void run$49(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C468770IJs c468770IJs = (C468770IJs) aRunnableS347S0100000_11.l0;
        if (!((C0ILU) c468770IJs.LIZ).LIZ.be) {
            c468770IJs.LJJI();
            if (c468770IJs.LJIILJJIL > 0) {
                c468770IJs.LJII.getClass();
                int i = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJZZIII();
            }
        }
    }

    public static final void run$51(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aRunnableS347S0100000_11.l0;
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && ((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).isFromUG(schemeInfo.getLaunchFrom())) {
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mg_interactive_ready", bdpAppContext, null, null);
            c473260IaPLIZ.LIZ.kv("growth_deepevent", ProfileManager.VERSION);
            c473260IaPLIZ.LIZ();
        }
    }

    public static final void run$58(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        FAQActivity fAQActivity = (FAQActivity) aRunnableS347S0100000_11.l0;
        fAQActivity.h = ((UserInfoManager) fAQActivity.f8300t.getService(UserInfoManager.class)).requestOpenId();
        if (TextUtils.isEmpty(fAQActivity.h)) {
            fAQActivity.h = "";
        }
        AtomicBoolean atomicBoolean = fAQActivity.i;
        if (atomicBoolean != null) {
            atomicBoolean.set(false);
        }
        synchronized (fAQActivity.j) {
            fAQActivity.j.notify();
        }
    }

    public static final void run$16(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J27 c0j27 = (C0J27) aRunnableS347S0100000_11.l0;
        c0j27.getClass();
        BdpLogger.d("MiniGameCloudAbility", "checkXplayPluginAndInitCloudGame runOnMain");
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        if (iBatManMangerLIZ.LJIIJJI() && !iBatManMangerLIZ.LIZIZ(c0j27.f.a)) {
            BdpLogger.d("MiniGameCloudAbility", "checkXplayPluginAndInitCloudGame checkXplayPluginIsReady false");
            AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeMainIpcProvider.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy testHost: provider = ");
            sb.append(awemeMainIpcProvider);
            BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
            BdpPool.execute(new ARunnableS150S0200000_11(c0j27, awemeMainIpcProvider, 9));
            return;
        }
        c0j27.LJIL();
    }

    public static final void run$27(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J2Q c0j2q = (C0J2Q) aRunnableS347S0100000_11.l0;
        if (c0j2q.LIZ.isVConsoleSwitchOn()) {
            c0j2q.LIZ.mVConsolePerformanceTv.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            c0j2q.LIZ.mVConsolePerformanceTv.setBackgroundColor(805306367);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388691;
            layoutParams.leftMargin = (int) C496360JRv.LIZIZ(10.0f);
            layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(15.0f);
            C496360JRv.LJIIZILJ(c0j2q.LIZ.mVConsolePerformanceTv);
            C0J27 c0j27 = c0j2q.LIZ;
            c0j27.mRootLayout.addView(c0j27.mVConsolePerformanceTv, layoutParams);
        }
    }

    public static final void run$29(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C0J2R c0j2r = (C0J2R) aRunnableS347S0100000_11.l0;
        if (c0j2r.LIZ.isVConsoleSwitchOn()) {
            c0j2r.LIZ.mVConsolePerformanceTv.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            c0j2r.LIZ.mVConsolePerformanceTv.setBackgroundColor(805306367);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388691;
            layoutParams.leftMargin = (int) C496360JRv.LIZIZ(10.0f);
            layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(15.0f);
            C496360JRv.LJIIZILJ(c0j2r.LIZ.mVConsolePerformanceTv);
            C0J23 c0j23 = c0j2r.LIZ;
            c0j23.mRootLayout.addView(c0j23.mVConsolePerformanceTv, layoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0J2O] */
    public static final void run$4(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        final C0J27 c0j27 = (C0J27) aRunnableS347S0100000_11.l0;
        c0j27.getClass();
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        if (!((HostInfoService) c0j27.getAppContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin() && iBatManMangerLIZ.LJIIJJI()) {
            final ?? r2 = new HostService.HostAppLoginListener() { // from class: X.0J2O
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String str) {
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                    ((MiniGameLaunchViewService) c0j27.getAppContext().getService(MiniGameLaunchViewService.class)).resetLoadingState();
                    ((MiniGameLaunchViewService) c0j27.getAppContext().getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(66);
                    C0J27 c0j272 = c0j27;
                    c0j272.getClass();
                    BdpLogger.d("MiniGameCloudAbility", "checkXplayPluginAndInitCloudGame start");
                    BdpPool.runOnMain(new ARunnableS347S0100000_11(c0j272, 16));
                }
            };
            ((MiniGameLaunchViewService) c0j27.getAppContext().getService(MiniGameLaunchViewService.class)).showGameLoadingFail("", "未登录无法进入游戏, ", "登录", new InterfaceC492940JEr() { // from class: X.0J2j
                @Override // X.InterfaceC492940JEr
                public final void btnClick() {
                    C0J27 c0j272 = c0j27;
                    ((HostService) c0j272.getAppContext().getService(HostService.class)).loginHostApp(r2);
                }
            });
        } else {
            ((PkgSources) c0j27.f.getService(PkgSources.class)).loadMiniGameFileDao().map(new ICnCall() { // from class: X.0J2X
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    C0J27 c0j272 = c0j27;
                    c0j272.l = (MiniAppFileDao) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadMiniGameFileDao success fileDao = ");
                    sb.append(c0j272.l);
                    BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
                    BdpLogger.d("MiniGameCloudAbility", "checkXplayPluginAndInitCloudGame start");
                    BdpPool.runOnMain(new ARunnableS347S0100000_11(c0j272, 16));
                    return null;
                }
            }).start();
        }
    }

    public static final void run$41(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        C468760IJr c468760IJr = (C468760IJr) aRunnableS347S0100000_11.l0;
        int i = c468760IJr.o3.LIZIZ;
        if (i != 0 && i != 4 && i != 5) {
            c468760IJr.LLIIZ();
            c468760IJr.s7.LIZIZ.LLD = c468760IJr.L0.LIZJ();
            c468760IJr.s7.LJJJJIZL(c468760IJr.kg, c468760IJr.L0.LIZIZ());
            c468760IJr.s7.LJJJLIIL();
            return;
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        String strLJ = c468760IJr.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid state: ");
        sb.append(c468760IJr.o3.LIZIZ);
        TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
    }

    public static final void run$42(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        TTVideoEngineImpl tTVideoEngineImpl = (TTVideoEngineImpl) aRunnableS347S0100000_11.l0;
        int i = tTVideoEngineImpl.o3.LIZIZ;
        if (i != 0 && i != 4 && i != 5) {
            tTVideoEngineImpl.LLILL();
            tTVideoEngineImpl.z7.LIZIZ.LLD = tTVideoEngineImpl.L0.LIZJ();
            tTVideoEngineImpl.z7.LJJJJIZL(tTVideoEngineImpl.Sg, tTVideoEngineImpl.L0.LIZIZ());
            tTVideoEngineImpl.z7.LJJJLIIL();
            return;
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        String strLJ = tTVideoEngineImpl.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid state: ");
        sb.append(tTVideoEngineImpl.o3.LIZIZ);
        TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
    }

    public static final void run$8(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        MiniGameView contextContentView;
        C305640Brj c305640Brj;
        C0J2P c0j2p = (C0J2P) aRunnableS347S0100000_11.l0;
        if (c0j2p.LIZ.isVConsoleSwitchOn() && (c305640Brj = (contextContentView = c0j2p.LIZ.getContextContentView()).g) != null) {
            c305640Brj.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            c305640Brj.setBackgroundColor(805306367);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388691;
            contextContentView.a.getApplicationContext();
            layoutParams.leftMargin = (int) C496360JRv.LIZIZ(10.0f);
            contextContentView.a.getApplicationContext();
            layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(15.0f);
            C496360JRv.LJIIZILJ(c305640Brj);
            contextContentView.getRootLayout().addView(c305640Brj, layoutParams);
        }
    }

    public static final void run$21(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        double lastCpuRate;
        int lastFps;
        C0JGA c0jga = (C0JGA) aRunnableS347S0100000_11.l0;
        WeakReference<C305640Brj> weakReference = c0jga.g;
        if (weakReference != null && weakReference.get() != null) {
            C305640Brj c305640Brj = c0jga.g.get();
            c305640Brj.getClass();
            StringBuffer stringBuffer = new StringBuffer();
            PerformanceService performanceService = (PerformanceService) c305640Brj.a.getService(PerformanceService.class);
            if (performanceService.getLastCpuRate() > 0.0d) {
                lastCpuRate = performanceService.getLastCpuRate();
            } else {
                lastCpuRate = 0.0d;
            }
            if (performanceService.getLastFps() > 0) {
                lastFps = performanceService.getLastFps();
            } else {
                lastFps = 0;
            }
            long lastMemoryPss = 0;
            if (performanceService.getLastMemoryPss() > 0) {
                lastMemoryPss = performanceService.getLastMemoryPss();
            }
            stringBuffer.append("FPS:");
            stringBuffer.append(lastFps);
            stringBuffer.append(" Mem:");
            stringBuffer.append(lastMemoryPss);
            if (lastCpuRate > 0.0d) {
                stringBuffer.append(" CPU:");
                stringBuffer.append(lastCpuRate);
                stringBuffer.append("%");
            }
            AppBrandLogger.d("performance ", stringBuffer.toString());
            c305640Brj.setText(stringBuffer);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$30(Y.ARunnableS347S0100000_11 r5) {
        /*
            java.lang.Object r4 = r5.l0
            X.0J50 r4 = (X.C0J50) r4
            com.minigame.merge.miniapp.business.ui.BdpTitleBarService r0 = r4.s
            com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar r1 = r0.getAbsGameTitleBar()
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r4.u
            boolean r0 = r0.isLaunchWithFloatStyle()
            r3 = 1
            if (r0 == 0) goto L18
            if (r1 == 0) goto L18
            r1.setXScreenSlideIconVisibility(r3)
        L18:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r2 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r2
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 != 0) goto L50
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r1 = 0
            java.lang.String r0 = "activity is null when showLiveWindowView"
            r5[r1] = r0
            java.lang.String r0 = "MiniAppContainerView"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r5)
            if (r2 == 0) goto L4d
        L3a:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = X.C0J5F.LIZIZ(r0)
            if (r0 != 0) goto L4d
            r2.onFirstFramePaint()
        L4d:
            r4.x = r3
            return
        L50:
            if (r2 == 0) goto L4d
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = X.C0J5F.LIZIZ(r0)
            if (r0 != 0) goto L3a
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            boolean r0 = r0.isSCGame()
            if (r0 != 0) goto L80
            kotlin.Lazy<org.json.JSONObject> r0 = com.minigame.merge.miniapp.MiniGameCloudSettings.LIZ
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = X.C481170InA.LIZIZ(r0)
            if (r0 == 0) goto L3a
        L80:
            int r1 = r4.h
            r0 = 3
            if (r1 != r0) goto L3a
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.getSchemeInfo()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.toSchema()
        L95:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.v
            r2.showLiveWindowView(r0, r1)
            goto L3a
        L9b:
            java.lang.String r1 = ""
            goto L95
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS347S0100000_11.run$30(Y.ARunnableS347S0100000_11):void");
    }

    public static final void run$50(ARunnableS347S0100000_11 aRunnableS347S0100000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aRunnableS347S0100000_11.l0;
        C473260IaP c473260IaP = new C473260IaP("mp_enter_success", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("block_gid", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getBlockGid());
        c473260IaP.LIZ.kv("lang", LocaleManager.getInst().getCurrentLang(BdpBaseApp.getApplication()));
        c473260IaP.LIZ.kv("is_outer", bdpAppContext.getAppInfo().getIsOuter());
        c473260IaP.LIZ.kv("enter_type", ((FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class)).getPlayCardInfo().optString("enter_type"));
        c473260IaP.LIZ.kv("chat_type", bdpAppContext.getAppInfo().getSchemeInfo().getCustomField("chat_type"));
        c473260IaP.LIZ.kv("load_type", C482310Ip0.LJI(bdpAppContext));
        c473260IaP.LIZ.addKVJsonObject(((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson());
        c473260IaP.LIZIZ(Integer.valueOf(bdpAppContext.getAppInfo().isLandScape() ? 1 : 0), "orientation");
        try {
            JSONObject jSONObject = new JSONObject(bdpAppContext.getAppInfo().getBdpLog());
            String strOptString = jSONObject.optString("sb_msg_id");
            String strOptString2 = jSONObject.optString("sb_template_id");
            String strOptString3 = jSONObject.optString("sb_notify_id");
            String strOptString4 = jSONObject.optString("is_doudi_pic");
            if (!TextUtils.isEmpty(strOptString)) {
                c473260IaP.LIZIZ(strOptString, "subscribe_msg_id");
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                c473260IaP.LIZIZ(strOptString2, "subscribe_template_id");
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                c473260IaP.LIZIZ(strOptString3, "subscribe_notify_id");
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                c473260IaP.LIZIZ(strOptString4, "is_doudi_pic");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.inn18", "lambda$mpEnterSuccess$1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("InnerEventHelper", e);
        }
        c473260IaP.LIZ();
    }

    public ARunnableS347S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
