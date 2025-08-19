package X;

import Y.ARunnableS155S0000000_27;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.LiveClassPreloadOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fps.DropFrameSettings;
import com.ss.android.ugc.aweme.impl.CommercializeOptImpl;
import com.ss.android.ugc.aweme.interfaces.ICommercializeOptService;
import com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService;
import com.ss.android.ugc.aweme.spi.services.FpsMonitorExtraPropertyInjectServiceImpl;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Random;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289590jYQ {
    public static long LIZ = -1;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static boolean LJ;
    public static boolean LJFF;
    public static final ARunnableS155S0000000_27 LJI = new ARunnableS155S0000000_27(77);
    public static final ARunnableS155S0000000_27 LJII = new ARunnableS155S0000000_27(78);
    public static String LJIIIIZZ = null;
    public static int LJIIIZ = -1;
    public static boolean LJIIJ = false;
    public static final HandlerC1288830jXC LJIIJJI;
    public static boolean LJIIL;
    public static final IFpsMonitorExtraPropertyInjectService LJIILIIL;
    public static String LJIILJJIL;
    public static String LJIILL;
    public static int LJIILLIIL;
    public static boolean LJIIZILJ;
    public static boolean LJIJ;
    public static final C1289610jYS LJIJI;
    public static String LJIJJ;
    public static float LJIJJLI;
    public static long LJIL;
    public static final C1289600jYR LJJ;

    public static void LJII() {
        FpsMonitorFactory.LIZ("transition_comment").start();
        C1275900jCL.LIZ(3);
    }

    public static void LJIIIIZZ() {
        FpsMonitorFactory.LIZ("transition_detail").start();
    }

    public static void LIZIZ() {
        if (LJ) {
            Lazy lazy = DropFrameSettings.LIZ;
            ThreadUtils.LIZ(LJI);
            LJIIIZ();
        }
        if (LJFF) {
            ThreadUtils.LIZ(LJII);
            LJFF = false;
            C20302414Pj.LIZIZ("video_play");
        }
    }

    public static void LJIIIZ() {
        LJ = false;
        FpsMonitorFactory.LIZ("video_play").stop();
        if (C2377771Hvo.LIZJ("video_play") && C1289130jXg.LIZ().LIZIZ()) {
            C2377771Hvo.LIZIZ("video_play");
        }
    }

    public static long LIZLLL() {
        Long lValueOf;
        if (LIZ == -1) {
            C962130b2G c962130b2GLJ = C1289520jYJ.LIZ.LIZ().LJ();
            if (c962130b2GLJ != null) {
                lValueOf = Long.valueOf(c962130b2GLJ.LIZLLL());
            } else {
                lValueOf = null;
            }
            LIZ = C0G0D.LJII(lValueOf);
        }
        return LIZ;
    }

    public static void LJI() {
        HandlerC1288830jXC handlerC1288830jXC;
        Integer numValueOf;
        if (!LJIIJ) {
            return;
        }
        if (LJIIIZ == -1) {
            C962130b2G c962130b2GLJ = C1289520jYJ.LIZ.LIZ().LJ();
            if (c962130b2GLJ != null) {
                numValueOf = Integer.valueOf(c962130b2GLJ.LIZJ());
            } else {
                numValueOf = null;
            }
            LJIIIZ = C0G0D.LJI(numValueOf);
        }
        if (LJIIIZ > 0 && (handlerC1288830jXC = LJIIJJI) != null) {
            handlerC1288830jXC.sendEmptyMessageDelayed(1000, new Random().nextInt(LJIIIZ));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0jYS] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0jYR] */
    static {
        IFpsMonitorExtraPropertyInjectService iFpsMonitorExtraPropertyInjectServiceLJIIIZ;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0jXC
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message message) {
                String simpleName;
                HandlerC1288830jXC handlerC1288830jXC = C1289590jYQ.LJIIJJI;
                if (handlerC1288830jXC != null && C1289590jYQ.LJIIIZ > 0) {
                    int i = message.what;
                    if (i != 1000) {
                        if (i == 1001) {
                            QmiHandler.removeMessages2(handlerC1288830jXC, 1000);
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeMessages2(handlerC1288830jXC, 1000);
                    Activity topResumeActivity = AppMonitor.INSTANCE.getTopResumeActivity();
                    if (topResumeActivity != null) {
                        simpleName = topResumeActivity.getClass().getSimpleName();
                    } else {
                        simpleName = "none";
                    }
                    C1289590jYQ.LJIJJ = simpleName;
                    RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.LIZ("random_sample").LIZ(C1289590jYQ.LJIJJ, "activity");
                    realFpsMonitorLIZ.setMonitorListener(C1289590jYQ.LJJ);
                    realFpsMonitorLIZ.LJI(C1289590jYQ.LJIILIIL.LIZLLL());
                    realFpsMonitorLIZ.LJIIIIZZ(5000L);
                    handlerC1288830jXC.sendEmptyMessageDelayed(1000, C1289590jYQ.LJIIIZ);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FpsReportHelper_<clinit>_mRandomSampleHandler");
        LJIIJJI = (HandlerC1288830jXC) transmitHandler;
        LJIIL = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFpsMonitorExtraPropertyInjectService.class, false);
        if (serviceFromMap != null) {
            iFpsMonitorExtraPropertyInjectServiceLJIIIZ = (IFpsMonitorExtraPropertyInjectService) serviceFromMap;
        } else {
            iFpsMonitorExtraPropertyInjectServiceLJIIIZ = FpsMonitorExtraPropertyInjectServiceImpl.LJIIIZ();
        }
        LJIILIIL = iFpsMonitorExtraPropertyInjectServiceLJIIIZ;
        LJIILJJIL = null;
        LJIILL = "undefine";
        LJIILLIIL = 0;
        LJIIZILJ = false;
        LJIJ = false;
        LJIJI = new C1289640jYV() { // from class: X.0jYS
            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onSampleDismiss(String str) {
                IFpsMonitorListener.DefaultImpls.onSampleDismiss(this, str);
                C1289590jYQ.LJIILJJIL = null;
                C1289590jYQ.LJIILLIIL = 0;
                C1289590jYQ.LJIIZILJ = false;
            }

            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStop(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("activity_switch");
                if (fpsMonitorLIZ != null) {
                    fpsMonitorLIZ.LIZ(C1289590jYQ.LJIILL, "from_activity").LIZ(C1289590jYQ.LJIILJJIL, "to_activity");
                }
                C1289590jYQ.LJIILJJIL = null;
                C1289590jYQ.LJIILLIIL = 0;
                C1289590jYQ.LJIIZILJ = false;
            }
        };
        LJIJJ = "none";
        LJIJJLI = -1.0f;
        LJIL = 0L;
        LJJ = new C1289640jYV() { // from class: X.0jYR
            @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onDropFrameCount(float f) {
                IFpsMonitorListener.DefaultImpls.onDropFrameCount(this, f);
                C1289590jYQ.LJIJJLI = f;
                C1289590jYQ.LJIL = System.currentTimeMillis();
            }
        };
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transition_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.getLiveLinkerFunctionType() != null) {
            return aweme.getLiveLinkerFunctionType();
        }
        if (aweme.getAuthor() == null || !aweme.getAuthor().isLive()) {
            return null;
        }
        return "live_head";
    }

    public static String LJFF(Aweme aweme) {
        if (aweme == null) {
            return "others";
        }
        if (aweme.isAd()) {
            return "ad";
        }
        if (aweme.isMixAweme()) {
            return "mix";
        }
        if (aweme.isSeriesAweme()) {
            return "playlet";
        }
        if (aweme.isHotListAweme()) {
            return "hot";
        }
        if (aweme.isLive()) {
            return "live";
        }
        if (aweme.isVS()) {
            return "vs";
        }
        if (aweme.getDistributeType() == 2) {
            return "long";
        }
        if (aweme.getAwemeType() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type_");
            sb.append(aweme.getAwemeType());
            return StringBuilderCache.release(sb);
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static void LIZ(String type, int i, int i2, Aweme aweme) {
        boolean z;
        ICommercializeOptService iCommercializeOptServiceLIZ;
        String str;
        String strLJFF = LJFF(aweme);
        Lazy lazy = DropFrameSettings.LIZ;
        if (aweme == null) {
            return;
        }
        FpsMonitorFactory.Companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(type);
        if (fpsMonitorLIZ == null) {
            return;
        }
        LiveClassPreloadOptAB.LIZ.getClass();
        if (((Number) LiveClassPreloadOptAB.LIZIZ.getValue()).intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && "live".equals(strLJFF)) {
            C1140850fgW.LIZ();
        }
        if (TextUtils.equals(strLJFF, "ad")) {
            C708902iy.LIZJ(2);
        }
        fpsMonitorLIZ.putExtra("launch_vv", Integer.valueOf(i2));
        if (i == -1) {
            fpsMonitorLIZ.putExtra("pre_video", strLJFF);
            Intrinsics.checkNotNullParameter(type, "type");
            C1289540jYL c1289540jYLLIZ = C1289510jYI.LIZ(type);
            String str2 = aweme.configType;
            Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
            c1289540jYLLIZ.LIZIZ("pre_config_type", str2);
            c1289540jYLLIZ.LIZ(Boolean.valueOf(aweme.isHorizontal()), "pre_horizontal_type");
            c1289540jYLLIZ.LIZ(Integer.valueOf(C1289510jYI.LIZIZ(aweme)), "pre_anchor_type");
            c1289540jYLLIZ.LIZ(Long.valueOf(C1289510jYI.LIZJ(aweme)), "pre_danmaku_cnt");
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null && (str = feedEventCardInfo.schema) != null) {
                c1289540jYLLIZ.LIZIZ("pre_bullet_schema", str);
            }
            String strLJ = LJ(aweme);
            if (!TextUtils.isEmpty(strLJ)) {
                fpsMonitorLIZ.putExtra("pre_sub_type", strLJ);
            }
        } else if (i == 0) {
            fpsMonitorLIZ.putExtra("current_video", strLJFF);
            if (!LJIIL && "live".equals(strLJFF)) {
                fpsMonitorLIZ.putExtra("is_cold_boot_live", Boolean.TRUE);
                LJIIL = true;
            } else {
                fpsMonitorLIZ.putExtra("is_cold_boot_live", Boolean.FALSE);
            }
            C1289510jYI.LIZLLL(aweme, type);
            String strLJ2 = LJ(aweme);
            if (!TextUtils.isEmpty(strLJ2)) {
                fpsMonitorLIZ.putExtra("current_sub_type", strLJ2);
            }
        } else if (i == 1) {
            fpsMonitorLIZ.putExtra("next_video", strLJFF);
            C1289510jYI.LJ(fpsMonitorLIZ, type, aweme);
            String strLJ3 = LJ(aweme);
            if (!TextUtils.isEmpty(strLJ3)) {
                fpsMonitorLIZ.putExtra("next_sub_type", strLJ3);
            }
        }
        if (C21629519e6.LJJLI(aweme)) {
            fpsMonitorLIZ.LIZ("story", "business_scene");
        }
        if (C21629519e6.LJJJLZIJ(aweme)) {
            fpsMonitorLIZ.LIZ(1, "is_story");
        }
        if (C21629519e6.LJJL(aweme)) {
            fpsMonitorLIZ.LIZ(1, "is_24_story");
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeOptService.class, false);
        if (serviceFromMap != null) {
            iCommercializeOptServiceLIZ = (ICommercializeOptService) serviceFromMap;
        } else {
            iCommercializeOptServiceLIZ = CommercializeOptImpl.LIZ();
        }
        JSONObject adFpsMonitorInfo = iCommercializeOptServiceLIZ.getAdFpsMonitorInfo(aweme);
        if (adFpsMonitorInfo != null) {
            fpsMonitorLIZ.LIZ(adFpsMonitorInfo, "ad_info");
        }
    }
}
