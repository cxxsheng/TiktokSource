package Y;

import X.AnonymousClass0000;
import X.C01U8;
import X.C0RJ1;
import X.C1231970i3U;
import X.C1238790iEU;
import X.C1238980iEn;
import X.C1240950iHy;
import X.C1241500iIr;
import X.C1241680iJ9;
import X.C1241690iJA;
import X.C1241700iJB;
import X.C1241740iJF;
import X.C1256520ih5;
import X.C1259400ilj;
import X.C1259950imc;
import X.C1262370iqW;
import X.C1267350iyY;
import X.C1269180j1V;
import X.C1269390j1q;
import X.C1269590j2A;
import X.C1277140jEL;
import X.C1277380jEj;
import X.C1279080jHT;
import X.C1279090jHU;
import X.C1285280jRT;
import X.C1285320jRX;
import X.C1289670jYY;
import X.C1291240jb5;
import X.C1294050jfc;
import X.C1294070jfe;
import X.C1294300jg1;
import X.C1294310jg2;
import X.C1294360jg7;
import X.C1294520jgN;
import X.C1294590jgU;
import X.C1295080jhH;
import X.C1295100jhJ;
import X.C1295660jiD;
import X.C1295790jiQ;
import X.C1295840jiV;
import X.C13U1;
import X.C13ZK;
import X.C1500905nQ;
import X.C1510505oy;
import X.C1671410tUG;
import X.C20048813Pv;
import X.C20055213Sh;
import X.C2376591Htu;
import X.C786380UmH;
import X.C938320aPr;
import X.C997103oM;
import X.InterfaceC1269410j1s;
import X.RunnableC1232030i3a;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.aweme.smart_client_api.SmartClientLiteModeConfig;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.liko.leakdetector.LeakDetectorInstaller;
import com.bytedance.liko.memoryexplorer.AnalyzerEngine;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.jakewharton.disklrucache.DiskLruCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheReviseNotUseCacheExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.FeedApiService;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.IFeedApi;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.experiment.FeedDataReturnOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity.MABaseOptimizeComponent;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment;
import com.ss.android.ugc.aweme.legoImp.task.BPEATask;
import com.ss.android.ugc.aweme.legoImp.task.InitServiceSettingTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.TTWebViewLegoTask;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientLiteInitTask;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPreInitTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SettingMainServiceImpl;
import com.ss.android.ugc.aweme.setting.ShareSettingSp;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.aweme.store.TaskRecord;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.experiment.ForwardAwemeSupportPreload;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ClientCacheStrategy;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes21.dex */
public class ACallableS414S0100000_27 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$17(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return ((Function0) aCallableS414S0100000_27.l0).invoke();
    }

    public static final /* synthetic */ Object call$21(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return ((Function0) aCallableS414S0100000_27.l0).invoke();
    }

    public static final /* synthetic */ Object call$24(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return ((Function0) aCallableS414S0100000_27.l0).invoke();
    }

    public static final Object call$6(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return ((DeepLinkImpl) aCallableS414S0100000_27.l0).lambda$initMiniAppInDeeplink$10();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return call$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return call$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return call$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return call$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$41(Y.ACallableS414S0100000_27 r26) {
        /*
            Method dump skipped, instructions count: 2129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS414S0100000_27.call$41(Y.ACallableS414S0100000_27):java.lang.Object");
    }

    public static final Object call$5(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return (StoryFeedRepository) aCallableS414S0100000_27.l0;
    }

    public static final Object call$16(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        C1256520ih5.LIZLLL(((MABaseOptimizeComponent) aCallableS414S0100000_27.l0).LLI());
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        TTWebViewLegoTask.LIZJ((Context) aCallableS414S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        return Boolean.valueOf(((C1262370iqW) aCallableS414S0100000_27.l0).LIZ(true));
    }

    public static final Object call$31(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        C1277140jEL.LIZ((Activity) aCallableS414S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        Runnable runnable = (Runnable) aCallableS414S0100000_27.l0;
        runnable.run();
        if (C1259400ilj.LJ && !C1259400ilj.LJFF) {
            C1259400ilj.LJFF = true;
            runnable.run();
            return null;
        }
        return null;
    }

    public static final Object call$14(final ACallableS414S0100000_27 aCallableS414S0100000_27) {
        final FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.LIZ(((C1231970i3U) aCallableS414S0100000_27.l0).param.getEventType());
        VerticalViewPager verticalViewPager = ((C1231970i3U) aCallableS414S0100000_27.l0).mViewPager;
        if (verticalViewPager != null) {
            TimonTransmit.android_view_View_post(verticalViewPager, new Runnable() { // from class: X.0i4N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FpsMonitor monitorListener = fpsMonitorLIZ.setMonitorListener(((C1231970i3U) this.b.l0).f3104Y);
                    C1231970i3U c1231970i3U = (C1231970i3U) this.b.l0;
                    monitorListener.LJIIIZ(new InterfaceC1288740jX3(c1231970i3U.mViewPager, c1231970i3U.mAdapter) { // from class: X.07qI
                        public final WeakReference<VerticalViewPager> LIZ;
                        public final WeakReference<AbstractFeedAdapter> LIZIZ;

                        @Override // X.InterfaceC1288740jX3
                        public final boolean LIZ(int i) {
                            Aweme item;
                            AbstractFeedAdapter abstractFeedAdapter = this.LIZIZ.get();
                            VerticalViewPager verticalViewPager2 = this.LIZ.get();
                            if (abstractFeedAdapter == null || verticalViewPager2 == null || (item = abstractFeedAdapter.getItem(verticalViewPager2.getCurrentItem() + i)) == null || !item.isLive()) {
                                return false;
                            }
                            return true;
                        }

                        {
                            this.LIZ = new WeakReference<>(verticalViewPager);
                            this.LIZIZ = new WeakReference<>(abstractFeedAdapter);
                        }
                    }).LIZIZ(((C1231970i3U) this.b.l0).mViewPager);
                }
            });
            return null;
        }
        return null;
    }

    public static final Object call$15(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        Aweme aweme = (Aweme) aCallableS414S0100000_27.l0;
        int iIntValue = aweme.getAnchorInfo().getType().intValue();
        if (iIntValue == 1003 || iIntValue == 15) {
            C1289670jYY.LIZIZ = C1671410tUG.LIZJ(aweme);
            return null;
        }
        return null;
    }

    public static final Object call$19(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((View) ((ImAvatarPreviewFragment) aCallableS414S0100000_27.l0).p.getValue()).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((BPEATask) aCallableS414S0100000_27.l0).LJ();
        ((BPEATask) aCallableS414S0100000_27.l0).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        SettingMainServiceImpl.createSettingMainServicebyMonsterPlugin(false).tryUpdateAppSetting((JSONObject) aCallableS414S0100000_27.l0);
        new InitServiceSettingTask().LIZ((JSONObject) aCallableS414S0100000_27.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$29(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((C1295790jiQ) ((VEMediaParserFrameProviderImpl) aCallableS414S0100000_27.l0).f.getValue()).LIZ();
        ((VEMediaParserFrameProviderImpl) aCallableS414S0100000_27.l0).LJJIFFI();
        return Unit.INSTANCE;
    }

    public static final Object call$44(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((AppStateReporter) aCallableS414S0100000_27.l0).LIZJ(CommerceService.createICommerceServicebyMonsterPlugin(false).getAppLifecycleObserver());
        return null;
    }

    public static final Object call$9(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        String strLIZ;
        C1291240jb5 c1291240jb5 = (C1291240jb5) aCallableS414S0100000_27.l0;
        if (c1291240jb5 != null && (strLIZ = c1291240jb5.LIZ()) != null) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), strLIZ).show();
            return strLIZ;
        }
        return null;
    }

    public static final Object call$0(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        try {
            C2376591Htu c2376591Htu = C2376591Htu.a;
            Npth.registerCrashCallback(c2376591Htu, CrashType.JAVA);
            Npth.registerCrashCallback(c2376591Htu, CrashType.LAUNCH);
            Npth.registerCrashCallback(c2376591Htu, CrashType.NATIVE);
            Npth.registerCrashCallback(c2376591Htu, CrashType.ANR);
            Context applicationContext = ((Context) aCallableS414S0100000_27.l0).getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C2376591Htu.LIZ(applicationContext);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cr.CrashInfoReporter$checkAndReportLastCrash$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (aCallableS414S0100000_27) {
            C1277380jEj c1277380jEj = (C1277380jEj) aCallableS414S0100000_27.l0;
            if (c1277380jEj.h != null) {
                c1277380jEj.LJIILJJIL();
                if (((C1277380jEj) aCallableS414S0100000_27.l0).LIZJ()) {
                    ((C1277380jEj) aCallableS414S0100000_27.l0).LJIIL();
                    ((C1277380jEj) aCallableS414S0100000_27.l0).j = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$12(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        try {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJIIIIZZ((Aweme) aCallableS414S0100000_27.l0, "downloaded_pb_cache", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$removeDownloadedAweme$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeAweme: error, ");
            sb.append(e.getMessage());
            c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((View) ((ImAvatarPreviewFragment) aCallableS414S0100000_27.l0).p.getValue()).setVisibility(0);
        ((DmtStatusView) ((ImAvatarPreviewFragment) aCallableS414S0100000_27.l0).p.getValue()).showLoading();
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        SmartClientLog.INSTANCE.i(((SmartClientLiteInitTask) aCallableS414S0100000_27.l0).a, "delay run : isOpenSmartClient = true");
        return Boolean.valueOf(SmartClientPluginInitHelper.INSTANCE.loadPlugin(new SmartClientLiteModeConfig(C1294070jfe.LIZ().LJFF(), C1294070jfe.LIZ().LIZLLL()), false, new SmartClientPluginInitListener() { // from class: X.0jfZ
            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onFailed() {
            }

            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onSuccess() {
            }
        }));
    }

    public static final Object call$26(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        SmartClientLog.INSTANCE.i(((SmartClientPreInitTask) aCallableS414S0100000_27.l0).a, "delay run : isOpenSmartClient = true");
        return Boolean.valueOf(SmartClientPluginInitHelper.INSTANCE.loadPlugin(new SmartClientLiteModeConfig(C1294050jfc.LIZ().LJII(), C1294050jfc.LIZ().LJ()), false, new SmartClientPluginInitListener() { // from class: X.0jfa
            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onFailed() {
            }

            @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
            public final void onSuccess() {
            }
        }));
    }

    public static final Object call$30(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        ((C1295840jiV) aCallableS414S0100000_27.l0).LIZ();
        ((C1295790jiQ) ((C1295840jiV) aCallableS414S0100000_27.l0).g.getValue()).LIZ();
        ((C1295840jiV) aCallableS414S0100000_27.l0).LIZLLL();
        C0RJ1.LIZIZ(((C1295840jiV) aCallableS414S0100000_27.l0).f);
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((C1294300jg1) aCallableS414S0100000_27.l0)) {
            C1294300jg1 c1294300jg1 = (C1294300jg1) aCallableS414S0100000_27.l0;
            if (c1294300jg1.h != null) {
                c1294300jg1.LJIJJ();
                if (((C1294300jg1) aCallableS414S0100000_27.l0).LJIIJ()) {
                    ((C1294300jg1) aCallableS414S0100000_27.l0).LJIJ();
                    ((C1294300jg1) aCallableS414S0100000_27.l0).j = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$33(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        VideoBitRateABManager videoBitRateABManager = (VideoBitRateABManager) aCallableS414S0100000_27.l0;
        videoBitRateABManager.getClass();
        try {
            if (videoBitRateABManager.b == null) {
                videoBitRateABManager.LIZJ();
            }
            videoBitRateABManager.LJFF(videoBitRateABManager.b);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.vid36", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th, (String) null);
            return null;
        }
    }

    public static final Object call$35(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((C1294590jgU) aCallableS414S0100000_27.l0)) {
            C1294590jgU c1294590jgU = (C1294590jgU) aCallableS414S0100000_27.l0;
            if (c1294590jgU.h != null) {
                c1294590jgU.LJIJ();
                if (((C1294590jgU) aCallableS414S0100000_27.l0).LJI()) {
                    ((C1294590jgU) aCallableS414S0100000_27.l0).LJIILL();
                    ((C1294590jgU) aCallableS414S0100000_27.l0).j = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$36(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((C1294310jg2) aCallableS414S0100000_27.l0)) {
            C1294310jg2 c1294310jg2 = (C1294310jg2) aCallableS414S0100000_27.l0;
            if (c1294310jg2.i != null) {
                c1294310jg2.LJIILLIIL();
                if (((C1294310jg2) aCallableS414S0100000_27.l0).LJ()) {
                    ((C1294310jg2) aCallableS414S0100000_27.l0).LJIILIIL();
                    ((C1294310jg2) aCallableS414S0100000_27.l0).k = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$37(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        C1295660jiD c1295660jiD = (C1295660jiD) aCallableS414S0100000_27.l0;
        c1285320jRXLIZ.LIZ = c1295660jiD.LIZ;
        c1285320jRXLIZ.LIZJ = c1295660jiD.LIZJ.build();
        c1285320jRXLIZ.LIZIZ = ((C1295660jiD) aCallableS414S0100000_27.l0).LIZIZ;
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        TaskRecord taskRecord = ((RunnableC1232030i3a) aCallableS414S0100000_27.l0).a;
        taskRecord.getClass();
        try {
            taskRecord.LIZ(1);
            taskRecord.LIZLLL.LIZ.preload(taskRecord.LIZIZ, taskRecord.LIZJ);
            taskRecord.LIZ(4);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto.TaskRecord", "pre", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            taskRecord.LIZ(3);
            return null;
        }
    }

    public static final Object call$4(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((DiskLruCache) aCallableS414S0100000_27.l0)) {
            DiskLruCache diskLruCache = (DiskLruCache) aCallableS414S0100000_27.l0;
            if (diskLruCache.i != null) {
                diskLruCache.LJIIL();
                if (((DiskLruCache) aCallableS414S0100000_27.l0).LIZJ()) {
                    ((DiskLruCache) aCallableS414S0100000_27.l0).LJI();
                    ((DiskLruCache) aCallableS414S0100000_27.l0).k = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$40(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((C1294360jg7) aCallableS414S0100000_27.l0)) {
            C1294360jg7 c1294360jg7 = (C1294360jg7) aCallableS414S0100000_27.l0;
            if (c1294360jg7.h != null) {
                c1294360jg7.LJIJJ();
                if (((C1294360jg7) aCallableS414S0100000_27.l0).LJIIJ()) {
                    ((C1294360jg7) aCallableS414S0100000_27.l0).LJIJ();
                    ((C1294360jg7) aCallableS414S0100000_27.l0).j = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$42(ACallableS414S0100000_27 aCallableS414S0100000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schema", ((C1238980iEn) aCallableS414S0100000_27.l0).LIZ);
        jSONObject.put("from_push", ((C1238980iEn) aCallableS414S0100000_27.l0).LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("unsafe_schema_with_roma", jSONObject, "com.bytedance.ies.security.deeplink.impl.report.RomaCheckerReport", "com.bytedance.ies.security.deeplink.impl.report.RomaCheckerReport$reportUnSafeSchemaLog$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$45(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        synchronized (((C1294520jgN) aCallableS414S0100000_27.l0)) {
            C1294520jgN c1294520jgN = (C1294520jgN) aCallableS414S0100000_27.l0;
            if (c1294520jgN.i != null) {
                c1294520jgN.LJIILLIIL();
                if (((C1294520jgN) aCallableS414S0100000_27.l0).LJ()) {
                    ((C1294520jgN) aCallableS414S0100000_27.l0).LJIILIIL();
                    ((C1294520jgN) aCallableS414S0100000_27.l0).k = 0;
                }
                return null;
            }
            return null;
        }
    }

    public static final Object call$11(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        try {
            for (Aweme aweme : (List) aCallableS414S0100000_27.l0) {
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                Intrinsics.checkNotNull(aweme);
                OfflineActiveDownloadManager.LJIIIIZZ(aweme, "downloaded_pb_cache", false);
                EventBusWrapper.post(new C1510505oy(aweme, 0));
            }
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            EventBusWrapper.post(new C1500905nQ(OfflineActiveDownloadManager.LIZLLL.size() + OfflineActiveDownloadManager.LIZJ.size() + OfflineActiveDownloadManager.LJ.size(), 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$removeDownloadedAweme$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeAweme: error, ");
            sb.append(e.getMessage());
            c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(final ACallableS414S0100000_27 aCallableS414S0100000_27) throws JSONException {
        JSONObject jSONObject = C1269590j2A.LIZ;
        JSONObject jSONObject2 = C1269590j2A.LIZ;
        final int iOptInt = jSONObject2.optInt("strategy", 0);
        if (iOptInt > 0) {
            jSONObject2.put("url", "https://i.snssdk.com/");
            MemoryConfig.initJsonConfig(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            LeakDetectorInstaller leakDetectorInstaller = LeakDetectorInstaller.INSTANCE;
            Handler handler = leakDetectorInstaller.getHandler();
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0j29
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LeakDetectorInstaller.INSTANCE.install((Context) this.a.l0, iOptInt);
                    }
                });
            }
            leakDetectorInstaller.setTrySumTime(0L);
            return Unit.INSTANCE;
        }
        if (iOptInt == 0) {
            LeakDetectorInstaller leakDetectorInstaller2 = LeakDetectorInstaller.INSTANCE;
            leakDetectorInstaller2.setTrySumTime(leakDetectorInstaller2.getTrySumTime() + ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            Handler handler2 = leakDetectorInstaller2.getHandler();
            if (handler2 != null) {
                return Boolean.valueOf(handler2.sendEmptyMessageDelayed(0, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
            }
            return null;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        String string = ShareSettingSp.getString();
        try {
            if (TextUtils.isEmpty(string)) {
                C1295080jhH c1295080jhH = (C1295080jhH) aCallableS414S0100000_27.l0;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                c1295080jhH.getClass();
                string = C1295080jhH.LIZ(applicationContext);
            }
            ShareSettings shareSettings = (ShareSettings) new Gson().fromJson(string, ShareSettings.class);
            C1295100jhJ c1295100jhJLJIIL = ShareProxyService.extService().LJIIL();
            c1295100jhJLJIIL.dealSharePlatformList(shareSettings.LJJLIIJ());
            c1295100jhJLJIIL.dealShareOrderBeanList(shareSettings.LJJLIIIJLLLLLLLZ());
            ((C1295080jhH) aCallableS414S0100000_27.l0).c = shareSettings;
            return Boolean.TRUE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ShareSettingManager$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return Boolean.FALSE;
        }
    }

    public static final Object call$38(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
        if (interfaceC1269410j1s != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start Analysis:hprof path:");
            sb.append(((File) aCallableS414S0100000_27.l0).getAbsolutePath());
            interfaceC1269410j1s.d(StringBuilderCache.release(sb));
        }
        try {
            C1269390j1q.LIZ = true;
            new AnalyzerEngine().runAnalysis((File) aCallableS414S0100000_27.l0, MemoryConfig.getMemoryConfig());
        } catch (Throwable th) {
            InterfaceC1269410j1s interfaceC1269410j1s2 = C1269180j1V.LIZ;
            if (interfaceC1269410j1s2 != null) {
                interfaceC1269410j1s2.LIZ("runAnalysis fail! delete heapDumpFile", th);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) aCallableS414S0100000_27.l0);
        }
        InterfaceC1269410j1s interfaceC1269410j1s3 = C1269180j1V.LIZ;
        if (interfaceC1269410j1s3 != null) {
            interfaceC1269410j1s3.d("end Analysis");
        }
        C1269390j1q.LIZ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS414S0100000_27 r6) {
        /*
            X.0i6R r0 = com.bytedance.squirtle.security.sfw.SFWManager.LIZ
            r5 = 0
            X.0i8V r0 = com.bytedance.squirtle.security.sfw.SFWManager.LIZLLL()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L55
            java.lang.Object r1 = r6.l0     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.SFWModuleName r1 = (com.bytedance.squirtle.security.sfw.SFWModuleName) r1     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.scene.SceneIdentifyHelper r0 = r0.LJFF     // Catch: java.lang.Throwable -> L82
            java.util.List r3 = r0.LIZIZ(r1)     // Catch: java.lang.Throwable -> L82
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "identifyForAll result: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L82
            r1.append(r3)     // Catch: java.lang.Throwable -> L82
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L82
            if (r3 == 0) goto L55
            boolean r0 = r3 instanceof java.util.Collection     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L32
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L82
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L32
            goto L51
        L32:
            java.util.Iterator r4 = r3.iterator()     // Catch: java.lang.Throwable -> L82
        L36:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L51
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L82
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.SFWModuleName r1 = com.bytedance.squirtle.security.sfw.SFWModuleName.MONITOR     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.SFWManager$scheduleAllScene$1$1$1$1$1 r0 = new com.bytedance.squirtle.security.sfw.SFWManager$scheduleAllScene$1$1$1$1$1     // Catch: java.lang.Throwable -> L82
            r0.<init>()     // Catch: java.lang.Throwable -> L82
            boolean r0 = com.bytedance.squirtle.security.sfw.SFWManager.LJI(r1, r0)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L36
            r0 = 1
            goto L52
        L51:
            r0 = 0
        L52:
            if (r0 == 0) goto L7e
            goto L57
        L55:
            r3 = r5
            goto L7e
        L57:
            X.0i8w r0 = com.bytedance.squirtle.security.sfw.log.SFWLogTrace.LIZ     // Catch: java.lang.Throwable -> L82
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L82
            r1.<init>()     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.SFWModuleName r0 = com.bytedance.squirtle.security.sfw.SFWModuleName.MONITOR     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Throwable -> L82
            r1.append(r0)     // Catch: java.lang.Throwable -> L82
            r0 = 124(0x7c, float:1.74E-43)
            r1.append(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r6.l0     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.SFWModuleName r0 = (com.bytedance.squirtle.security.sfw.SFWModuleName) r0     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Throwable -> L82
            r1.append(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L82
            com.bytedance.squirtle.security.sfw.log.SFWLogTrace.LIZLLL(r0)     // Catch: java.lang.Throwable -> L82
        L7e:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L82
            goto L95
        L82:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.squirtle.sec.sf.SFWManager$scheduleAllScene$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L95:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto L9c
            r5 = r3
        L9c:
            if (r5 != 0) goto La2
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        La2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS414S0100000_27.call$3(Y.ACallableS414S0100000_27):java.lang.Object");
    }

    public static final Object call$34(ACallableS414S0100000_27 aCallableS414S0100000_27) throws JSONException, IOException {
        ((C1279080jHT) aCallableS414S0100000_27.l0).getClass();
        Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : ((HashMap) mapLJIL).entrySet()) {
            JSONObject jSONObject = new JSONObject();
            Object valueByKey = ConfigCenter.getInstance().getValueByKey((String) entry.getKey());
            ConfigItem configItem = (ConfigItem) entry.getValue();
            if (configItem != null) {
                jSONObject.put("abKey", entry.getKey());
                jSONObject.put("filedTypedName", configItem.type.toString());
                if (valueByKey != null && !valueByKey.equals("null")) {
                    jSONObject.put("value", valueByKey.toString());
                } else {
                    jSONObject.put("value", "null");
                }
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        try {
            BdFile bdFile = new BdFile("y+6T0b/qfIqkZDbYHfFiN/8XI5fyqrwX5d2WZ2NN3w==");
            if (!bdFile.exists()) {
                bdFile.mkdir();
            }
            C1267350iyY c1267350iyY = new C1267350iyY("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(c1267350iyY));
            bufferedWriter.write(string);
            bufferedWriter.close();
            c1267350iyY.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fee53", "makmocconfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Task<String> taskCreateFeedbackUploadALogTask = IExternalService.Companion.getOrDefault().feedbackService().createFeedbackUploadALogTask("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
        if (taskCreateFeedbackUploadALogTask == null) {
            return null;
        }
        taskCreateFeedbackUploadALogTask.waitForCompletion(10L, TimeUnit.SECONDS);
        return taskCreateFeedbackUploadALogTask.getResult();
    }

    public static final Object call$7(ACallableS414S0100000_27 aCallableS414S0100000_27) throws JSONException, IOException {
        ((C1279090jHU) aCallableS414S0100000_27.l0).getClass();
        Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNull(mapLJIL);
        for (Map.Entry entry : ((HashMap) mapLJIL).entrySet()) {
            ConfigItem configItem = (ConfigItem) entry.getValue();
            if (configItem != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("abKey", entry.getKey());
                jSONObject.put("filedTypedName", configItem.type.toString());
                Object valueByKey = ConfigCenter.getInstance().getValueByKey((String) entry.getKey());
                if (valueByKey == null || jSONObject.put("value", valueByKey.toString()) == null) {
                    jSONObject.put("value", "null");
                }
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            BdFile bdFile = new BdFile("y+6T0b/qfIqkZDbYHfFiN/8XI5fyqrwX5d2WZ2NN3w==");
            if (!bdFile.exists()) {
                bdFile.mkdir();
            }
            C1267350iyY c1267350iyY = new C1267350iyY("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(c1267350iyY));
            bufferedWriter.write(string);
            bufferedWriter.close();
            c1267350iyY.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.upl10", "makmocconfi", "java/io/IOException", ProfileManager.VERSION);
        }
        Task<String> taskCreateFeedbackUploadALogTask = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).feedbackService().createFeedbackUploadALogTask("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
        if (taskCreateFeedbackUploadALogTask == null) {
            return null;
        }
        taskCreateFeedbackUploadALogTask.waitForCompletion(10L, TimeUnit.SECONDS);
        return taskCreateFeedbackUploadALogTask.getResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$8(Y.ACallableS414S0100000_27 r21) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS414S0100000_27.call$8(Y.ACallableS414S0100000_27):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Throwable] */
    public static final Object call$10(ACallableS414S0100000_27 aCallableS414S0100000_27) throws JSONException {
        Map<String, ConfigItem> mapLJIL = AnonymousClass0000.LJIL();
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNull(mapLJIL);
        for (Map.Entry entry : ((HashMap) mapLJIL).entrySet()) {
            ConfigItem configItem = (ConfigItem) entry.getValue();
            if (configItem != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("abKey", entry.getKey());
                jSONObject.put("filedTypedName", configItem.type.toString());
                Object valueByKey = ConfigCenter.getInstance().getValueByKey((String) entry.getKey());
                if (valueByKey == null || jSONObject.put("value", valueByKey.toString()) == null) {
                    jSONObject.put("value", "null");
                }
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String result = null;
        try {
            BdFile bdFile = new BdFile("y+6T0b/qfIqkZDbYHfFiN/8XI5fyqrwX5d2WZ2NN3w==");
            if (!bdFile.exists()) {
                bdFile.mkdir();
            }
            C1267350iyY c1267350iyY = new C1267350iyY("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(c1267350iyY));
                try {
                    bufferedWriter.write(string);
                    CloseableKt.closeFinally(bufferedWriter, null);
                    CloseableKt.closeFinally(c1267350iyY, null);
                } finally {
                    th = th;
                }
            } finally {
                th = th;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee24.fee26", "makmocconfi", "java/io/IOException", ProfileManager.VERSION);
        }
        Task<String> taskCreateFeedbackUploadALogTask = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).feedbackService().createFeedbackUploadALogTask("y++T0b/oeIukZDbZHPFmNf8XI5fyqrwX5d2WZ2NN32Fsy5H77EPLLv3Kd2s=");
        if (taskCreateFeedbackUploadALogTask != null) {
            taskCreateFeedbackUploadALogTask.waitForCompletion(10L, TimeUnit.SECONDS);
            result = taskCreateFeedbackUploadALogTask.getResult();
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_from_h5", "true");
            List<String> listLIZIZ = FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZIZ();
            if (true ^ listLIZIZ.isEmpty()) {
                jSONObject2.put("disable_upload_region", GsonUtil.toJson(listLIZIZ));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee24.fee26", "pusomspek", "java/lang/Exception", ProfileManager.VERSION);
        }
        FeedbackServiceProxy feedbackServiceProxy = FeedbackServiceProxy.INSTANCE;
        if (feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZIZ()) {
            for (Map.Entry<String, String> entry2 : feedbackServiceProxy.getFeedbackRuntimeBehaviorService().LIZ().entrySet()) {
                try {
                    jSONObject2.put(entry2.getKey(), entry2.getValue());
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fee24.fee26", "purunbehd", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        if (!TextUtils.isEmpty(result) && !Intrinsics.areEqual("null", result)) {
            try {
                jSONObject2.put("abnor_abclone", result);
            } catch (JSONException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fee24.fee26", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String strLIZ = C01U8.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            try {
                jSONObject2.put("logout_info", strLIZ);
            } catch (JSONException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fee24.fee26", "gesub5i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        ((Function1) aCallableS414S0100000_27.l0).invoke(jSONObject2);
        return Unit.INSTANCE;
    }

    public static final Object call$43(ACallableS414S0100000_27 aCallableS414S0100000_27) {
        int i;
        boolean z;
        final Aweme aweme;
        int size;
        boolean z2;
        boolean z3;
        int preloadBitmapCntForNet;
        Video videoLIZ;
        int cold_boot_video_specific_preload_size;
        C1241700iJB c1241700iJB = (C1241700iJB) aCallableS414S0100000_27.l0;
        c1241700iJB.getClass();
        if (C1238790iEU.LIZ() && C1238790iEU.LIZ) {
            Object obj = C1238790iEU.LIZIZ;
            synchronized (obj) {
                if (C1238790iEU.LIZ) {
                    obj.wait(ColdCacheLaunchOptAB.LIZJ().LIZJ());
                }
            }
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            if (c1241700iJB.LIZLLL) {
                c1241700iJB.LIZLLL = false;
            } else {
                if (NewUserNoDidFeedServerLaunchOpt.LIZ() > 3) {
                    i = 3;
                } else {
                    i = 6;
                }
                IFeedApi iFeedApiCreateIFeedApibyMonsterPlugin = FeedApiService.createIFeedApibyMonsterPlugin(false);
                int iLIZJ = C1241700iJB.LIZJ();
                C1241690iJA c1241690iJA = new C1241690iJA();
                if (!C1241680iJ9.LIZ && C1241680iJ9.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                int iLIZ = FeedParamsDelayComposeHelper.LIZ();
                Bundle bundle = new Bundle();
                bundle.putBoolean("use_ok_http", z);
                bundle.putInt("delay_compose_mode", iLIZ);
                final FeedItemList feedItemListFetchFeedList = iFeedApiCreateIFeedApibyMonsterPlugin.fetchFeedList(0, 0L, 0L, i, null, null, iLIZJ, 0, "", null, null, 0L, c1241690iJA, bundle, 0, null);
                AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(22));
                C938320aPr.LIZIZ.LIZIZ(feedItemListFetchFeedList, 10);
                if (feedItemListFetchFeedList != null && feedItemListFetchFeedList.getItems() != null && feedItemListFetchFeedList.getItems().size() != 0) {
                    aweme = feedItemListFetchFeedList.getItems().get(0);
                } else {
                    aweme = null;
                }
                if (ABManager.getInstance().getBooleanValue(true, "enable_preload_feed_request_cover", 31744, false)) {
                    ThreadPoolHelper.getIOExecutor().execute(new ARunnableS363S0100000_27(aweme, 96));
                }
                if (aweme != null) {
                    FeedCacheLoader.LIZ.getClass();
                    if (TextUtils.isEmpty(FeedCacheLoader.LJFF())) {
                        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
                        if (playerSettingCenter.getCOLD_BOOT_VIDEO_URL_SELECT_ENABLE() && !C1256520ih5.LJ && (videoLIZ = ForwardAwemeSupportPreload.LIZ(aweme)) != null && !aweme.isLive() && !aweme.isMultiImage() && C13U1.LIZ() != null) {
                            C1241740iJF.LIZ.getClass();
                            if (C20048813Pv.LIZ() != null && !C1256520ih5.LJ && (cold_boot_video_specific_preload_size = playerSettingCenter.getCOLD_BOOT_VIDEO_SPECIFIC_PRELOAD_SIZE()) > 0) {
                                SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(videoLIZ);
                                if (simVideoLJIIIZ != null) {
                                    simVideoLJIIIZ.setColdBoot(true);
                                }
                                C13U1.LIZ().LJJJLL(C13ZK.LJIIIZ(simVideoLJIIIZ), cold_boot_video_specific_preload_size);
                            }
                        }
                        if (playerSettingCenter.getCOLD_BOOT_MDL_RUNNABLE_DEGRADE_PRECISELY()) {
                            C13U1.LIZ().LJJIL();
                            z2 = true;
                            Cbof.LJ = true;
                        } else {
                            z2 = true;
                        }
                        int intValue = ABManager.getInstance().getIntValue(z2, "cold_boot_video_prerender_experiment", 31744, 0);
                        if (intValue != z2 && intValue != 3 && intValue != 4) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3 && C1256520ih5.LIZ) {
                            C1256520ih5.LIZJ(aweme);
                        }
                        if (aweme.isMultiImage() && (preloadBitmapCntForNet = PhotoColdLaunchAB.LIZ().getPreloadBitmapCntForNet()) > 0) {
                            PhotosService.LIZIZ.LJJLIIJ(0, preloadBitmapCntForNet, aweme, appContextManager.getApplicationContext());
                        }
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02Zp
                            @Override // java.lang.Runnable
                            public final void run() {
                                FeedItemList feedItemList = feedItemListFetchFeedList;
                                Aweme aweme2 = aweme;
                                if (ABManager.getInstance().getIntValue(true, "cold_boot_video_preload_enable", 31744, 1) > 0 && !C1256520ih5.LJ) {
                                    int intValue2 = ABManager.getInstance().getIntValue(true, "cold_boot_video_preload_enable", 31744, 1);
                                    for (int i2 = 0; i2 < intValue2; i2++) {
                                        if (feedItemList != null && feedItemList.getItems() != null && feedItemList.getItems().size() > i2) {
                                            C13S7.LJIIJ(819200L, feedItemList.getItems().get(i2));
                                        }
                                    }
                                    if (aweme2 != null) {
                                        aweme2.getAid();
                                    }
                                }
                            }
                        });
                    }
                }
                if (feedItemListFetchFeedList != null) {
                    if (FeedDataReturnOptAB.LIZIZ.compareAndSet(true, false) && ((Boolean) FeedDataReturnOptAB.LIZ.getValue()).booleanValue()) {
                        ThreadPoolHelper.getIOExecutor().execute(new ARunnableS355S0100000_19(feedItemListFetchFeedList, 30));
                    } else {
                        ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZJ(feedItemListFetchFeedList.getItems());
                    }
                    ClientCacheStrategy clientCacheStrategy = feedItemListFetchFeedList.clientCacheStrategy;
                    if (clientCacheStrategy != null && clientCacheStrategy.type > 0 && ((Boolean) FeedCacheReviseNotUseCacheExp.LIZ.getValue()).booleanValue()) {
                        FeedCacheLoader.LIZ.getClass();
                        FeedCacheLoader.LJIIIIZZ = false;
                    }
                }
                c1241700iJB.LIZ = feedItemListFetchFeedList;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed count: ");
                FeedItemList feedItemList = c1241700iJB.LIZ;
                if (feedItemList != null && feedItemList.getItems() != null) {
                    size = c1241700iJB.LIZ.getItems().size();
                } else {
                    size = 0;
                }
                sb.append(size);
                StringBuilderCache.release(sb);
                C1241500iIr.LJ("feed_api_to_feed_request_end");
                C1241500iIr.LJ("feed_request_total");
                C1259950imc c1259950imc = C997103oM.LIZ;
                if (!c1259950imc.LJ) {
                    return feedItemListFetchFeedList;
                }
                c1259950imc.LJI("feed_api_to_feed_request_end", false);
                c1259950imc.LJI("feed_request_total", false);
                return feedItemListFetchFeedList;
            }
        }
        return null;
    }

    public ACallableS414S0100000_27(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS414S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS414S0100000_27(Aweme aweme, int i) {
        this.$t = i;
        if (12 - i != 0) {
            this.l0 = aweme;
        } else {
            this.l0 = aweme;
        }
    }
}
