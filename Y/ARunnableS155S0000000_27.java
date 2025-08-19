package Y;

import X.C01VX;
import X.C0ITO;
import X.C0XNU;
import X.C0XNX;
import X.C1232970i56;
import X.C1237460iCL;
import X.C1238730iEO;
import X.C1256280igh;
import X.C1256520ih5;
import X.C1257910ijK;
import X.C1259950imc;
import X.C1260070imo;
import X.C1261490ip6;
import X.C1261960ipr;
import X.C1262060iq1;
import X.C1262070iq2;
import X.C1262080iq3;
import X.C1262120iq7;
import X.C1262130iq8;
import X.C1262140iq9;
import X.C1262180iqD;
import X.C1262350iqU;
import X.C1267790izG;
import X.C1267810izI;
import X.C1268100izl;
import X.C1269730j2O;
import X.C1269860j2b;
import X.C1271630j5S;
import X.C1272660j77;
import X.C1272670j78;
import X.C1272820j7N;
import X.C1272980j7d;
import X.C1273060j7l;
import X.C1273100j7p;
import X.C1273190j7y;
import X.C1273890j96;
import X.C1274920jAl;
import X.C1275880jCJ;
import X.C1278200jG3;
import X.C1278210jG4;
import X.C1278310jGE;
import X.C1282160jMR;
import X.C1282180jMT;
import X.C1282190jMU;
import X.C1283250jOC;
import X.C1283270jOE;
import X.C1284600jQN;
import X.C1289590jYQ;
import X.C1291970jcG;
import X.C1295630jiA;
import X.C13U1;
import X.C13W7;
import X.C1690670tzK;
import X.C1690690tzM;
import X.C20118513gy;
import X.C20234413zf;
import X.C20302414Pj;
import X.C2257221DGj;
import X.C851880XNf;
import X.C997103oM;
import X.InterfaceC1258970il2;
import X.InterfaceC1260470inS;
import X.InterfaceC1262820irF;
import X.InterfaceC1266760ixb;
import X.InterfaceC1268470j0M;
import X.InterfaceC1273900j97;
import X.InterfaceC1274610jAG;
import X.InterfaceC20056613Sv;
import Y.ARunnableS11S0200100_27;
import Y.ARunnableS155S0000000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.android.ug.Log;
import com.bytedance.apm6.java_alloc.JavaAllocReporter;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.jarvis.core.scene.monitor.SpikeCheckThread;
import com.bytedance.keva.Keva;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.FeedbackPerfDataConsumer;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.network.IExploreApi;
import com.bytedance.libcore.network.IPerfDataReportApi;
import com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector;
import com.bytedance.libcore.perfdataconsumer.ProbePerfDataConsumer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.LockMonitorManager;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.background_task.BackgroundTaskMonitorV2;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.RunnableInfo;
import com.bytedance.scalpel.simplelaunch.SimpleLaunchMonitor;
import com.bytedance.sysoptimizer.JavaFrameInfoOpt;
import com.bytedance.sysoptimizer.TransactionTooLargeOpt;
import com.google.gson.Gson;
import com.squareup.wire.Message;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.annotation.Mark;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedType;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestBusinessOptAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.JavaAllocAnrMonitorAB;
import com.ss.android.ugc.aweme.experiment.JavaAllocMonitorReportRIG;
import com.ss.android.ugc.aweme.experiment.JitBlockExperiment;
import com.ss.android.ugc.aweme.experiment.LockSampleAB;
import com.ss.android.ugc.aweme.experiment.PreloadParseAdapterAB;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.FeedApiUsePostExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.jarvis.settings.JarvisConfig;
import com.ss.android.ugc.aweme.jarvis.settings.experiencemap.JarvisExpMapConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.condition.BlockDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.legoImp.task.ApplogUserTask;
import com.ss.android.ugc.aweme.net.preload.TTnetSoPreloadTask;
import com.ss.android.ugc.aweme.player.dasp.DaspSignalMonitor;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp;
import com.ss.android.ugc.aweme.video.experiment.SimKitIniInWorkThreadExp;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ARunnableS155S0000000_27 implements Runnable {
    public final int $t;

    public static final void run$31(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
    }

    public static final void run$80(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        SpikeCheckThread.LIZ();
        throw null;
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
                C1269860j2b.LIZ();
                break;
            case 9:
                DeepLinkImpl.lambda$getAppIntent$13();
                break;
            case 10:
                C1271630j5S.LIZ;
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
                FeedType.AnonymousClass1.a;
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
                FeedApi.LIZ;
                break;
            case 24:
                LegoPreloadManager.handlePreload("render_first_frame");
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                LegoPreloadManager.handlePreload("render_first_frame_1");
                break;
            case 26:
                LegoPreloadManager.handlePreload("render_first_frame_2");
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                LegoPreloadManager.handlePreload("render_first_frame_4");
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                LegoPreloadManager.handlePreload("render_first_frame_2");
                break;
            case 30:
                LegoPreloadManager.handlePreload("render_first_frame_4");
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                LegoPreloadManager.handlePreload("render_first_frame");
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                LegoPreloadManager.handlePreload("render_first_frame_1");
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                C20234413zf.Z;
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
                C2257221DGj.LIZIZ();
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                C1260070imo.LIZ("BACKGROUND");
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                ApplogUserTask.LIZ();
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
                C20118513gy.LIZIZ();
                break;
            case 60:
                C13W7.LIZIZ();
                break;
            case 61:
                run$61(this);
                break;
            case BaseNotice.CREATOR /* 62 */:
                run$62(this);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                run$63(this);
                break;
            case 64:
                run$64(this);
                break;
            case 65:
                C20118513gy.LIZIZ();
                break;
            case 66:
                C13W7.LIZIZ();
                break;
            case 67:
                run$67(this);
                break;
            case 68:
                run$68(this);
                break;
            case 69:
                run$69(this);
                break;
            case 70:
                run$70(this);
                break;
            case 71:
                run$71(this);
                break;
            case 72:
                Jarvis.nativeInitOnMain(ThreadMethodProxy.currentThread());
                break;
            case 73:
                run$73(this);
                break;
            case 74:
                run$74(this);
                break;
            case 75:
                run$75(this);
                break;
            case 76:
                run$76(this);
                break;
            case 77:
                C1289590jYQ.LJIIIZ();
                break;
            case 78:
                run$78(this);
                break;
            case 79:
                run$79(this);
                break;
            case 80:
                run$80(this);
                break;
            case 81:
                run$81(this);
                break;
            case 82:
                run$82(this);
                break;
            case 83:
                run$83(this);
                break;
            case 84:
                run$84(this);
                break;
            case 85:
                run$85(this);
                break;
            case 86:
                run$86(this);
                break;
            case 87:
                run$87(this);
                break;
            case 88:
                run$88(this);
                break;
            case 89:
                run$89(this);
                break;
            case 90:
                run$90(this);
                break;
            case 91:
                C1272660j77.LIZ();
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$11(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1262060iq1.LIZIZ().LJFF();
    }

    public static final void run$28(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Lego.INSTANCE.firstRenderWithTimeout();
    }

    public static final void run$46(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1262060iq1.LIZIZ().LJFF();
    }

    public static final void run$55(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1690670tzK.LJII().LJLJJL();
    }

    public static final void run$57(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Lazy lazy = DaspSignalMonitor.LIZ;
        DaspSignalMonitor.LIZ();
    }

    public static final void run$61(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Lazy lazy = PlayerBmfSrExp.LIZ;
        PlayerBmfSrExp.LIZJ();
    }

    public static final void run$64(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Lazy lazy = DaspSignalMonitor.LIZ;
        DaspSignalMonitor.LIZ();
    }

    public static final void run$71(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Network network = Network.LIZ;
        Network.LJ();
    }

    public static final void run$82(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        JitBlockExperiment.LIZJ = false;
        JitBlock.lightJitBlockStop();
    }

    public static final void run$0(ARunnableS155S0000000_27 aRunnableS155S0000000_27) throws Throwable {
        if (C1269730j2O.LIZ) {
            C1269730j2O.LIZ = false;
            C997103oM.LIZ.LJIILIIL();
        }
    }

    public static final void run$12(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Jarvis.LIZLLL();
        Npth.removeTag("jarvisEnabled");
    }

    public static final void run$14(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        int i = FeedType.AnonymousClass1.a;
        SplashAdServices.LIZ().LJI();
    }

    public static final void run$16(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1237460iCL.LIZLLL = Keva.getRepo("ab_repo_cold_boot").getInt("main_thread_pool_opt_pool_size", 5);
    }

    public static final void run$17(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        BlockHelper.beginBlock();
        C1256280igh.LIZIZ++;
    }

    public static final void run$19(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (C1256280igh.LIZIZ < 2) {
            BlockHelper.endBlock();
        }
        C1256280igh.LIZIZ--;
    }

    public static final void run$20(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1237460iCL.LIZIZ = Keva.getRepo("ab_repo_cold_boot").getBoolean("main_thread_pool_opt_enable", false);
    }

    public static final void run$21(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Keva.getRepo("ab_repo_cold_boot").getInt("main_thread_pool_opt_version", 1);
    }

    public static final void run$35(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        int i = C20234413zf.Z;
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_recommend_fragment_view_created_duration", false);
        }
    }

    public static final void run$38(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_main_measure_duration", false);
        c1259950imc.LIZLLL("cold_boot_main_measure_to_focus", false);
    }

    public static final void run$39(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_main_measure_duration", false);
        c1259950imc.LIZLLL("cold_boot_main_measure_to_focus", false);
    }

    public static final void run$48(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (C1261960ipr.LIZ.LJIIJ()) {
            MonitorJni.startOrStopAllocatedMonitor(false, null);
        }
    }

    public static final void run$50(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LJII();
    }

    public static final void run$51(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LJII();
    }

    public static final void run$52(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZ();
    }

    public static final void run$53(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        FeedbackServiceProxy.INSTANCE.getFeedbackService().LJIIIIZZ();
    }

    public static final void run$58(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS155S0000000_27(55));
    }

    public static final void run$6(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (C1261960ipr.LIZ.LJIIJ()) {
            MonitorJni.startOrStopAllocatedMonitor(false, null);
        }
    }

    public static final void run$62(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (PlayerSettingCenter.INSTANCE.getVC2_DEC_DSP_MODE() > 0) {
            C20118513gy.LIZ();
        }
    }

    public static final void run$67(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (PlayerSettingCenter.INSTANCE.getVC2_DEC_DSP_MODE() > 0) {
            C20118513gy.LIZ();
        }
    }

    public static final void run$74(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.BLOCK_CONDITIONS, 0);
        BlockDegradeCondition.INSTANCE.reschedule();
    }

    public static final void run$75(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (C1257910ijK.LIZ != null) {
            C1257910ijK.LIZ.LIZLLL = false;
        }
    }

    public static final void run$78(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1289590jYQ.LJFF = false;
        C20302414Pj.LIZIZ("video_play");
    }

    public static final void run$83(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1272980j7d c1272980j7dLIZ = C1272980j7d.LIZ();
        int[] iArr = c1272980j7dLIZ.LIZ;
        iArr[0] = c1272980j7dLIZ.LIZIZ;
        IExploreApi.CC.reportSampled(iArr);
    }

    public static final void run$84(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Npth.setAttachUserData(C1268100izl.LIZIZ(), CrashType.ALL);
    }

    public static final void run$85(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        TTnetSoPreloadTask.LIZ("sscronet");
        TTnetSoPreloadTask.LIZJ();
    }

    public static final void run$90(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1273190j7y c1273190j7y = C1272670j78.LIZ;
        C1272670j78.LJI(SAppContext.LIZ.context(), false);
    }

    public static final void run$18(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1237460iCL.LJFF = Keva.getRepo("ab_repo_cold_boot").getInt("main_thread_pool_opt_keep_alive_time", 3000);
    }

    public static final void run$3(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        long jLIZLLL;
        InterfaceC1274610jAG interfaceC1274610jAG = SimpleLaunchMonitor.LJI;
        if (interfaceC1274610jAG == null) {
            jLIZLLL = PageSessionHandleDelay.DEFAULT;
        } else {
            jLIZLLL = interfaceC1274610jAG.LIZLLL();
        }
        C0ITO.LIZ.LIZ().postDelayed(new ARunnableS363S0100000_27(SimpleLaunchMonitor.LJIIIZ, 20), jLIZLLL);
    }

    public static final void run$36(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        int i = C20234413zf.Z;
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("main_fragment_resume_to_recommend_view_created", false);
            c1259950imc.LIZLLL("feed_recommend_fragment_view_created_duration", false);
        }
    }

    public static final void run$37(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        int i = C20234413zf.Z;
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            CommonFeedServiceImpl.LJJJ().LJIIIZ().LIZ(16);
        } else {
            CommonFeedServiceImpl.LJJJ().LJI().LIZ(16);
        }
    }

    public static final void run$4(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        long jLJFF;
        InterfaceC1274610jAG interfaceC1274610jAG = SimpleLaunchMonitor.LJI;
        if (interfaceC1274610jAG == null) {
            jLJFF = 4000;
        } else {
            jLJFF = interfaceC1274610jAG.LJFF();
        }
        C0ITO.LIZ.LIZ().postDelayed(new ARunnableS363S0100000_27(SimpleLaunchMonitor.LJIIJ, 21), jLJFF);
    }

    public static final void run$79(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        C1267810izI.LIZ = false;
        C1275880jCJ.LIZIZ("system_launch");
        if (C1267790izG.LIZLLL != null) {
            C1262350iqU.LIZIZ().LJ(C1267790izG.LIZLLL);
            C1267790izG.LIZLLL = null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0irE] */
    public static final void run$87(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        final ?? r2 = new InterfaceC1262820irF() { // from class: X.0irE
        };
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(defaultUncaughtExceptionHandler, r2) { // from class: X.0irD
            public final Thread.UncaughtExceptionHandler LIZ;
            public final InterfaceC1262820irF LIZIZ;

            {
                this.LIZIZ = r2;
                this.LIZ = defaultUncaughtExceptionHandler;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                Context context;
                try {
                    if ((th instanceof OutOfMemoryError) && this.LIZIZ != null) {
                        C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
                        if (c1262610iqu.LIZ != null) {
                            Map<String, String> mapLIZIZ = C1262850irI.LIZIZ("oom");
                            C1262850irI.LIZJ(1, mapLIZIZ);
                            InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu.LIZ(2);
                            if (interfaceC1262660iqzLIZ != null) {
                                C1261800ipb c1261800ipb = c1262610iqu.LIZ;
                                if (c1261800ipb == null) {
                                    context = null;
                                } else {
                                    context = c1261800ipb.LIZ;
                                }
                                Intrinsics.checkNotNull(context);
                                interfaceC1262660iqzLIZ.LIZJ(context, mapLIZIZ, true);
                            }
                        }
                    }
                } finally {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.LIZ;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            }
        });
    }

    public static final void run$88(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (C1232970i56.LIZ()) {
            synchronized (C1232970i56.class) {
                if (C1232970i56.LIZLLL != 0) {
                    C1232970i56.LIZ = false;
                }
            }
        }
    }

    public static final void run$89(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
            if (interfaceC1273900j97 != null) {
                interfaceC1273900j97.LIZIZ();
            }
            InterfaceC1273900j97 interfaceC1273900j972 = C1272820j7N.LIZ;
            if (interfaceC1273900j972 != null) {
                interfaceC1273900j972.LIZLLL(C1273890j96.LIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lib.sca11", "pre2loo1obs4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$1(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        ScalpelTaskPerfCollector.LIZIZ.getClass();
        if (ScalpelTaskPerfCollector.LJII.size() != 0) {
            C0ITO.LIZ.LIZ().post(new ARunnableS155S0000000_27(2));
        }
        int i = ScalpelTaskPerfCollector.LIZJ + 1;
        ScalpelTaskPerfCollector.LIZJ = i;
        if (i <= 3) {
            C0ITO.LIZ.LIZ().postDelayed(ScalpelTaskPerfCollector.LJIIIIZZ, 20000L);
        }
    }

    public static final void run$13(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        AttachUserData attachUserData = new AttachUserData() { // from class: X.0inR
            @Override // com.bytedance.crash.AttachUserData
            public final Map getUserData(CrashType crashType) {
                if (Jarvis.LIZIZ()) {
                    int appId = AppContextManager.INSTANCE.getAppId();
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Keva.getRepo("jarvis.anr.crash").storeLong("anr.time", jCurrentTimeMillis);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addAttachUserDataTime: ");
                    sb.append(jCurrentTimeMillis);
                    Log.i("Jarvis.ANR", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("https://rig.bytedance.net/expert_system/flame_diagram?aid=");
                    sb2.append(appId);
                    sb2.append("&device_id=");
                    sb2.append(deviceId);
                    sb2.append("&current_time_ms=");
                    sb2.append(jCurrentTimeMillis);
                    return Collections.singletonMap("anr_jarvis_trace", StringBuilderCache.release(sb2));
                }
                return null;
            }
        };
        CrashType crashType = CrashType.ANR;
        Npth.addAttachUserData(attachUserData, crashType);
        Npth.registerPreCrashCallback(new InterfaceC1266760ixb() { // from class: X.0inL
            @Override // X.InterfaceC1266760ixb
            public final void LIZ(long j, CrashType crashType2) {
                long jUptimeMillis;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Jarvis.LIZIZ()) {
                    jUptimeMillis = JarvisClock.uptimeMillis();
                } else {
                    jUptimeMillis = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init=");
                sb.append(Jarvis.LIZIZ());
                StringBuilderCache.release(sb);
                try {
                    if (Jarvis.LIZIZ()) {
                        C1258720ikd.LIZIZ(j, jCurrentTimeMillis, jUptimeMillis);
                        if (((Boolean) JavaAllocAnrMonitorAB.LIZJ.getValue()).booleanValue()) {
                            C440490H8y.LIZ().post(new ARunnableS155S0000000_27(11));
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app24.awe43", "lambda$initNpthAnrCallback$18", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C1261570ipE.LIZJ(C1282220jMX.LJJIJIL, j, "");
            }
        }, crashType);
        Npth.registerANRCallback(new InterfaceC1258970il2() { // from class: X.0inQ
        });
        Npth.registerAnrUploadCallback(new InterfaceC1260470inS() { // from class: X.0inM
            @Override // X.InterfaceC1260470inS
            public final void LIZ(long j, JSONObject jSONObject) {
                long j2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init=");
                sb.append(Jarvis.LIZIZ());
                StringBuilderCache.release(sb);
                if (Jarvis.LIZIZ()) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if (C1256520ih5.LIZLLL) {
                        j2 = 0;
                    } else {
                        j2 = 5000;
                    }
                    C440490H8y.LIZIZ().postDelayed(new ARunnableS11S0200100_27(applicationContext, jSONObject, j, 1), j2);
                }
            }
        });
        Npth.registerOOMCallback(new IOOMCallback() { // from class: X.0inP
            @Override // com.bytedance.crash.IOOMCallback
            public final void onCrash(CrashType crashType2, Throwable th, Thread thread, long j) {
                C1261570ipE.LIZJ(C1282220jMX.LJJIJL, j, "");
            }
        });
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0inN
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType2, String str, Thread thread) {
                C1261570ipE.LIZJ(C1282220jMX.LJJIJLIJ, System.currentTimeMillis(), "");
            }
        }, CrashType.JAVA);
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0inO
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType2, String str, Thread thread) {
                C1261570ipE.LIZJ(C1282220jMX.LJJIL, System.currentTimeMillis(), "");
            }
        }, CrashType.NATIVE);
    }

    public static final void run$22(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        Gson gson = GsonProvider.CC.get().getGson();
        if (ABManager.getInstance().getBooleanValue(true, "preload_feed_adapter_enable", 31744, false)) {
            gson.getAdapter(FeedItemList.class);
        }
        if (PreloadParseAdapterAB.LIZIZ(1)) {
            gson.getAdapter(AwemeRawAd.class);
            gson.getAdapter(RelationLabelExtra.class);
        }
    }

    public static final void run$49(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).execCommand(new C1282180jMT(new C1282160jMR()));
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).execCommand(new C1282190jMU(new C1282160jMR()));
        DegradeManager.LIZLLL();
    }

    public static final void run$5(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        ByteBuffer allocReportInfo;
        C1262130iq8 c1262130iq8 = new C1262070iq2().LIZ;
        if (c1262130iq8 != null) {
            if (PerfMonitorManager.isSoLoaded() && C1262180iqD.LJIIIZ()) {
                allocReportInfo = MonitorJni.getAllocReportInfo();
            } else {
                allocReportInfo = null;
            }
            C1262180iqD.LJIIJJI(allocReportInfo, c1262130iq8);
            C1262180iqD.LJIIL(allocReportInfo);
        }
    }

    public static final void run$54(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Observable observableDistinctUntilChanged = Observable.merge(appMonitor.getActivityStoppedOb(), appMonitor.getActivityStartedOb()).map(new AFunctionS234S0000000_27(0)).observeOn(Schedulers.io()).distinctUntilChanged();
        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
        Objects.requireNonNull(interfaceC20056613SvLIZ);
        observableDistinctUntilChanged.subscribe(new AConsumerS114S0100000_27(interfaceC20056613SvLIZ, 71), new AConsumerS182S0000000_19(9));
    }

    public static final void run$68(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            FeedbackPerfDataConsumer feedbackPerfDataConsumer = FeedbackPerfDataConsumer.LIZ;
            FeedbackPerfDataConsumer.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.dat17.col19", "res7dat10", "java/lang/Exception", ProfileManager.VERSION);
            C1273100j7p.LIZIZ(Intrinsics.stringPlus("restoreData error ", e.getLocalizedMessage()), "Scalpel");
        }
    }

    public static final void run$42(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            boolean booleanValue = SettingsManager.getInstance().getBooleanValue("BundleSizeTooLargeSwitch", true);
            ALog.i("SysOptimizerTask", "TransactionTooLargeMonitor enabled: " + booleanValue);
            if (booleanValue) {
                C1278310jGE.LIZ = 30720;
                Application application = ApplicationHolder.getApplication();
                if (!C1278310jGE.LIZIZ.getAndSet(true)) {
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0jG1
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            try {
                                ArrayDeque<Pair<WeakReference<Bundle>, String>> arrayDeque = C1278310jGE.LIZJ;
                                if (arrayDeque.size() >= 3) {
                                    arrayDeque.removeFirst();
                                }
                                arrayDeque.addLast(Pair.create(new WeakReference(bundle), activity.getClass().getName()));
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    try {
                        ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jG0
                            @Override // com.bytedance.crash.ICrashCallback
                            public final void onCrash(CrashType crashType, String str, Thread thread) {
                                if (str != null) {
                                    try {
                                        if (str.contains("android.os.TransactionTooLargeException")) {
                                            final Map<String, String> mapLIZIZ = C1278310jGE.LIZIZ();
                                            AttachUserData attachUserData = new AttachUserData() { // from class: X.0LyN
                                                @Override // com.bytedance.crash.AttachUserData
                                                public final Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                                    return mapLIZIZ;
                                                }
                                            };
                                            Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                                            Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        };
                        Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
                        Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "troptra4too3larmo", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", "", th);
        }
    }

    public static final void run$43(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            C1278200jG3 c1278200jG3 = (C1278200jG3) ABManager.getInstance().getValueSafely(true, "java_exception_frame_info_opt", 31744, C1278200jG3.class, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryJavaFrameMonitor ");
            sb.append(c1278200jG3);
            ALog.i("SysOptimizerTask", StringBuilderCache.release(sb));
            if (c1278200jG3 != null && c1278200jG3.LIZ) {
                JavaFrameInfoOpt.start(ApplicationHolder.getApplication(), c1278200jG3.LIZIZ, c1278200jG3.LIZJ, c1278200jG3.LIZLLL, c1278200jG3.LJ, c1278200jG3.LJFF, c1278200jG3.LJI);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trjaframo", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", "", th);
        }
    }

    public static final void run$45(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        if (Build.VERSION.SDK_INT >= 29) {
            C1278210jG4 c1278210jG4 = (C1278210jG4) ABManager.getInstance().getValueSafely(true, "transaction_too_large_opt", 31744, C1278210jG4.class, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransactionTooLargeOptParam ");
            sb.append(c1278210jG4);
            ALog.i("SysOptimizerTask", StringBuilderCache.release(sb));
            if (c1278210jG4 != null && c1278210jG4.LIZ) {
                TransactionTooLargeOpt.start(new TransactionTooLargeOpt.ILog() { // from class: X.0jG5
                    @Override // com.bytedance.sysoptimizer.TransactionTooLargeOpt.ILog
                    public final void d(String str, String str2) {
                        ALog.d(str, str2);
                    }

                    @Override // com.bytedance.sysoptimizer.TransactionTooLargeOpt.ILog
                    public final void e(String str, String str2) {
                        ALog.e(str, str2);
                    }
                }, ApplicationHolder.getApplication(), c1278210jG4.LJII, c1278210jG4.LJIIJ, c1278210jG4.LJIIJJI, c1278210jG4.LIZJ);
            }
        }
    }

    public static final void run$47(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        ByteBuffer allocReportInfo = null;
        if (((Boolean) JavaAllocMonitorReportRIG.LIZ.getValue()).booleanValue()) {
            C1262120iq7 c1262120iq7 = new C1262080iq3().LIZ;
            if (c1262120iq7 != null) {
                if (PerfMonitorManager.isSoLoaded() && C1262180iqD.LJIIIZ()) {
                    allocReportInfo = MonitorJni.getAllocReportInfo();
                }
                C1262180iqD.LJIIJJI(allocReportInfo, c1262120iq7);
                C1262180iqD.LJIIL(allocReportInfo);
                return;
            }
            return;
        }
        C1262140iq9 c1262140iq9 = new JavaAllocReporter().LIZ;
        if (c1262140iq9 == null) {
            return;
        }
        if (PerfMonitorManager.isSoLoaded() && C1262180iqD.LJIIIZ()) {
            allocReportInfo = MonitorJni.getAllocReportInfo();
        }
        C1262180iqD.LJIIJJI(allocReportInfo, c1262140iq9);
        C1262180iqD.LJIIL(allocReportInfo);
    }

    public static final void run$63(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        SimRadar.keyScan("PlayerKitInitHelper", "doCheckInit", new Object[0]);
        if (PlayerSettingCenter.getEnableLinkPGOPlayerPlugin() && PlayerSettingCenter.getEnableUsePGOPlayer() && Process.is64Bit()) {
            ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(65));
        }
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(66), "TASK_VIDEO_PLUGIN_INIT"));
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(67), "TASK_BVC2_DSP_PLUGIN_INIT"));
        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS163S0000000_40(10));
    }

    public static final void run$7(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        String str;
        String strValue;
        int iLIZ = FeedParamsDelayComposeHelper.LIZ();
        if ((iLIZ & 3) > 0 && 1 != 0) {
            FeedApi.LJ(iLIZ);
            IRetrofit iRetrofit = FeedApi.LJFF;
            if (iRetrofit != null && (iRetrofit instanceof InterfaceC1268470j0M)) {
                FeedPreloadRequestBusinessOptAB feedPreloadRequestBusinessOptAB = FeedPreloadRequestBusinessOptAB.LIZ;
                if (((Boolean) FeedApiUsePostExp.LIZ.getValue()).booleanValue()) {
                    str = "feed_api_post";
                } else {
                    str = "feed_api_get";
                }
                try {
                    Iterator it = ArrayIteratorKt.iterator(FeedApi.RetrofitApi.class.getDeclaredMethods());
                    while (it.hasNext()) {
                        Method method = (Method) it.next();
                        Mark mark = (Mark) method.getAnnotation(Mark.class);
                        if (mark != null) {
                            strValue = mark.value();
                        } else {
                            strValue = null;
                        }
                        if (Intrinsics.areEqual(strValue, str)) {
                            System.currentTimeMillis();
                            ((InterfaceC1268470j0M) iRetrofit).LIZ(method);
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.fee196", "finmet", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static final void run$70(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            JarvisExpMapConfig jarvisExpMapConfig = (JarvisExpMapConfig) SettingsManager.getInstance().getValueSafely("jarvis_exp_map_monitor", JarvisExpMapConfig.class, null);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (jarvisExpMapConfig != null) {
                try {
                    KevaSpAopHook.getSharedPreferences(applicationContext, "jarvis.settings.cprf.expmap", 0).edit().putString("jarvis_perf_monitor.expmap", new Gson().toJson(jarvisExpMapConfig, JarvisExpMapConfig.class)).apply();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ja.set1.exp9.JarvisExpMapSettings", "lamset1cha16", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                KevaSpAopHook.getSharedPreferences(applicationContext, "jarvis.settings.cprf.expmap", 0).edit().clear().apply();
            }
            if (C1261490ip6.LIZ.get() && jarvisExpMapConfig == null) {
                C1261490ip6.LIZ(null);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ja.set1.exp9.JarvisExpMapSettings", "lamset1cha16", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$86(ARunnableS155S0000000_27 aRunnableS155S0000000_27) throws JSONException {
        String str;
        if (C1283250jOC.LIZ > -1 && C1283250jOC.LIZ < 1000) {
            int i = C1283250jOC.LIZ;
            C1283270jOE c1283270jOE = LockSampleAB.LIZ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str = "other";
                    } else {
                        str = "first_frame";
                    }
                } else {
                    str = "main_focus";
                }
            } else {
                str = "boot";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("lock_sample_stage", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc20.loc53", "dostodet1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            synchronized (C1284600jQN.class) {
                LockMonitorManager.endLockDetect(jSONObject, true);
            }
            C1283250jOC.LIZ = 1000;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public ARunnableS155S0000000_27(int r3) {
        /*
            r2 = this;
            r2.$t = r3
            switch(r3) {
                case 0: goto Lc;
                case 1: goto Lc;
                case 2: goto Lc;
                case 3: goto Lc;
                case 4: goto Lc;
                case 5: goto Lc;
                case 6: goto Lc;
                case 7: goto Lc;
                case 8: goto Lc;
                case 9: goto Lc;
                case 10: goto Lc;
                case 11: goto Lc;
                case 12: goto Lc;
                case 13: goto Lc;
                case 14: goto L5;
                case 15: goto Lc;
                case 16: goto Lc;
                case 17: goto Lc;
                case 18: goto Lc;
                case 19: goto Lc;
                case 20: goto Lc;
                case 21: goto Lc;
                case 22: goto Lc;
                case 23: goto Lc;
                case 24: goto Lc;
                case 25: goto Lc;
                case 26: goto Lc;
                case 27: goto Lc;
                case 28: goto Lc;
                case 29: goto Lc;
                case 30: goto Lc;
                case 31: goto Lc;
                case 32: goto Lc;
                case 33: goto Lc;
                case 34: goto Lc;
                case 35: goto Lc;
                case 36: goto Lc;
                case 37: goto Lc;
                case 38: goto Lc;
                case 39: goto Lc;
                case 40: goto Lc;
                case 41: goto L5;
                case 42: goto Lc;
                case 43: goto Lc;
                case 44: goto Lc;
                case 45: goto L5;
                case 46: goto Lc;
                case 47: goto Lc;
                case 48: goto Lc;
                case 49: goto Lc;
                case 50: goto Lc;
                case 51: goto Lc;
                case 52: goto Lc;
                case 53: goto Lc;
                case 54: goto Lc;
                case 55: goto Lc;
                case 56: goto Lc;
                case 57: goto Le;
                case 58: goto Lc;
                case 59: goto Lc;
                case 60: goto Lc;
                case 61: goto L12;
                case 62: goto Lc;
                case 63: goto Lc;
                case 64: goto Le;
                case 65: goto Lc;
                case 66: goto Lc;
                case 67: goto Lc;
                case 68: goto Lc;
                case 69: goto Lc;
                case 70: goto Lc;
                case 71: goto L5;
                case 72: goto Lc;
                case 73: goto Lc;
                case 74: goto Lc;
                case 75: goto Lc;
                case 76: goto Lc;
                case 77: goto Lc;
                case 78: goto Lc;
                case 79: goto Lc;
                case 80: goto Lc;
                case 81: goto Lc;
                case 82: goto Lc;
                case 83: goto Lc;
                case 84: goto Lc;
                case 85: goto Lc;
                case 86: goto Lc;
                case 87: goto Lc;
                case 88: goto Lc;
                case 89: goto Lc;
                case 90: goto Lc;
                case 91: goto Lc;
                default: goto L5;
            }
        L5:
            r1 = r2
            com.bytedance.ies.ugc.aweme.network.Network r0 = com.bytedance.ies.ugc.aweme.network.Network.LIZ
        L8:
            r1.<init>()
            return
        Lc:
            r1 = r2
            goto L8
        Le:
            r1 = r2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.player.dasp.DaspSignalMonitor.LIZ
            goto L8
        L12:
            r1 = r2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp.LIZ
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS155S0000000_27.<init>(int):void");
    }

    public static final void run$2(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        PerfDataRequest.Builder builder = new PerfDataRequest.Builder();
        builder.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        Iterator<Triple<Long, PerfInfoType, Message<?, ?>>> it = ScalpelTaskPerfCollector.LJII.iterator();
        while (it.hasNext()) {
            Triple<Long, PerfInfoType, Message<?, ?>> next = it.next();
            List<PerfData> list = builder.datas;
            PerfData.Builder builder2 = new PerfData.Builder();
            builder2.timestamp = next.getFirst();
            builder2.data_type = Integer.valueOf(next.getSecond().getValue());
            ByteString.Companion companion = ByteString.Companion;
            byte[] bArrEncode = next.getThird().encode();
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "_buffer.third.encode()");
            builder2.data = ByteString.Companion.of$default(companion, bArrEncode, 0, 0, 3, null);
            list.add(builder2.build());
        }
        PerfDataRequest perfDataRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequestBuild, "Builder().also { _requestBuilder ->\n                    _requestBuilder.build_time = SAppContext.apkBuildTime()\n                    dataBuffer.forEach { _buffer ->\n                        _requestBuilder.datas.add(\n                            PerfData.Builder().also { _perfBuilder ->\n                                _perfBuilder.timestamp = _buffer.first\n                                _perfBuilder.data_type = _buffer.second.value\n                                _perfBuilder.data = _buffer.third.encode().toByteString()\n\n                            }.build()\n                        )\n                    }\n                }.build()");
        C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequestBuild, null);
        ScalpelTaskPerfCollector.LJII.clear();
        IPerfDataReportApi.LIZ.getClass();
        IPerfDataReportApi.Companion.LIZ(c1274920jAl);
    }

    public static final void run$56(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        CrashlyticsWrapper.log("VideoCachePreloaderInitTask.doCheckInit");
        if (PlayerSettingCenter.getEnableLinkPGOPlayerPlugin() && PlayerSettingCenter.getEnableUsePGOPlayer() && Process.is64Bit()) {
            ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(59));
        }
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(60), "TASK_VIDEO_PLUGIN_INIT"));
        Lazy lazy = PlayerBmfSrExp.LIZ;
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(61), "TASK_BMF_PLUGIN_INIT"));
        Cbof.LIZIZ(C1238730iEO.LIZ(new ARunnableS155S0000000_27(62), "TASK_BVC2_DSP_PLUGIN_INIT"));
        C1295630jiA.LIZLLL();
        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS163S0000000_40(8));
        if (((Boolean) SimKitIniInWorkThreadExp.LIZ.getValue()).booleanValue()) {
            C01VX.LIZ().initInWorkThread();
        } else {
            C13U1.LIZ().LJII();
        }
        if (C1256520ih5.LIZIZ(5) && C1256520ih5.LIZ) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJJL();
        }
        if (PlayerSettingCenter.getNetworkChangeListener()) {
            C1291970jcG.LIZ.LJ();
        }
    }

    public static final void run$69(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        try {
            JarvisConfig jarvisConfig = (JarvisConfig) SettingsManager.getInstance().getValueSafely("jarvis_perf_monitor", JarvisConfig.class, null);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (jarvisConfig != null) {
                try {
                    KevaSpAopHook.getSharedPreferences(applicationContext, "jarvis.settings.cprf", 0).edit().putString("jarvis_perf_monitor", new Gson().toJson(jarvisConfig, JarvisConfig.class)).apply();
                    boolean z = !jarvisConfig.isAsyncInit();
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), "douyin.jarvis.rhea.sync");
                    if (z) {
                        file.createNewFile();
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    try {
                        new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), "douyin.jarvis.rhea.enable").createNewFile();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ja.set1.JarvisSafeMode", "enableJarvisOnNextBoot", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C0XNX c0xnx = new C0XNU() { // from class: X.0XNX
                        @Override // X.C0XNU
                        public final String LJFF() {
                            return "UserFeedbackJarvis";
                        }

                        @Override // X.C0XNU
                        public final List<CustomLogDetailInfo> LJI() {
                            return null;
                        }

                        @Override // X.C0XNU
                        public final boolean LJII() {
                            return false;
                        }

                        @Override // X.C0XNU
                        public final List<CustomStateDetailInfo> LJIIIIZZ() {
                            return null;
                        }

                        @Override // X.C0XNU
                        public final void LJ(C0XNY param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            C1259270ilW.LIZ(param);
                        }

                        @Override // X.C0XNU
                        public final void LJIIIZ(C0XNY param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            C1259270ilW.LIZ(param);
                        }
                    };
                    if (jarvisConfig.getScreenRecordMonitorConfig() != null && jarvisConfig.getScreenRecordMonitorConfig().isOpen() && Jarvis.LIZIZ()) {
                        C851880XNf.LIZ(new C0XNU() { // from class: X.0XNX
                            @Override // X.C0XNU
                            public final String LJFF() {
                                return "UserFeedbackJarvis";
                            }

                            @Override // X.C0XNU
                            public final List<CustomLogDetailInfo> LJI() {
                                return null;
                            }

                            @Override // X.C0XNU
                            public final boolean LJII() {
                                return false;
                            }

                            @Override // X.C0XNU
                            public final List<CustomStateDetailInfo> LJIIIIZZ() {
                                return null;
                            }

                            @Override // X.C0XNU
                            public final void LJ(C0XNY param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                C1259270ilW.LIZ(param);
                            }

                            @Override // X.C0XNU
                            public final void LJIIIZ(C0XNY param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                C1259270ilW.LIZ(param);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ja.set1.jar3", "lamset1cha16", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                KevaSpAopHook.getSharedPreferences(applicationContext, "jarvis.settings.cprf", 0).edit().clear().apply();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), "douyin.jarvis.rhea.sync"));
            }
            if (Jarvis.LIZIZ() && jarvisConfig == null) {
                Jarvis.LJFF(null);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ja.set1.jar3", "lamset1cha16", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$73(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        PerfDataRequest.Builder builder = new PerfDataRequest.Builder();
        builder.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        Iterator<Triple<Long, PerfInfoType, Message<?, ?>>> it = ProbePerfDataConsumer.LIZLLL.iterator();
        while (it.hasNext()) {
            Triple<Long, PerfInfoType, Message<?, ?>> next = it.next();
            List<PerfData> list = builder.datas;
            PerfData.Builder builder2 = new PerfData.Builder();
            builder2.timestamp = next.getFirst();
            builder2.data_type = Integer.valueOf(next.getSecond().getValue());
            ByteString.Companion companion = ByteString.Companion;
            byte[] bArrEncode = next.getThird().encode();
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "_buffer.third.encode()");
            builder2.data = ByteString.Companion.of$default(companion, bArrEncode, 0, 0, 3, null);
            list.add(builder2.build());
        }
        PerfDataRequest perfDataRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequestBuild, "Builder().also { _requestBuilder ->\n                    _requestBuilder.build_time = SAppContext.apkBuildTime()\n                    dataBuffer.forEach { _buffer ->\n                        _requestBuilder.datas.add(\n                            PerfData.Builder().also { _perfBuilder ->\n                                _perfBuilder.timestamp = _buffer.first\n                                _perfBuilder.data_type = _buffer.second.value\n                                _perfBuilder.data = _buffer.third.encode().toByteString()\n\n                            }.build()\n                        )\n                    }\n                }.build()");
        C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequestBuild, null);
        ProbePerfDataConsumer.LIZLLL.clear();
        IPerfDataReportApi.LIZ.getClass();
        IPerfDataReportApi.Companion.LIZ(c1274920jAl);
    }

    public static final void run$76(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        long j;
        if (C1273060j7l.LIZ != null) {
            File file = new File(C1273060j7l.LIZ);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                int i = 0;
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        try {
                            j = Long.parseLong(file2.getName().split("_")[1]);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lib.rec.loc4", "trclefi", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                C1273060j7l.LIZ(file2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.lib.rec.loc4", "trclefi", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            j = 0;
                        }
                        if (jCurrentTimeMillis - j >= C1273060j7l.LIZIZ) {
                            C1273060j7l.LIZ(file2);
                        } else {
                            ArrayList<String> arrayList = C1273060j7l.LIZJ;
                            if (arrayList != null && !arrayList.contains(file2.getPath())) {
                                C1273060j7l.LIZJ.add(file2.getPath());
                            }
                        }
                    }
                }
                try {
                    String[] strArr = new String[10];
                    Object[] array = C1273060j7l.LIZJ.toArray();
                    for (int i2 = 0; i2 < array.length; i2++) {
                        strArr[i2] = (String) array[i2];
                    }
                    Arrays.sort(strArr, C1273060j7l.LIZLLL);
                    C1273060j7l.LIZJ.clear();
                    do {
                        C1273060j7l.LIZJ.add(i, strArr[i]);
                        i++;
                    } while (i < 10);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lib.rec.loc4", "sorpatli", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static final void run$81(ARunnableS155S0000000_27 aRunnableS155S0000000_27) {
        PerfDataRequest.Builder builder = new PerfDataRequest.Builder();
        builder.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
        Iterator it = ((CopyOnWriteArrayList) BackgroundTaskMonitorV2.LJ.getValue()).iterator();
        while (it.hasNext()) {
            RunnableInfo runnableInfo = (RunnableInfo) it.next();
            List<PerfData> list = builder.datas;
            PerfData.Builder builder2 = new PerfData.Builder();
            builder2.timestamp = runnableInfo.timeStampRange.startTimestamp;
            builder2.data_type = Integer.valueOf(PerfInfoType.TypeRunnable.getValue());
            ByteString.Companion companion = ByteString.Companion;
            byte[] bArrEncode = runnableInfo.encode();
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "_runnableInfo.encode()");
            builder2.data = ByteString.Companion.of$default(companion, bArrEncode, 0, 0, 3, null);
            list.add(builder2.build());
        }
        PerfDataRequest perfDataRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequestBuild, "Builder().apply {\n                    build_time = SAppContext.apkBuildTime()\n                    runnableCache.forEach { _runnableInfo ->\n                        this.datas.add(\n                            PerfData.Builder().apply {\n                                timestamp = _runnableInfo.timeStampRange.startTimestamp\n                                data_type = PerfInfoType.TypeRunnable.value\n                                data = _runnableInfo.encode().toByteString()\n                            }.build()\n                        )\n                    }\n                }.build()");
        C1274920jAl c1274920jAl = new C1274920jAl(perfDataRequestBuild, null);
        ((CopyOnWriteArrayList) BackgroundTaskMonitorV2.LJ.getValue()).clear();
        BackgroundTaskMonitorV2.LIZJ = false;
        C1273100j7p.LIZ("report runnable info list", "RunnableMonitor");
        IPerfDataReportApi.LIZ.getClass();
        IPerfDataReportApi.Companion.LIZ(c1274920jAl);
    }

    public ARunnableS155S0000000_27(Aweme aweme, int i) {
        this.$t = i;
    }

    public ARunnableS155S0000000_27(Context context, int i) {
        this.$t = i;
    }
}
