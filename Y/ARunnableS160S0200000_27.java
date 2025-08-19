package Y;

import X.AbstractC1247490iSW;
import X.AbstractC1267890izQ;
import X.C1231970i3U;
import X.C1234630i7m;
import X.C1235000i8N;
import X.C1238790iEU;
import X.C1247660iSn;
import X.C1247780iSz;
import X.C1248000iTL;
import X.C1248410iU0;
import X.C1259060ilB;
import X.C1260320inD;
import X.C1260510inW;
import X.C1260700inp;
import X.C1260710inq;
import X.C1261210ioe;
import X.C1261430ip0;
import X.C1261440ip1;
import X.C1261580ipF;
import X.C1261640ipL;
import X.C1261650ipM;
import X.C1261760ipX;
import X.C1262850irI;
import X.C1262920irP;
import X.C1263970it6;
import X.C1267870izO;
import X.C1267880izP;
import X.C1267930izU;
import X.C1267940izV;
import X.C1268530j0S;
import X.C1268540j0T;
import X.C1268550j0U;
import X.C1273480j8R;
import X.C1273520j8V;
import X.C1275210jBE;
import X.C1275240jBH;
import X.C1275250jBI;
import X.C1278570jGe;
import X.C1280030jJ0;
import X.C1280040jJ1;
import X.C1673830tYA;
import X.C20234613zh;
import X.C20786416Fn;
import X.C2330341G3p;
import X.C2380631I1a;
import X.C436260Gwv;
import X.C444910HPy;
import X.C522201tx;
import X.C713302jg;
import X.HandlerThreadC1247410iSO;
import X.InterfaceC1247890iTA;
import X.InterfaceC1248070iTS;
import X.InterfaceC1260670inm;
import X.InterfaceC1260840io3;
import X.InterfaceC1261260ioj;
import X.InterfaceC1268560j0V;
import X.InterfaceC1275290jBM;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.jarvis.trace.binder.BinderMonitor;
import com.bytedance.jarvis.trace.fps.JankFrameCollector;
import com.bytedance.jarvis.trace.lock.LockMonitor;
import com.bytedance.jarvis.trace.message.MessageMonitor;
import com.bytedance.jarvis.trace.metrics.MetricsMonitorConfig;
import com.bytedance.jarvis.trace.metrics.gc.GCMonitor;
import com.bytedance.jarvis.trace.metrics.gc.GCRecords;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.qss.common.deviceinfos.DeviceInfoUtils;
import com.bytedance.scalpel.probe.ScalpelProbeDoctor;
import com.bytedance.sweep.tools.DumpThreadsUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.legoimpl.PreloadFeedParamsTask;
import com.ss.android.legoimpl.PreloadFeedRequestTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.application.AwemeApplicationImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AotInAppBackgroundAB;
import com.ss.android.ugc.aweme.experiment.Dex2oatExecAfterPushLaunchAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxColdBootOptAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.service.AOTOptimizeService;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask.FeedRecommendFragmentPreload;
import com.ss.android.ugc.aweme.legoImp.task.SharePreferencePreloadTask;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import com.ss.android.ugc.legou.shopping.api.ILegouMallServiceBinder;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ARunnableS160S0200000_27 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$19(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        ((BootFlowMonitorLifecycle) aRunnableS160S0200000_27.l0).lambda$addListenerAndReport$1((Activity) aRunnableS160S0200000_27.l1);
    }

    public static final void run$24(ARunnableS160S0200000_27 aRunnableS160S0200000_27) throws JSONException {
        JankFrameCollector.lambda$onFrameEnd$0((InterfaceC1260840io3) aRunnableS160S0200000_27.l0, (C1260710inq) aRunnableS160S0200000_27.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        HeliosEnvImpl heliosEnvImpl = (HeliosEnvImpl) aRunnableS160S0200000_27.l0;
        ((LinkedList) heliosEnvImpl.LJIILIIL).add((HeliosEnvImpl.CheckPoint) aRunnableS160S0200000_27.l1);
    }

    public static final void run$18(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        ((PreloadInstanceTask.FeedFamiliarFragmentPreload) aRunnableS160S0200000_27.l0).run((Context) aRunnableS160S0200000_27.l1);
    }

    public static final void run$26(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C2380631I1a c2380631I1a = (C2380631I1a) aRunnableS160S0200000_27.l0;
        ((HashSet) c2380631I1a.LJII).add((InterfaceC1268560j0V) aRunnableS160S0200000_27.l1);
    }

    public static final void run$34(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        DeviceInfoUtils deviceInfoUtils = (DeviceInfoUtils) aRunnableS160S0200000_27.l0;
        DeviceInfoUtils.Moment moment = (DeviceInfoUtils.Moment) aRunnableS160S0200000_27.l1;
        deviceInfoUtils.getClass();
        DeviceInfoUtils.LIZ(moment);
    }

    public static final void run$35(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        ((C1673830tYA) aRunnableS160S0200000_27.l0).setValue(aRunnableS160S0200000_27.l1);
    }

    public static final void run$10(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        ((Handler) aRunnableS160S0200000_27.l0).post(new ARunnableS363S0100000_27((AbstractFeedAdapter) aRunnableS160S0200000_27.l1, 44));
    }

    public static final void run$12(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C20234613zh c20234613zh = (C20234613zh) aRunnableS160S0200000_27.l0;
        AbstractFeedAdapter abstractFeedAdapter = (AbstractFeedAdapter) aRunnableS160S0200000_27.l1;
        if (!c20234613zh.b1) {
            abstractFeedAdapter.LJJLIIIJLJLI(0);
        }
    }

    public static final void run$14(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        AOTOptimizeService aOTOptimizeService = (AOTOptimizeService) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        aOTOptimizeService.getClass();
        if (!AotInAppBackgroundAB.LIZIZ()) {
            AotInAppBackgroundAB.LIZ(new ARunnableS160S0200000_27(aOTOptimizeService, context, 15));
        } else {
            AOTOptimizeService.LIZ(context);
        }
    }

    public static final void run$21(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1273480j8R this$0 = (C1273480j8R) aRunnableS160S0200000_27.l0;
        C1273520j8V cutter = (C1273520j8V) aRunnableS160S0200000_27.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(cutter, "$cutter");
        this$0.LIZIZ.add(cutter);
    }

    public static final void run$25(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1260510inW c1260510inW = (C1260510inW) aRunnableS160S0200000_27.l0;
        MetricsMonitorConfig metricsMonitorConfig = (MetricsMonitorConfig) aRunnableS160S0200000_27.l1;
        c1260510inW.getClass();
        if (metricsMonitorConfig.isGcEnabled()) {
            GCMonitor.init(GCRecords.class, metricsMonitorConfig.getGcWaitThresholdMs());
        } else {
            GCMonitor.terminate();
        }
    }

    public static final void run$4(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        PreloadFeedParamsTask preloadFeedParamsTask = (PreloadFeedParamsTask) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        preloadFeedParamsTask.getClass();
        C1238790iEU.LIZLLL();
        preloadFeedParamsTask.LIZ(context);
    }

    public static final void run$5(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        PreloadFeedRequestTask preloadFeedRequestTask = (PreloadFeedRequestTask) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        preloadFeedRequestTask.getClass();
        C1238790iEU.LIZLLL();
        preloadFeedRequestTask.LIZ(context);
    }

    public static final void run$1(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        HeliosEnvImpl heliosEnvImpl = (HeliosEnvImpl) aRunnableS160S0200000_27.l0;
        AbstractC1247490iSW abstractC1247490iSW = (AbstractC1247490iSW) aRunnableS160S0200000_27.l1;
        String[] strArr = HeliosEnvImpl.LJJIIJZLJL;
        heliosEnvImpl.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            heliosEnvImpl.LJIIJJI = abstractC1247490iSW;
            C1248410iU0 c1248410iU0LIZ = abstractC1247490iSW.LIZ();
            heliosEnvImpl.LJIIL = c1248410iU0LIZ;
            heliosEnvImpl.LJII = true;
            heliosEnvImpl.onNewSettings(c1248410iU0LIZ);
            heliosEnvImpl.LJIILL();
        } finally {
            C1247660iSn.LIZ(jCurrentTimeMillis, "HeliosEnvImpl.initSettingsAsync", true);
        }
    }

    public static final void run$11(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS160S0200000_27.l0;
        List<Aweme> list = (List) aRunnableS160S0200000_27.l1;
        c1231970i3U.getClass();
        boolean zLIZIZ = SplashAdServices.LIZJ().LIZIZ(c1231970i3U.mAdapter.getItem(0), list);
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否有重复元素被删除 ");
        sb.append(zLIZIZ);
        splashAdLogger.i("FullFeedFragmentPanel", StringBuilderCache.release(sb));
    }

    public static final void run$17(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        PreloadInstanceTask preloadInstanceTask = (PreloadInstanceTask) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        preloadInstanceTask.getClass();
        PreloadInstanceTask.FeedRecommendFragmentPreload feedRecommendFragmentPreload = preloadInstanceTask.new FeedRecommendFragmentPreload();
        if (feedRecommendFragmentPreload.getScheduleType() == ScheduleType.IMMEDIATELY) {
            feedRecommendFragmentPreload.run(context);
        } else {
            Lego.INSTANCE.commit(feedRecommendFragmentPreload);
        }
    }

    public static final void run$20(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1261210ioe c1261210ioe = (C1261210ioe) aRunnableS160S0200000_27.l0;
        C1261580ipF c1261580ipF = (C1261580ipF) aRunnableS160S0200000_27.l1;
        Iterator it = ((CopyOnWriteArrayList) c1261210ioe.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1261260ioj interfaceC1261260ioj = (InterfaceC1261260ioj) it.next();
            if (interfaceC1261260ioj != null) {
                interfaceC1261260ioj.LIZ(c1261580ipF);
            }
        }
    }

    public static final void run$23(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        SSCookieHandler sSCookieHandler = (SSCookieHandler) aRunnableS160S0200000_27.l0;
        Map map = (Map) aRunnableS160S0200000_27.l1;
        sSCookieHandler.getClass();
        for (Map.Entry entry : map.entrySet()) {
            try {
                sSCookieHandler.LIZIZ.LIZ((URI) entry.getKey(), (List) entry.getValue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.ssc", "lam118v2$1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static final void run$27(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C2380631I1a c2380631I1a = (C2380631I1a) aRunnableS160S0200000_27.l0;
        C1263970it6 c1263970it6 = (C1263970it6) aRunnableS160S0200000_27.l1;
        if (!((HashSet) c2380631I1a.LJII).isEmpty()) {
            Iterator it = ((HashSet) c2380631I1a.LJII).iterator();
            while (it.hasNext()) {
                ((InterfaceC1268560j0V) it.next()).LJJIL(c1263970it6);
            }
        }
    }

    public static final void run$33(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        final AObjectS318S0100000_27 aObjectS318S0100000_27 = (AObjectS318S0100000_27) aRunnableS160S0200000_27.l0;
        Boolean bool = (Boolean) aRunnableS160S0200000_27.l1;
        Activity activity = ((C1235000i8N) aObjectS318S0100000_27.l0).LIZ;
        if (activity != null && !activity.isFinishing() && ((C1235000i8N) aObjectS318S0100000_27.l0).LIZIZ != null && bool.booleanValue()) {
            C1235000i8N c1235000i8N = (C1235000i8N) aObjectS318S0100000_27.l0;
            if (c1235000i8N.LIZJ != 1) {
                ToastOpt.LIZJ(R.string.__res_0x7f11134a, new Function2() { // from class: X.0i8O
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        DmtToast.makeNegativeToast(((C1235000i8N) aObjectS318S0100000_27.l0).LIZ, R.string.__res_0x7f11134a).show();
                        return null;
                    }
                }, c1235000i8N.LIZ);
            }
        }
    }

    public static final void run$38(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1275240jBH event = (C1275240jBH) aRunnableS160S0200000_27.l0;
        C1275210jBE probeConfig = (C1275210jBE) aRunnableS160S0200000_27.l1;
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(probeConfig, "$probeConfig");
        ((InterfaceC1275290jBM) ScalpelProbeDoctor.LIZ.getValue()).LIZIZ(event, probeConfig, true);
        C1275250jBI.LIZ(event);
    }

    public static final void run$39(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1275240jBH event = (C1275240jBH) aRunnableS160S0200000_27.l0;
        C1275210jBE probeConfig = (C1275210jBE) aRunnableS160S0200000_27.l1;
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(probeConfig, "$probeConfig");
        ((InterfaceC1275290jBM) ScalpelProbeDoctor.LIZ.getValue()).LIZIZ(event, probeConfig, true);
        C1275250jBI.LIZ(event);
    }

    public static final void run$6(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        AwemeApplicationImpl awemeApplicationImpl = (AwemeApplicationImpl) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        awemeApplicationImpl.getClass();
        ((ILegouMallServiceBinder) ServiceManager.get().getService(ILegouMallServiceBinder.class)).bindLegouDynamicService();
        LegouExperimentServiceDefault.LJIJJ().LJIIIIZZ(context, awemeApplicationImpl.LIZ);
    }

    public static final void run$8(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        JSONObject jSONObject = (JSONObject) aRunnableS160S0200000_27.l0;
        C1278570jGe c1278570jGe = (C1278570jGe) aRunnableS160S0200000_27.l1;
        try {
            ALog.i("broadcast_method_json_object", "async call notifyRnAndH5");
            C20786416Fn.LJIIIIZZ(jSONObject, c1278570jGe);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.BroadcastMethod", "lambda$notifyRnAndH5$0", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("broadcast_method_json_object", "async call notifyRnAndH5 fail");
        }
    }

    public static final void run$13(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS160S0200000_27.l0;
        List<Aweme> list = (List) aRunnableS160S0200000_27.l1;
        if (c1231970i3U.isRecommendFeed() && list != null && list.size() > 0) {
            for (Aweme aweme : list) {
                if (aweme.getLiteInfo() != null && aweme.getLiteInfo().musicCoverButton != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("progress", "request_data");
                    eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("music_cover_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "com.ss.android.ugc.aweme.feed.panel.FullFeedFragmentPanel", "lambda$reportMusicCoverEvent$27", "(Ljava/util/List;)V", "0");
                }
            }
        }
    }

    public static final void run$15(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        AOTOptimizeService aOTOptimizeService = (AOTOptimizeService) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        aOTOptimizeService.getClass();
        long jLaunchTime = PerfServiceImpl.LIZ().getPushProcessLaunch().launchTime();
        if (jLaunchTime == -1) {
            jLaunchTime = SystemClock.uptimeMillis();
        }
        ThreadPoolHelper.getScheduledExecutor().schedule(new ARunnableS363S0100000_27(context, 50), Math.max(((Number) Dex2oatExecAfterPushLaunchAB.LIZ.getValue()).longValue() - (SystemClock.uptimeMillis() - jLaunchTime), 0L), TimeUnit.MILLISECONDS);
    }

    public static final void run$16(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        SharePreferencePreloadTask sharePreferencePreloadTask = (SharePreferencePreloadTask) aRunnableS160S0200000_27.l0;
        Context context = (Context) aRunnableS160S0200000_27.l1;
        sharePreferencePreloadTask.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("im_ka_manager_repo", 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("scalpel_repo", 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("file_account_common_data", 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("nearby_collection", 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("privacy_monitor", 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(context, "sp_ad_open_appback", 0);
        if (((Boolean) JxColdBootOptAB.LIZ.getValue()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("mine_tab_login_guide", 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("desktop_float_icon_repo", 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("double_column_repo", 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ML_CHANNEL_BANNER_REPO", 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("auto_play_repo", 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("c2_pinch_entrance", 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("cold_cache_launch_opt_repo", 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("home_tab_preload_strategy", 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ad_sdk_settings_cache_bytedance_ad_sdk", 0);
        }
    }

    public static final void run$22(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1280030jJ0 c1280030jJ0 = (C1280030jJ0) aRunnableS160S0200000_27.l0;
        Reference reference = (Reference) aRunnableS160S0200000_27.l1;
        c1280030jJ0.getClass();
        if (reference instanceof WeakReference) {
            Object obj = ((ConcurrentHashMap) c1280030jJ0.LIZIZ).get(reference);
            ((ConcurrentHashMap) c1280030jJ0.LIZIZ).remove(reference);
            if (obj != null) {
                ((ArrayList) c1280030jJ0.LIZLLL).add(obj);
            }
            if (((ArrayList) c1280030jJ0.LIZLLL).size() >= C1280040jJ1.LIZ.LIZJ) {
                List<C436260Gwv> list = c1280030jJ0.LIZLLL;
                System.currentTimeMillis();
                HashMap map = new HashMap();
                map.put("tasco_type", "clear_legacy");
                map.put("tasco_time_delta", Long.valueOf(System.currentTimeMillis() - C1280040jJ1.LIZIZ));
                map.put("tasco_pool_info", C522201tx.LIZ(list));
                C1280040jJ1.LIZ.LIZLLL.LIZ(6, map);
                System.currentTimeMillis();
                ((ArrayList) c1280030jJ0.LIZLLL).clear();
            }
        }
    }

    public static final void run$29(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C2330341G3p c2330341G3p = (C2330341G3p) aRunnableS160S0200000_27.l0;
        C1263970it6 c1263970it6 = (C1263970it6) aRunnableS160S0200000_27.l1;
        c2330341G3p.getClass();
        Map<String, String> mapLIZ = C1259060ilB.LIZ("block");
        mapLIZ.put("block_check_type", String.valueOf(c1263970it6.LIZ));
        mapLIZ.put("block_time_stamp", String.valueOf(c1263970it6.LIZJ));
        mapLIZ.put("block_ratio", String.valueOf(c1263970it6.LJI));
        mapLIZ.put("block_heap_usage", String.valueOf(c1263970it6.LJII));
        C1259060ilB.LIZIZ(ApplicationHolder.getApplication(), 4, false, mapLIZ);
    }

    public static final void run$3(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        Context context = (Context) aRunnableS160S0200000_27.l0;
        Map map = (Map) aRunnableS160S0200000_27.l1;
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            File fileLIZIZ = C1262920irP.LIZIZ(context, "rig_pthread_dump");
            Unit unit = null;
            if (fileLIZIZ != null) {
                String infoJson = C1261760ipX.LIZ.toJson(C1262850irI.LIZ(context, map));
                String absolutePath = C1262920irP.LJ(fileLIZIZ).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "MemoryFileUtils.parseInfoFile(it).absolutePath");
                File fileLIZ = C444910HPy.LIZ(absolutePath, true);
                if (fileLIZ != null) {
                    Intrinsics.checkNotNullExpressionValue(infoJson, "infoJson");
                    FilesKt__FileReadWriteKt.writeText$default(fileLIZ, infoJson, null, 2, null);
                }
                DumpThreadsUtil.procDumpThreads(fileLIZIZ.getAbsolutePath());
                DumpThreadsUtil.pthreadDump(fileLIZIZ.getAbsolutePath(), Build.VERSION.SDK_INT);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.ThreadCollector", "dump$lambda-5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void run$31(ARunnableS160S0200000_27 aRunnableS160S0200000_27) throws JSONException {
        C1234630i7m c1234630i7m = (C1234630i7m) aRunnableS160S0200000_27.l0;
        HashMap map = (HashMap) aRunnableS160S0200000_27.l1;
        c1234630i7m.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String name = ((Class) entry.getKey()).getName();
            int i = ((int[]) entry.getValue())[0];
            int i2 = ((int[]) entry.getValue())[1];
            int i3 = ((int[]) entry.getValue())[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("listener_name", name);
                jSONObject.put("add_count", i);
                jSONObject.put("remove_count", i - i2);
                jSONObject.put("listener_type", i3);
                RigServiceImpl.LIZLLL().reportEvent("prf_viewtree_obs_leak_report", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.ob.ObserverReporter", "reportObsLeakEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void run$36(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1261440ip1 c1261440ip1 = (C1261440ip1) aRunnableS160S0200000_27.l0;
        WeakReference weakReference = (WeakReference) aRunnableS160S0200000_27.l1;
        c1261440ip1.getClass();
        final Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            final String strValueOf = String.valueOf(System.identityHashCode(activity));
            final String strLIZ = C1267930izU.LIZ(activity);
            final String strLIZIZ = C1267930izU.LIZIZ(activity);
            final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            renamedArrayMap.put("hash", String.valueOf(System.identityHashCode(activity)));
            AbstractC1267890izQ<Activity> abstractC1267890izQ = new AbstractC1267890izQ<Activity>(activity, strValueOf, strLIZ, strLIZIZ, renamedArrayMap) { // from class: X.0izM
                public final String LJFF;

                @Override // X.AbstractC1267890izQ
                public final boolean LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.AbstractC1267890izQ
                public final void LIZJ(long j, boolean z, boolean z2) {
                    long j2;
                    this.LIZLLL = z;
                    C1261340ior c1261340ior = C1261340ior.LJIIJ;
                    if (z) {
                        j2 = C1282220jMX.LJIIL;
                    } else {
                        j2 = C1282220jMX.LJIILIIL;
                    }
                    AbstractC1267670iz4 abstractC1267670iz4 = new AbstractC1267670iz4() { // from class: X.0iz5
                        @Override // X.AbstractC1261590ipG
                        public final JSONObject LIZ() {
                            return null;
                        }
                    };
                    abstractC1267670iz4.LIZ = j;
                    abstractC1267670iz4.LIZIZ = this.LIZJ;
                    abstractC1267670iz4.LIZJ = this.LJFF;
                    C1261580ipF c1261580ipF = new C1261580ipF(j2, j, abstractC1267670iz4, LIZ(z2));
                    if (c1261340ior.LIZLLL()) {
                        C1261340ior.LJFF(c1261580ipF, false);
                    }
                }

                {
                    this.LJFF = strLIZIZ;
                }
            };
            C1267880izP c1267880izP = C1267940izV.LIZ;
            c1267880izP.getClass();
            if (C1267880izP.LIZJ(strValueOf)) {
                ((ConcurrentHashMap) c1267880izP.LIZ).put(strValueOf, new C1267870izO(abstractC1267890izQ));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$9(Y.ARunnableS160S0200000_27 r13) {
        /*
            java.lang.Object r6 = r13.l0
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
            java.lang.Object r5 = r13.l1
            X.0jeL r5 = (X.C1293260jeL) r5
            com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi r7 = com.ss.android.ugc.aweme.routemonitor.RouteMonitor.LJJJJLL()
            if (r7 == 0) goto L44
            r1 = 0
            if (r6 == 0) goto L36
            java.util.List r0 = r6.getItems()     // Catch: java.lang.Exception -> L2a
            boolean r0 = X.C1767106pG.LIZ(r0)     // Catch: java.lang.Exception -> L2a
            if (r0 != 0) goto L36
            java.util.List r0 = r6.getItems()     // Catch: java.lang.Exception -> L2a
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L2a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Exception -> L2a
            java.lang.String r13 = r0.getAid()     // Catch: java.lang.Exception -> L2a
            goto L37
        L2a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.api.FeedApi"
            java.lang.String r2 = "lambda$tryReportFdslhFeedRouteResult$1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L36:
            r13 = 0
        L37:
            r8 = 0
            java.lang.String r9 = com.ss.android.ugc.aweme.feed.api.FeedApi.LJIILIIL
            java.lang.String r10 = r5.LJIILJJIL
            if (r6 == 0) goto L45
            r11 = 1
        L3f:
            java.lang.String r12 = r5.LJII
            r7.LJIILJJIL(r8, r9, r10, r11, r12, r13)
        L44:
            return
        L45:
            r11 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS160S0200000_27.run$9(Y.ARunnableS160S0200000_27):void");
    }

    public static final void run$2(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        Context baseContext;
        InterfaceC1247890iTA interfaceC1247890iTA;
        HeliosEnvImpl heliosEnvImpl = (HeliosEnvImpl) aRunnableS160S0200000_27.l0;
        C1248410iU0 c1248410iU0 = (C1248410iU0) aRunnableS160S0200000_27.l1;
        String[] strArr = HeliosEnvImpl.LJJIIJZLJL;
        heliosEnvImpl.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1247780iSz c1247780iSz = C1247780iSz.LIZLLL;
        Application application = C1247780iSz.LIZJ;
        if (application != null && (baseContext = application.getBaseContext()) != null && C713302jg.LIZ(baseContext) && (interfaceC1247890iTA = C1248000iTL.LIZ) != null) {
            interfaceC1247890iTA.remove("sky_eye_rule_update");
        }
        c1247780iSz.onNewSettings(c1248410iU0);
        Iterator it = heliosEnvImpl.LJJII.iterator();
        while (it.hasNext()) {
            ((InterfaceC1248070iTS) it.next()).onNewSettings(c1248410iU0);
        }
        Iterator it2 = heliosEnvImpl.LJJIII.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1248070iTS) it2.next()).onNewSettings(c1248410iU0);
        }
        C1247660iSn.LIZ(jCurrentTimeMillis, "HeliosEnvImpl.onSettingsChanged", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("version:");
        sb.append(c1248410iU0.LJJIIJ());
        HandlerThreadC1247410iSO.LJ().post(new ARunnableS160S0200000_27(heliosEnvImpl, new HeliosEnvImpl.CheckPoint("settings change", StringBuilderCache.release(sb)), 0));
    }

    public static final void run$28(ARunnableS160S0200000_27 aRunnableS160S0200000_27) throws JSONException {
        C1268550j0U c1268550j0U = (C1268550j0U) aRunnableS160S0200000_27.l0;
        C1263970it6 c1263970it6 = (C1263970it6) aRunnableS160S0200000_27.l1;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("block_scene", c1268550j0U.LIZLLL);
            jSONObject.put("predictor_type", c1263970it6.LIZ);
            jSONObject.put("magic", c1263970it6.LIZIZ);
            jSONObject.put("block_index", c1263970it6.LIZLLL);
            jSONObject.put("block_interval", c1263970it6.LJ);
            jSONObject.put("strategy_type", c1263970it6.LJIIIIZZ);
            jSONObject.put("boot_Duration", c1268550j0U.LIZ);
            jSONObject.put("use_time", c1268550j0U.LIZIZ);
            jSONObject.put("predict_duration", c1263970it6.LJFF);
            jSONObject.put("block_ratio", c1263970it6.LJI);
            jSONObject.put("java_used_ratio", c1263970it6.LJII);
            jSONObject.put("to_fb", c1268550j0U.LIZJ);
            String str = c1268550j0U.LIZLLL;
            if (str != null) {
                jSONObject.put("to_act", str);
            }
            String str2 = c1268550j0U.LJ;
            if (str2 != null) {
                jSONObject.put("to_frag", str2);
            }
            String str3 = c1268550j0U.LJFF;
            if (str3 != null) {
                jSONObject.put("to_feed_type", str3);
                jSONObject.put("to_feed_anchor", c1268550j0U.LJI);
            }
            jSONObject.put("to_event_type", c1268550j0U.LJII);
            C1268540j0T c1268540j0TLIZ = C1268530j0S.LIZ();
            jSONObject.put("to_net_type", c1268540j0TLIZ.LIZJ);
            jSONObject.put("to_cpu_speed", c1268540j0TLIZ.LIZLLL);
            jSONObject.put("to_battery_temp", c1268540j0TLIZ.LJ);
            jSONObject.put("to_battery_level", c1268540j0TLIZ.LJFF);
            jSONObject.put("to_charging", c1268540j0TLIZ.LJI);
            jSONObject.put("to_block_gc_10", c1268540j0TLIZ.LJII);
            jSONObject.put("to_main_pri", c1268540j0TLIZ.LJIIIIZZ);
            jSONObject.put("java_max_memory", c1268540j0TLIZ.LIZ);
            jSONObject.put("native_memory", c1268540j0TLIZ.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("block_predict", jSONObject, "com.ss.android.ugc.aweme.block.check.BlockReporter", "com.ss.android.ugc.aweme.block.check.BlockReporter", "reportTea", "(Lcom/ss/android/ugc/aweme/block/check/BlockReporter$SceneData;Lcom/ss/android/ugc/aweme/block/service/BlockProfile;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.blo.che1.blo2", "rtea1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$32(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        InterfaceC1260670inm interfaceC1260670inm;
        InterfaceC1260670inm interfaceC1260670inm2;
        InterfaceC1260670inm interfaceC1260670inm3;
        SceneMonitor sceneMonitor = (SceneMonitor) aRunnableS160S0200000_27.l0;
        C1260700inp c1260700inp = (C1260700inp) aRunnableS160S0200000_27.l1;
        sceneMonitor.getClass();
        String strLIZIZ = C1260320inD.LIZIZ();
        for (String str : sceneMonitor.b) {
            if ("cprf_jarvis_binder".equals(str) && (interfaceC1260670inm3 = sceneMonitor.c.LIZ) != null) {
                BinderMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inm3, c1260700inp.LIZ);
            } else if ("cprf_jarvis_lock".equals(str) && (interfaceC1260670inm2 = sceneMonitor.c.LIZIZ) != null) {
                LockMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inm2, c1260700inp.LIZIZ);
            } else if ("cprf_jarvis_main_looper_message".equals(str) && (interfaceC1260670inm = sceneMonitor.c.LIZJ) != null) {
                MessageMonitor.INSTANCE.flushPart(strLIZIZ, (String) null, interfaceC1260670inm, c1260700inp.LIZJ);
            } else if ("cprf_jarvis_sampling".equals(str) && sceneMonitor.c.LIZLLL != null) {
                SamplingMonitor.INSTANCE.flushPart(strLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1260320inD.LIZ(sceneMonitor.LIZLLL(), sceneMonitor.f, sceneMonitor.LJII(str))), sceneMonitor.c.LIZLLL, c1260700inp.LIZLLL);
            }
        }
        C1260320inD.LIZLLL(sceneMonitor.LIZLLL(), sceneMonitor.f, strLIZIZ);
    }

    public static final void run$37(ARunnableS160S0200000_27 aRunnableS160S0200000_27) {
        C1267870izO c1267870izOLIZ;
        C1261640ipL c1261640ipL = (C1261640ipL) aRunnableS160S0200000_27.l0;
        WeakReference weakReference = (WeakReference) aRunnableS160S0200000_27.l1;
        c1261640ipL.getClass();
        final Fragment fragment = (Fragment) weakReference.get();
        if (fragment != null) {
            final String strValueOf = String.valueOf(System.identityHashCode(fragment));
            final String strLIZ = C1267930izU.LIZ(fragment);
            final String strLIZIZ = C1267930izU.LIZIZ(fragment);
            String strValueOf2 = String.valueOf(System.identityHashCode(fragment.getActivity()));
            String strValueOf3 = String.valueOf(System.identityHashCode(fragment.getParentFragment()));
            final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            renamedArrayMap.put("cHash", String.valueOf(System.identityHashCode(fragment)));
            renamedArrayMap.put("pHash", String.valueOf(System.identityHashCode(fragment.getParentFragment())));
            if (fragment.getId() != 0) {
                renamedArrayMap.put("id", String.valueOf(fragment.getId()));
            }
            if (fragment.getTag() != null) {
                renamedArrayMap.put("tag", fragment.getTag());
            }
            if (fragment.getActivity() != null) {
                renamedArrayMap.put("aHash", String.valueOf(System.identityHashCode(fragment.getActivity())));
            }
            AbstractC1267890izQ<Fragment> abstractC1267890izQ = new AbstractC1267890izQ<Fragment>(strValueOf, strLIZ, strLIZIZ, renamedArrayMap, fragment) { // from class: X.0izL
                public final String LJFF;

                @Override // X.AbstractC1267890izQ
                public final boolean LIZIZ() {
                    return this.LIZLLL;
                }

                @Override // X.AbstractC1267890izQ
                public final void LIZJ(long j, boolean z, boolean z2) {
                    long j2;
                    this.LIZLLL = z;
                    C1261340ior c1261340ior = C1261340ior.LJIIJ;
                    if (z) {
                        j2 = C1282220jMX.LJIILJJIL;
                    } else {
                        j2 = C1282220jMX.LJIILL;
                    }
                    AbstractC1267670iz4 abstractC1267670iz4 = new AbstractC1267670iz4() { // from class: X.0iz6
                        @Override // X.AbstractC1261590ipG
                        public final JSONObject LIZ() {
                            return null;
                        }
                    };
                    abstractC1267670iz4.LIZ = j;
                    abstractC1267670iz4.LIZIZ = this.LIZJ;
                    abstractC1267670iz4.LIZJ = this.LJFF;
                    C1261580ipF c1261580ipF = new C1261580ipF(j2, j, abstractC1267670iz4, LIZ(z2));
                    if (c1261340ior.LIZLLL()) {
                        C1261340ior.LJFF(c1261580ipF, false);
                    }
                }

                {
                    this.LJFF = strLIZIZ;
                }
            };
            C1267870izO c1267870izOLIZIZ = C1267940izV.LIZ.LIZIZ(strValueOf2);
            if (c1267870izOLIZIZ != null) {
                if (C1267880izP.LIZJ(strValueOf3) && (c1267870izOLIZ = C1267880izP.LIZ(c1267870izOLIZIZ, strValueOf3)) != null) {
                    c1267870izOLIZIZ = c1267870izOLIZ;
                }
                C1267870izO c1267870izO = new C1267870izO(abstractC1267890izQ);
                c1267870izO.LIZ = c1267870izOLIZIZ;
                ((CopyOnWriteArrayList) c1267870izOLIZIZ.LIZIZ).add(c1267870izO);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$7(Y.ARunnableS160S0200000_27 r6) throws org.json.JSONException {
        /*
            java.lang.Object r0 = r6.l0
            com.facebook.imagepipeline.request.ImageRequest r0 = (com.facebook.imagepipeline.request.ImageRequest) r0
            java.lang.Object r3 = r6.l1
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            android.net.Uri r0 = r0.getSourceUri()
            android.content.Context r6 = X.C840820Wrt.LIZJ()
            if (r0 == 0) goto L24
            java.lang.String r1 = r0.toString()
        L16:
            java.lang.String r5 = ""
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r6)
            if (r0 == 0) goto Lab
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            goto L26
        L24:
            r1 = 0
            goto L16
        L26:
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = "errorDesc"
            r2.put(r0, r3)     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = "url"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> L9c
            r4 = 0
            com.ss.android.ugc.aweme.base.ImageUserService r0 = com.ss.android.ugc.aweme.services.ImageUserServiceImpl.createImageUserServicebyMonsterPlugin(r4)     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = "userId"
            java.lang.String r0 = r0.getCurrentUserId()     // Catch: java.lang.Exception -> L9c
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L9c
            java.lang.Class<com.ss.android.ugc.aweme.ability.INetworkAbility> r0 = com.ss.android.ugc.aweme.ability.INetworkAbility.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r4)     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.ability.INetworkAbility r0 = (com.ss.android.ugc.aweme.ability.INetworkAbility) r0     // Catch: java.lang.Exception -> L9c
            goto L51
        L4d:
            com.ss.android.ugc.aweme.common.ability.NetworkAbility r0 = com.ss.android.ugc.aweme.common.ability.NetworkAbility.LIZJ()     // Catch: java.lang.Exception -> L9c
        L51:
            if (r0 == 0) goto L5c
            java.lang.String r1 = "networkType"
            java.lang.String r0 = r0.LIZ(r6)     // Catch: java.lang.Exception -> L9c
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L9c
        L5c:
            java.lang.String r0 = "url_convert"
            r2.put(r0, r4)     // Catch: java.lang.Exception -> L9c
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L6c
            java.lang.String r0 = "caller_id"
            r2.put(r0, r5)     // Catch: java.lang.Exception -> L9c
        L6c:
            java.lang.String r1 = "aweme_image_load_log"
            java.lang.String r0 = "image_error"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorCommonLog(r1, r0, r2)     // Catch: java.lang.Exception -> L9c
            java.lang.String r1 = "aweme_image_load_error_rate"
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L97
            java.lang.String r0 = "canceled"
            boolean r0 = r3.contains(r0)     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L95
            java.lang.String r0 = "Canceled"
            boolean r0 = r3.contains(r0)     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L95
            java.lang.String r0 = "network not available"
            boolean r0 = r3.contains(r0)     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto L97
            r0 = 3
            goto L98
        L95:
            r0 = 2
            goto L98
        L97:
            r0 = 1
        L98:
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r2)     // Catch: java.lang.Exception -> L9c
            return
        L9c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ba.ImageMonitorHelper"
            java.lang.String r2 = "monitorError"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS160S0200000_27.run$7(Y.ARunnableS160S0200000_27):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d A[PHI: r2
      0x008d: PHI (r2v2 boolean) = (r2v1 boolean), (r2v6 boolean), (r2v5 boolean) binds: [B:5:0x0027, B:54:0x0162, B:25:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$30(Y.ARunnableS160S0200000_27 r8) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS160S0200000_27.run$30(Y.ARunnableS160S0200000_27):void");
    }

    public ARunnableS160S0200000_27(WeakReference weakReference, int i) {
        this.$t = i;
        if (36 - i != 0) {
            this.l0 = C1261650ipM.LIZ;
            this.l1 = weakReference;
        } else {
            this.l0 = C1261430ip0.LIZ;
            this.l1 = weakReference;
        }
    }

    public ARunnableS160S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
