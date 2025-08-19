package Y;

import X.C0IO8;
import X.C0J23;
import X.C0J27;
import X.C0J28;
import X.C0J2B;
import X.C468760IJr;
import X.C473820IbJ;
import X.C492890JEm;
import X.C496360JRv;
import X.InterfaceC469200ILj;
import X.InterfaceC469490IMm;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.GameModuleManagerServiceImpl;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.usability.UsabilityReportService;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.minigame.merge.miniapp.view.RightAgeDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ARunnableS150S0200000_11 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$13(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((C0J2B) aRunnableS150S0200000_11.l0).lambda$initTeenMode$9((AwemeMainIpcProvider) aRunnableS150S0200000_11.l1);
    }

    public static final void run$2(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((BaseAppbrandGameActivity) aRunnableS150S0200000_11.l0).lambda$initTeenMode$0((AwemeMainIpcProvider) aRunnableS150S0200000_11.l1);
    }

    public static final void run$3(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS150S0200000_11.l0).lambda$initTeenMode$21((AwemeMainIpcProvider) aRunnableS150S0200000_11.l1);
    }

    public static final void run$4(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS150S0200000_11.l0).lambda$onJsCoreLoadSuccess$17((TimeMeter) aRunnableS150S0200000_11.l1);
    }

    public static final void run$5(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS150S0200000_11.l0).lambda$checkBaseLibVersionFail$19((Throwable) aRunnableS150S0200000_11.l1);
    }

    public static final void run$7(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((GameModuleManagerServiceImpl) aRunnableS150S0200000_11.l0).lambda$handleTeenMode$4((AwemeMainIpcProvider) aRunnableS150S0200000_11.l1);
    }

    public static final void run$8(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((C0J2B) aRunnableS150S0200000_11.l0).lambda$onJsCoreLoadSuccess$14((TimeMeter) aRunnableS150S0200000_11.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, NumberFormatException {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$17(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((TTVideoEngineImpl) aRunnableS150S0200000_11.l0).i7 = (InterfaceC469200ILj) aRunnableS150S0200000_11.l1;
    }

    public static final void run$18(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        ((C468760IJr) aRunnableS150S0200000_11.l0).f7 = (InterfaceC469200ILj) aRunnableS150S0200000_11.l1;
    }

    public static final void run$20(ARunnableS150S0200000_11 aRunnableS150S0200000_11) throws JSONException, NumberFormatException {
        ((C468760IJr) aRunnableS150S0200000_11.l0).LJLL((IVideoModel) aRunnableS150S0200000_11.l1);
    }

    public static final void run$10(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C0J28 c0j28 = (C0J28) aRunnableS150S0200000_11.l0;
        IBatManManger iBatManManger = (IBatManManger) aRunnableS150S0200000_11.l1;
        iBatManManger.LJIIL(c0j28.LIZIZ.mRootLayout);
        iBatManManger.LIZ();
        c0j28.LIZIZ.j.run();
    }

    public static final void run$11(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C0J28 c0j28 = (C0J28) aRunnableS150S0200000_11.l0;
        IBatManManger iBatManManger = (IBatManManger) aRunnableS150S0200000_11.l1;
        iBatManManger.LJIIL(c0j28.LIZIZ.mRootLayout);
        iBatManManger.LIZ();
        c0j28.LIZIZ.j.run();
    }

    public static final void run$15(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        View view;
        C0J23 c0j23 = (C0J23) aRunnableS150S0200000_11.l0;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) aRunnableS150S0200000_11.l1;
        if (!c0j23.isResume && (view = c0j23.d) != null) {
            view.setBackground(bitmapDrawable);
            c0j23.d.setVisibility(0);
        }
    }

    public static final void run$19(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C468760IJr c468760IJr = (C468760IJr) aRunnableS150S0200000_11.l0;
        Looper looper = (Looper) aRunnableS150S0200000_11.l1;
        c468760IJr.LLLFFI();
        VideoSurface videoSurface = c468760IJr.Y8;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(c468760IJr.LJ(), "[SRLog]setupTextureRender in child thread");
    }

    public static final void run$21(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C468760IJr c468760IJr = (C468760IJr) aRunnableS150S0200000_11.l0;
        Looper looper = (Looper) aRunnableS150S0200000_11.l1;
        c468760IJr.LLLFFI();
        VideoSurface videoSurface = c468760IJr.Y8;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(c468760IJr.LJ(), "[SRLog]setupTextureRender in child thread");
    }

    public static final void run$22(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        TTVideoEngineImpl tTVideoEngineImpl = (TTVideoEngineImpl) aRunnableS150S0200000_11.l0;
        Looper looper = (Looper) aRunnableS150S0200000_11.l1;
        tTVideoEngineImpl.LLLII();
        VideoSurface videoSurface = tTVideoEngineImpl.m9;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(tTVideoEngineImpl.LJ(), "[SRLog]setupTextureRender in child thread");
    }

    public static final void run$6(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        final AntiAddictionMgr antiAddictionMgr = (AntiAddictionMgr) aRunnableS150S0200000_11.l0;
        ((AwemeMainIpcProvider) aRunnableS150S0200000_11.l1).getTeenMode(antiAddictionMgr.getAppContext().getAppInfo().getAppId(), new IpcBaseCallback<Boolean>() { // from class: com.minigame.merge.miniapp.game.health.AntiAddictionMgr.9
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && bool != null) {
                    if (bool.booleanValue()) {
                        ((AntiAddictionMgr) AntiAddictionMgr.this.getAppContext().getService(GameHealthService.class)).applyTeenTip(C496360JRv.LJIJJLI(R.string.__res_0x7f1157ff));
                        return;
                    }
                    AntiAddictionMgr antiAddictionMgr2 = AntiAddictionMgr.this;
                    if (antiAddictionMgr2.mDialogFlag != 7) {
                        return;
                    }
                    antiAddictionMgr2.mDialogHelper.LIZIZ();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTeenMode ipc error, code=");
                sb.append(i);
                sb.append(", msg=");
                sb.append(str);
                BdpLogger.e("Anti-Mgr", StringBuilderCache.release(sb));
            }
        });
    }

    public static final void run$9(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        final C0J27 c0j27 = (C0J27) aRunnableS150S0200000_11.l0;
        AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) aRunnableS150S0200000_11.l1;
        c0j27.getClass();
        awemeMainIpcProvider.installPlugin("com.ss.android.ugc.aweme.plugin.xground.player", new IpcBaseCallback() { // from class: X.0J2g
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(final int i, final String str, Object obj) {
                final C0J27 c0j272 = c0j27;
                c0j272.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("installPlugin callback with: statusCode = ");
                sb.append(i);
                sb.append(", message = ");
                sb.append(str);
                sb.append(", result = ");
                sb.append(obj);
                BdpLogger.d("MiniGameCloudAbility", StringBuilderCache.release(sb));
                BdpPool.runOnMain(new Runnable() { // from class: X.0J2f
                    @Override // java.lang.Runnable
                    public final void run() {
                        final C0J27 c0j273 = c0j272;
                        int i2 = i;
                        String str2 = str;
                        if (i2 == 0) {
                            c0j273.LJIL();
                            return;
                        }
                        c0j273.getClass();
                        ((MiniGameLaunchViewService) c0j273.f.getService(MiniGameLaunchViewService.class)).showGameLoadingFail(Integer.toString(i2), str2, "重试", new InterfaceC492940JEr() { // from class: X.0J2h
                            @Override // X.InterfaceC492940JEr
                            public final void btnClick() {
                                C0J27 c0j274 = c0j273;
                                C484670Iso c484670Iso = c0j274.f;
                                Application application = c484670Iso.a;
                                String appId = c484670Iso.e.getAppId();
                                Objects.requireNonNull(appId);
                                SchemaInfo schemeInfo = c0j274.f.e.getSchemeInfo();
                                Objects.requireNonNull(schemeInfo);
                                C483820IrR.LJI(application, appId, schemeInfo.toSchema());
                            }
                        });
                    }
                });
            }
        });
    }

    public static final void run$23(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C0IO8 c0io8 = (C0IO8) aRunnableS150S0200000_11.l0;
        InterfaceC469490IMm interfaceC469490IMm = (InterfaceC469490IMm) aRunnableS150S0200000_11.l1;
        if (interfaceC469490IMm != null) {
            ((ArrayList) c0io8.LIZJ).remove(interfaceC469490IMm);
        } else {
            c0io8.getClass();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener: ");
            sb.append(((ArrayList) c0io8.LIZJ).size());
            TTVideoEngineLog.d("HeadsetStateMonitor", StringBuilderCache.release(sb));
        }
    }

    public static final void run$0(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        boolean z;
        final C0J27 c0j27 = (C0J27) aRunnableS150S0200000_11.l0;
        Long l = (Long) aRunnableS150S0200000_11.l1;
        c0j27.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (BlankScreenUtil.LIZJ().LJII == 1) {
            z = true;
        } else {
            z = false;
        }
        Bitmap snapshot = c0j27.getSnapshot(!z);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (snapshot != null) {
            final C473820IbJ c473820IbJ = new C473820IbJ();
            c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
            BlankScreenUtil.LIZIZ(c0j27.getAppContext(), snapshot, l.longValue(), c473820IbJ).certain((ICertainCall<C473820IbJ, N>) new ICertainCall<C473820IbJ, Object>() { // from class: X.0Ibb
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public final Object call(C473820IbJ c473820IbJ2, Throwable th, Flow flow) {
                    String str;
                    GameTimeline gameTimeline = (GameTimeline) c0j27.getMiniAppContext().getService(GameTimeline.class);
                    C473820IbJ c473820IbJ3 = c473820IbJ;
                    if (c473820IbJ3.LIZJ || c473820IbJ3.LIZLLL) {
                        if (c473820IbJ3.LIZLLL) {
                            str = "partial_blank";
                        } else {
                            str = "blank";
                        }
                        ((GameTimeline) c0j27.getMiniAppContext().getService(GameTimeline.class)).reportLastedDrawCall();
                        ((UsabilityReportService) c0j27.getMiniAppContext().getService(UsabilityReportService.class)).collectAndReportMessages(str);
                        gameTimeline.blankDetection(jCurrentTimeMillis, c473820IbJ);
                    }
                    gameTimeline.runtimePerfEvent(gameTimeline.getCurRouteId(), "close");
                    return null;
                }
            }).start();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0047 -> B:14:0x0048). Please report as a decompilation issue!!! */
    public static final void run$1(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        Bitmap bitmapScreenshot;
        C0J27 c0j27 = (C0J27) aRunnableS150S0200000_11.l0;
        IMglGameEngineAbility iMglGameEngineAbility = (IMglGameEngineAbility) aRunnableS150S0200000_11.l1;
        c0j27.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.MiniGameCloudAbility", "lambda$getSnapshot$10", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameCloudAbility", "getSnapshot", th);
        }
        if (c0j27.mRootLayout.getWidth() > 0 && c0j27.mRootLayout.getHeight() > 0) {
            if (Build.VERSION.SDK_INT >= 26) {
                bitmapScreenshot = iMglGameEngineAbility.screenshot(0);
            } else {
                bitmapScreenshot = iMglGameEngineAbility.screenshot(1);
            }
        } else {
            bitmapScreenshot = null;
        }
        synchronized (c0j27.d) {
            c0j27.c = bitmapScreenshot;
            c0j27.b = false;
            c0j27.d.notifyAll();
        }
    }

    public static final void run$12(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        boolean z;
        final C0J23 c0j23 = (C0J23) aRunnableS150S0200000_11.l0;
        Long l = (Long) aRunnableS150S0200000_11.l1;
        c0j23.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (BlankScreenUtil.LIZJ().LJII == 1) {
            z = true;
        } else {
            z = false;
        }
        Bitmap snapshot = c0j23.getSnapshot(!z);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (snapshot != null) {
            final C473820IbJ c473820IbJ = new C473820IbJ();
            c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
            BlankScreenUtil.LIZIZ(c0j23.getAppContext(), snapshot, l.longValue(), c473820IbJ).certain((ICertainCall<C473820IbJ, N>) new ICertainCall<C473820IbJ, Object>() { // from class: X.0Ibc
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public final Object call(C473820IbJ c473820IbJ2, Throwable th, Flow flow) {
                    String str;
                    GameTimeline gameTimeline = (GameTimeline) c0j23.getMiniAppContext().getService(GameTimeline.class);
                    C473820IbJ c473820IbJ3 = c473820IbJ;
                    if (c473820IbJ3.LIZJ || c473820IbJ3.LIZLLL) {
                        if (c473820IbJ3.LIZLLL) {
                            str = "partial_blank";
                        } else {
                            str = "blank";
                        }
                        ((GameTimeline) c0j23.getMiniAppContext().getService(GameTimeline.class)).reportLastedDrawCall();
                        ((UsabilityReportService) c0j23.getMiniAppContext().getService(UsabilityReportService.class)).collectAndReportMessages(str);
                        gameTimeline.blankDetection(jCurrentTimeMillis, c473820IbJ);
                    }
                    gameTimeline.runtimePerfEvent(gameTimeline.getCurRouteId(), "close");
                    return null;
                }
            }).start();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0047 -> B:14:0x0048). Please report as a decompilation issue!!! */
    public static final void run$14(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        Bitmap bitmapScreenshot;
        C0J23 c0j23 = (C0J23) aRunnableS150S0200000_11.l0;
        IMglGameEngineAbility iMglGameEngineAbility = (IMglGameEngineAbility) aRunnableS150S0200000_11.l1;
        c0j23.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.min23", "lambda$getSnapshot$2", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("NormalMiniGameActivity", "getSnapshot", th);
        }
        if (c0j23.mRootLayout.getWidth() > 0 && c0j23.mRootLayout.getHeight() > 0) {
            if (Build.VERSION.SDK_INT >= 26) {
                bitmapScreenshot = iMglGameEngineAbility.screenshot(0);
            } else {
                bitmapScreenshot = iMglGameEngineAbility.screenshot(1);
            }
        } else {
            bitmapScreenshot = null;
        }
        synchronized (c0j23.h) {
            c0j23.g = bitmapScreenshot;
            c0j23.f = false;
            c0j23.h.notifyAll();
        }
    }

    public static final void run$16(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        LaunchLoadingView launchLoadingView = (LaunchLoadingView) aRunnableS150S0200000_11.l0;
        C492890JEm c492890JEm = (C492890JEm) aRunnableS150S0200000_11.l1;
        if (!launchLoadingView.x) {
            int i = c492890JEm.LIZ;
            if (i < 12) {
                launchLoadingView.s.setImageResource(R.drawable.__res_0x7f0845c7);
            } else if (i > 12) {
                launchLoadingView.s.setImageResource(R.drawable.__res_0x7f0845c6);
            } else {
                launchLoadingView.s.setImageResource(R.drawable.__res_0x7f0845c5);
            }
            String str = c492890JEm.LIZJ;
            if (launchLoadingView.r.getCurrentActivity() != null) {
                Activity currentActivity = launchLoadingView.r.getCurrentActivity();
                if (str == null) {
                    str = "";
                }
                launchLoadingView.f8317t = new RightAgeDialog(currentActivity, str);
            }
        }
    }

    public static final void run$24(ARunnableS150S0200000_11 aRunnableS150S0200000_11) {
        C0IO8 c0io8 = (C0IO8) aRunnableS150S0200000_11.l0;
        InterfaceC469490IMm interfaceC469490IMm = (InterfaceC469490IMm) aRunnableS150S0200000_11.l1;
        if (interfaceC469490IMm != null) {
            if (!((ArrayList) c0io8.LIZJ).contains(interfaceC469490IMm)) {
                ((ArrayList) c0io8.LIZJ).add(interfaceC469490IMm);
            }
        } else {
            c0io8.getClass();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener: ");
            sb.append(((ArrayList) c0io8.LIZJ).size());
            TTVideoEngineLog.d("HeadsetStateMonitor", StringBuilderCache.release(sb));
        }
    }

    public ARunnableS150S0200000_11(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
