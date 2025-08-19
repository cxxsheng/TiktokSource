package Y;

import X.AbstractC1023460cdB;
import X.C0IQ1;
import X.C0ZR5;
import X.C1018000cUN;
import X.C1290030jZ8;
import X.C13LV;
import X.C13LX;
import X.C13Q1;
import X.C13QW;
import X.C13RD;
import X.C13RT;
import X.C13XX;
import X.C13ZI;
import X.C13ZJ;
import X.C1679660thZ;
import X.C20038213Lt;
import X.C20038513Lw;
import X.C20073213Zf;
import X.C20075413a1;
import X.C20080013al;
import X.C20081013av;
import X.C20091713ce;
import X.C20091913cg;
import X.C20092313ck;
import X.C20153113mY;
import X.C20165713oa;
import X.C20178313qc;
import X.C20222813xn;
import X.C20234413zf;
import X.C20234513zg;
import X.C2324708x0;
import X.C2333691GGm;
import X.InterfaceC20067813Xd;
import X.InterfaceC20154913mq;
import X.InterfaceC20165613oZ;
import X.InterfaceC20178913qi;
import X.InterfaceC791210Uu4;
import X.InterfaceC831630Wd4;
import X.SurfaceHolderCallbackC20177213qR;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Choreographer;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.Janna;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyAsyncPlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.power.sleep.SleepMode;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTSimPlayerServiceImpl;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.CacheDirConfig;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ARunnableS376S0100000_40 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$30(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        SimKitService.lambda$semisugar$checkInit$0((IVideoPreloadManager) aRunnableS376S0100000_40.l0);
    }

    public static final void run$4(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((BaseX2CParallelInflate) aRunnableS376S0100000_40.l0).lambda$inflate$0();
    }

    public static final void run$5(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((X2CBaseInflate) aRunnableS376S0100000_40.l0).lambda$recycleView$0();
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$17(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((PowerFeedManager) aRunnableS376S0100000_40.l0).LIZLLL();
    }

    public static final void run$18(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((PowerFeedManager) aRunnableS376S0100000_40.l0).LIZLLL();
    }

    public static final void run$32(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((C13Q1) aRunnableS376S0100000_40.l0).LJ();
    }

    public static final void run$33(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((InterfaceC20178913qi) aRunnableS376S0100000_40.l0).LIZ();
    }

    public static final void run$37(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((C20165713oa) aRunnableS376S0100000_40.l0).LLJJIJIIJIL();
    }

    public static final void run$6(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((LightenImageRequestBuilder) aRunnableS376S0100000_40.l0).loadBitmap();
    }

    public static final void run$9(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((SimplifyAsyncPlayer) aRunnableS376S0100000_40.l0).h = false;
    }

    public static final void run$12(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((C13ZJ) aRunnableS376S0100000_40.l0).c.stop();
    }

    public static final void run$14(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((SimplifyPlayerImpl) aRunnableS376S0100000_40.l0).LJJLIIIJLLLLLLLZ(true);
    }

    public static final void run$15(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20153113mY.LIZ().LIZIZ((Looper) aRunnableS376S0100000_40.l0);
    }

    public static final void run$2(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20234413zf c20234413zf = (C20234413zf) aRunnableS376S0100000_40.l0;
        if (c20234413zf.M) {
            c20234413zf.TV();
            c20234413zf.onLoadMore();
        }
    }

    public static final void run$23(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((SleepMode) aRunnableS376S0100000_40.l0).n.LIZ(1);
    }

    public static final void run$25(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        CountDownLatch countDownLatch = (CountDownLatch) aRunnableS376S0100000_40.l0;
        int i = EnginePreloader.LJJIIJZLJL;
        countDownLatch.countDown();
    }

    public static final void run$34(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((C0ZR5) ((SurfaceHolderCallbackC20177213qR) aRunnableS376S0100000_40.l0).a.a).LIZIZ();
    }

    public static final void run$36(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20038513Lw c20038513Lw = (C20038513Lw) aRunnableS376S0100000_40.l0;
        c20038513Lw.getClass();
        c20038513Lw.LIZLLL = Choreographer.getInstance();
    }

    public static final void run$7(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = ((C13ZI) aRunnableS376S0100000_40.l0).LIZ;
        simplifyPlayerImpl.C.onRenderFirstFrameFromResume(simplifyPlayerImpl.g);
    }

    public static final void run$8(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        ((C13ZJ) aRunnableS376S0100000_40.l0).c.release();
    }

    public static final void run$0(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20234413zf c20234413zf = (C20234413zf) aRunnableS376S0100000_40.l0;
        int i = C20234413zf.Z;
        C1018000cUN c1018000cUN = c20234413zf.s;
        if (c1018000cUN != null) {
            c1018000cUN.setRefreshing(false);
        }
        EventBusWrapper.post(new C20222813xn());
    }

    public static final void run$1(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20234513zg c20234513zg = (C20234513zg) aRunnableS376S0100000_40.l0;
        c20234513zg.getClass();
        EventBusWrapper.post(new C1679660thZ(1, c20234513zg.VV().getCurrentAweme(), c20234513zg.VV()));
    }

    public static final void run$10(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        try {
            ((InterfaceC20067813Xd) aRunnableS376S0100000_40.l0).LJIIJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng7", "lambesta42", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$11(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        try {
            ((InterfaceC20067813Xd) aRunnableS376S0100000_40.l0).LJIIJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng7", "lam10texrensesur7", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13mg] */
    public static final void run$20(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        final PowerFeedManager powerFeedManager = (PowerFeedManager) aRunnableS376S0100000_40.l0;
        if (powerFeedManager.a) {
            DebugLog.LIZLLL("POWER_FeedManager", "registerDanmuState");
            C2324708x0.LIZ(new InterfaceC20154913mq() { // from class: X.13mg
                @Override // X.InterfaceC20154913mq
                public final void LIZ(Boolean bool) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("------------>:onDanmuBlankState:");
                    sb.append(bool);
                    DebugLog.LIZLLL("POWER_FeedManager", StringBuilderCache.release(sb));
                    if (powerFeedManager.o != bool.booleanValue()) {
                        powerFeedManager.o = bool.booleanValue();
                        C20038213Lt.LIZ().LIZIZ(0L, powerFeedManager.u);
                    }
                }
            });
        }
        powerFeedManager.LIZLLL();
    }

    public static final void run$26(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        try {
            ((C13RT) aRunnableS376S0100000_40.l0).calculateSpeed();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.vid261", "lam22", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$27(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        Iterator it = ((CopyOnWriteArrayList) ((SimPlayer) aRunnableS376S0100000_40.l0).LJJIIJ).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public static final void run$28(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        TTSimPlayerServiceImpl tTSimPlayerServiceImpl = (TTSimPlayerServiceImpl) aRunnableS376S0100000_40.l0;
        tTSimPlayerServiceImpl.getClass();
        final ISimKitConfig iSimKitConfig = (ISimKitConfig) InjectedConfigManager.getConfig(ISimKitConfig.class);
        tTSimPlayerServiceImpl.setOutputLogListener(new ISimPlayerService.OutputLogListener() { // from class: X.13U0
            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService.OutputLogListener
            public final void onLog(String str) {
                try {
                    iSimKitConfig.getALog().d(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.tt.TTSimPlayerServiceImpl", "lam22", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        ExecutorService executorService = ((AVThreadPoolSupplier) InjectedConfigManager.getConfig(AVThreadPoolSupplier.class, AVThreadPoolSupplier.DEF)).get();
        if (executorService != null) {
            tTSimPlayerServiceImpl.setIOExecutor(executorService);
        }
    }

    public static final void run$29(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20073213Zf c20073213Zf = (C20073213Zf) aRunnableS376S0100000_40.l0;
        C20081013av.LJI(c20073213Zf.getVideoInfo(), C13RD.LIZ(c20073213Zf.LIZIZ.LJI), C20092313ck.LIZ(c20073213Zf.LIZIZ.LJIIIIZZ));
        PrepareData prepareData = c20073213Zf.LIZIZ.LJIIJJI;
        if (prepareData != null) {
            C20081013av.LJI(c20073213Zf.LJIIIIZZ(prepareData.LJI), C13RD.LIZ(c20073213Zf.LIZIZ.LJII), C20092313ck.LIZ(c20073213Zf.LIZIZ.LJIIIZ));
        }
    }

    public static final void run$3(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20234413zf c20234413zf = (C20234413zf) aRunnableS376S0100000_40.l0;
        int i = C20234413zf.Z;
        c20234413zf.TV();
        c20234413zf.WV(((AbstractC1023460cdB) c20234413zf.r.getModel()).getItems().size());
        c20234413zf.dW(true);
        c20234413zf.M = false;
    }

    public static final void run$31(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20080013al c20080013al = (C20080013al) aRunnableS376S0100000_40.l0;
        c20080013al.getClass();
        if (PlayerSettingCenter.INSTANCE.getMinReportPlaySession() > 0) {
            c20080013al.a.getClass();
            C20075413a1.LJII();
        } else {
            C20075413a1.LIZIZ().getClass();
            C20075413a1.LJIIIZ();
            C20075413a1.LIZIZ().getClass();
            C20075413a1.LJIIIIZZ();
        }
    }

    public static final void run$35(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C20178313qc c20178313qc = (C20178313qc) aRunnableS376S0100000_40.l0;
        c20178313qc.getClass();
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("progess change, translate back the selected surfaceview, surface = ");
            sb.append(C13XX.LJIIIIZZ(c20178313qc.a.getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        c20178313qc.a.LJJIIJ();
    }

    public static final void run$38(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C2333691GGm c2333691GGm = (C2333691GGm) aRunnableS376S0100000_40.l0;
        c2333691GGm.getClass();
        try {
            File fileLJ = c2333691GGm.LJ(AppContextManager.INSTANCE.getApplicationContext());
            if (fileLJ.exists()) {
                FileUtils.LJIIIZ(fileLJ.getAbsolutePath());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe7", "lam22", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$13(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS376S0100000_40.l0;
        SimplifyPlayerImpl simplifyPlayerImpl = c13zi.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("os_volume:");
        sb.append(c13zi.LIZ.getVolume());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("player_volume:");
        sb2.append(c13zi.LIZ.getPlayerVolume());
        SimRadar.keyScan(simplifyPlayerImpl, "keyConfig", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), c13zi.LIZ.g);
    }

    public static final void run$16(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        String str;
        C13LV c13lv = (C13LV) aRunnableS376S0100000_40.l0;
        c13lv.getClass();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (c13lv.g.intValue() != 0 && (c13lv.g.intValue() != 5 || PowerSavingMode.LIZ().LIZIZ != 0)) {
            if (c13lv.g.intValue() != 2 && c13lv.g.intValue() != 3 && c13lv.g.intValue() != 4) {
                str = "";
            } else {
                str = "手机过热，已为你关闭弹幕";
            }
        } else {
            str = "电量低，已为你关闭弹幕";
        }
        DuxToast.showText(applicationContext, str);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.13mc] */
    public static final void run$19(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        QLiveData<Boolean> qLiveDataLJII;
        boolean zT;
        final PowerFeedManager powerFeedManager = (PowerFeedManager) aRunnableS376S0100000_40.l0;
        if (powerFeedManager.a && powerFeedManager.k == null) {
            IDanmakuService.Companion companion = IDanmakuService.LIZ;
            InterfaceC831630Wd4 interfaceC831630Wd4B0 = companion.getInstance().b0(powerFeedManager.LIZIZ());
            if (interfaceC831630Wd4B0 != null && (qLiveDataLJII = interfaceC831630Wd4B0.LJII()) != null) {
                powerFeedManager.k = new Observer<Boolean>() { // from class: X.13mc
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Boolean bool = (Boolean) obj;
                        if (!powerFeedManager.f11775m.equals(bool)) {
                            PowerFeedManager powerFeedManager2 = powerFeedManager;
                            powerFeedManager2.f11775m = bool;
                            if (!powerFeedManager2.n) {
                                powerFeedManager2.n = true;
                            }
                            C20038213Lt.LIZ().LIZIZ(0L, powerFeedManager.s);
                            return;
                        }
                        PowerFeedManager powerFeedManager3 = powerFeedManager;
                        if (powerFeedManager3.n) {
                            return;
                        }
                        powerFeedManager3.n = true;
                        C20038213Lt.LIZ().LIZIZ(0L, powerFeedManager.s);
                    }
                };
                String strLIZIZ = powerFeedManager.LIZIZ();
                if (strLIZIZ != null) {
                    zT = companion.getInstance().T(strLIZIZ, null);
                } else {
                    zT = false;
                }
                powerFeedManager.f11775m = Boolean.valueOf(zT);
                qLiveDataLJII.observeForever(powerFeedManager.k);
            }
        }
    }

    public static final void run$21(ARunnableS376S0100000_40 aRunnableS376S0100000_40) {
        final C20038213Lt c20038213Lt = (C20038213Lt) aRunnableS376S0100000_40.l0;
        c20038213Lt.getClass();
        Janna janna = C1290030jZ8.LIZ;
        c20038213Lt.LIZLLL = janna;
        if (janna != null && !janna.LIZ) {
            janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (C13LX.LJIIL == -2) {
            C13LX.LJIIL = ABManager.getInstance().getIntValue(true, "player_scene_to_oem", 31744, 0);
        }
        if (C13LX.LJIIL == 1 && c20038213Lt.LIZLLL != null) {
            C20091713ce.LJIJI.LIZ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13MK
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    C20038213Lt c20038213Lt2 = c20038213Lt;
                    c20038213Lt2.getClass();
                    if (!((C20058513To) obj).LIZJ) {
                        c20038213Lt2.LIZLLL.LJFF("MTS:setScene:102/60/com.ss.android.ugc.aweme.splash.SplashActivity//computingPrefer/[ALL]");
                    }
                }
            });
            C20091913cg.LJIJI.LIZJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13ML
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    c20038213Lt.LIZLLL.LJFF("MTS:setScene:103/60/com.ss.android.ugc.aweme.splash.SplashActivity//computingPrefer/[ALL]");
                }
            });
        }
        janna.LIZLLL(new InterfaceC20165613oZ() { // from class: X.0jZ6
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0jZ5] */
            @Override // X.InterfaceC20165613oZ
            public void onEvent(C20037413Ll c20037413Ll) {
                if (c20037413Ll != null && c20037413Ll.LIZ == 0) {
                    ?? r5 = new InterfaceC1290020jZ7() { // from class: X.0jZ5
                    };
                    int intValue = ABManager.getInstance().getIntValue(true, "oppo_preload_process_enable", 31744, 0);
                    Keva repo = Keva.getRepo("oppo_preload_process_enable");
                    int i = repo.getInt("enable_preload", 0);
                    if (intValue != 0) {
                        if (intValue != i) {
                            Intrinsics.checkNotNull(repo);
                            C1289990jZ4.LIZ(r5, repo, intValue);
                            return;
                        }
                        return;
                    }
                    if (i != -1) {
                        return;
                    }
                    Intrinsics.checkNotNull(repo);
                    C1289990jZ4.LIZ(r5, repo, 1);
                }
            }
        }, new ArrayList<Integer>() { // from class: com.ss.android.ugc.aweme.power.PowerManager$1
            {
                add(0);
                add(12);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$22(Y.ARunnableS376S0100000_40 r4) {
        /*
            java.lang.Object r4 = r4.l0
            X.13nb r4 = (X.C20159613nb) r4
            boolean r0 = r4.LIZ
            if (r0 != 0) goto L5b
            boolean r0 = r4.LIZIZ
            r3 = 1
            if (r0 != 0) goto L1f
            r0 = 0
            X.1BN0 r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFTabChangeAbility(r0)
            if (r1 == 0) goto L60
            X.13mf r0 = new X.13mf
            r0.<init>()
            r1.kf1(r0)
            r0 = 1
        L1d:
            r4.LIZIZ = r0
        L1f:
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto L51
            X.13mU r0 = r4.LIZLLL
            android.app.Activity r2 = r0.LIZLLL()
            if (r2 == 0) goto L5e
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L5e
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility> r0 = com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility.class
            androidx.core.app.ComponentActivity r2 = (androidx.core.app.ComponentActivity) r2
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r2)
            com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility r0 = (com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility) r0
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.base.ui.ScrollableViewPager r1 = r0.getViewPager()
            if (r1 == 0) goto L5e
            X.13na r0 = new X.13na
            r0.<init>()
            r1.LIZJ(r0)
            r0 = 1
        L4f:
            r4.LIZJ = r0
        L51:
            boolean r0 = r4.LIZIZ
            if (r0 == 0) goto L5c
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto L5c
        L59:
            r4.LIZ = r3
        L5b:
            return
        L5c:
            r3 = 0
            goto L59
        L5e:
            r0 = 0
            goto L4f
        L60:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS376S0100000_40.run$22(Y.ARunnableS376S0100000_40):void");
    }

    public static final void run$24(ARunnableS376S0100000_40 aRunnableS376S0100000_40) throws JSONException {
        EnginePreloader enginePreloader = (EnginePreloader) aRunnableS376S0100000_40.l0;
        int i = EnginePreloader.LJJIIJZLJL;
        enginePreloader.getClass();
        try {
            Pair<String[], long[]> pairLJJZ = enginePreloader.LJJZ();
            if (pairLJJZ != null) {
                int i2 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJJI((String[]) pairLJJZ.first, (long[]) pairLJJZ.second);
                List<String> config = PlayerSettingCenter.INSTANCE.getCustomProtectCacheDirExp().getConfig();
                ArrayList arrayList = new ArrayList();
                List<CacheDirConfig> config2 = PlayerSettingCenter.getCacheDirConfig().getConfig();
                ArrayList arrayList2 = new ArrayList();
                for (String str : (String[]) pairLJJZ.first) {
                    if (!TextUtils.isEmpty(str)) {
                        if (!C13QW.LIZ(config)) {
                            for (int i3 = 0; i3 < config.size(); i3++) {
                                String str2 = config.get(i3);
                                if (!TextUtils.isEmpty(str2) && str.endsWith(str2)) {
                                    arrayList.add(str);
                                }
                            }
                        }
                        if (!C13QW.LIZ(config2)) {
                            for (CacheDirConfig cacheDirConfig : config2) {
                                if (cacheDirConfig != null && !TextUtils.isEmpty(cacheDirConfig.getPath()) && str.endsWith(cacheDirConfig.getPath())) {
                                    arrayList2.add(new CacheDirConfig(str, cacheDirConfig.getType()));
                                }
                            }
                        }
                    }
                }
                if (!C13QW.LIZ(arrayList)) {
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    for (int i4 = 0; i4 < strArr.length; i4++) {
                    }
                    C0IQ1.LIZ.LJJLIL(strArr);
                }
                if (!C13QW.LIZ(arrayList2)) {
                    String string = "";
                    if (PlayerSettingCenter.getMdlDirControlConfigopt()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            CacheDirConfig cacheDirConfig2 = (CacheDirConfig) it.next();
                            if (cacheDirConfig2 != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, cacheDirConfig2.getPath());
                                jSONObject.put("type", cacheDirConfig2.getType());
                                jSONArray.put(jSONObject);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("dirControl", jSONArray);
                            string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).replace("\\/", "/");
                        }
                    } else {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.add("dirControl", new Gson().toJsonTree(arrayList2));
                        string = jsonObject.toString();
                    }
                    if (!TextUtils.isEmpty(string)) {
                        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                        dataLoaderHelper.getClass();
                        TTVideoEngineLog.d("DataLoaderHelper", "set business dir control config");
                        dataLoaderHelper.LJJIFFI.LIZJ(2);
                        try {
                            dataLoaderHelper.LJIIJ.mBusinessDirControlConfigStr = string;
                        } finally {
                            dataLoaderHelper.LJJIFFI.LJFF(2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.eng4", "incai", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public ARunnableS376S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
