package Y;

import O.O;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1HD6;
import X.C2348811GqC;
import X.C2350081GsF;
import X.C2350091GsG;
import X.C2385091IIe;
import X.C470940ISb;
import X.C624402Ox;
import X.InterfaceC2360561HLv;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.ContentLoadingProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.audiott.AudioEnginePlayer;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ARunnableS387S0100000_51 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$10(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        DeclarativeVideoPlayBoxViewBaseImpl.m556seek$lambda19((DeclarativeVideoPlayBoxViewBaseImpl) aRunnableS387S0100000_51.l0);
    }

    public static final void run$13(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ((ProfileEditSignatureFragment) aRunnableS387S0100000_51.l0).lambda$onResume$0();
    }

    public static final void run$14(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ((ProfileEditSignatureFragment) aRunnableS387S0100000_51.l0).lambda$initShareSignatureContainer$4();
    }

    public static final void run$17(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ((ZoomableControllerImp) aRunnableS387S0100000_51.l0).lambda$new$0();
    }

    public static final void run$3(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        LynxAlphaVideo.m454createView$lambda1$lambda0((LynxAlphaVideo) aRunnableS387S0100000_51.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$18(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ((com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp) aRunnableS387S0100000_51.l0).LJIJJLI = false;
    }

    public static final void run$16(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C1HD6 c1hd6 = (C1HD6) aRunnableS387S0100000_51.l0;
        c1hd6.LIZJ = false;
        c1hd6.LIZIZ.dismiss();
    }

    public static final void run$5(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        AudioEnginePlayer this$0 = (AudioEnginePlayer) aRunnableS387S0100000_51.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL();
    }

    public static final void run$6(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2350091GsG this$0 = (C2350091GsG) aRunnableS387S0100000_51.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIIJJI();
    }

    public static final void run$7(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2350091GsG this$0 = (C2350091GsG) aRunnableS387S0100000_51.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJIIJJI();
    }

    public static final void run$8(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2350081GsF this$0 = (C2350081GsF) aRunnableS387S0100000_51.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ();
    }

    public static final void run$9(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2350081GsF this$0 = (C2350081GsF) aRunnableS387S0100000_51.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ();
    }

    public static final void run$1(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) aRunnableS387S0100000_51.l0;
        contentLoadingProgressBar.b = false;
        contentLoadingProgressBar.a = -1L;
        contentLoadingProgressBar.setVisibility(8);
    }

    public static final void run$15(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        InterfaceC2360561HLv interfaceC2360561HLv;
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = (ScanQRCodeActivityV2) aRunnableS387S0100000_51.l0;
        scanQRCodeActivityV2.p = false;
        IQRCodeScanner iQRCodeScanner = scanQRCodeActivityV2.h;
        if (iQRCodeScanner != null && (interfaceC2360561HLv = scanQRCodeActivityV2.i) != null) {
            iQRCodeScanner.enableCameraScan(true, interfaceC2360561HLv.LIZIZ());
        }
    }

    public static final void run$2(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) aRunnableS387S0100000_51.l0;
        if (!contentLoadingProgressBar.c) {
            contentLoadingProgressBar.a = System.currentTimeMillis();
            contentLoadingProgressBar.setVisibility(0);
        }
    }

    public static final void run$0(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) aRunnableS387S0100000_51.l0;
        contentLoadingProgressBar.c = true;
        TimonTransmit.android_view_View_removeCallbacks(contentLoadingProgressBar, contentLoadingProgressBar.e);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = contentLoadingProgressBar.a;
        long j2 = jCurrentTimeMillis - j;
        if (j2 < 500 && j != -1) {
            if (!contentLoadingProgressBar.b) {
                TimonTransmit.android_view_View_postDelayed(contentLoadingProgressBar, contentLoadingProgressBar.d, 500 - j2);
                contentLoadingProgressBar.b = true;
                return;
            }
            return;
        }
        contentLoadingProgressBar.setVisibility(8);
    }

    public static final void run$11(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2385091IIe c2385091IIe = (C2385091IIe) aRunnableS387S0100000_51.l0;
        if (c2385091IIe.LJFF) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c2385091IIe.LJI;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(jCurrentTimeMillis, "delay_time");
            c1849320y7D.LJI(Boolean.TRUE, "is_end");
            C1866710yZG.LJFF("audio_delay_send", c1849320y7D.builder());
        }
    }

    public static final void run$12(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        C2385091IIe c2385091IIe = (C2385091IIe) aRunnableS387S0100000_51.l0;
        c2385091IIe.LJIIL();
        c2385091IIe.LJJ(false);
        IMLog.i("finish readAudioBuffer, releaseAudio");
        try {
            c2385091IIe.LJIJJLI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "lambda$readAudioBuffer$1", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = StackTraceUtils.getStackTraceString(e);
            IMLog.LIZJ(O.C("realStopWithASR fail = ", stackTraceString));
            C2348811GqC.LJFF(c2385091IIe.LJIJI, 14, stackTraceString, 4);
        }
        c2385091IIe.LJ = true;
        C2348811GqC.LJFF(c2385091IIe.LJIJI, 2, null, 6);
        C470940ISb.LIZIZ(new ARunnableS387S0100000_51(c2385091IIe, 11));
    }

    public static final void run$4(ARunnableS387S0100000_51 aRunnableS387S0100000_51) {
        ((HybridMultiMonitor) aRunnableS387S0100000_51.l0).getClass();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.webx.monitor.weboffline.NewWebOfflineMonitor");
            C624402Ox.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "beginMonitor", C624402Ox.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", new Object[0]));
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.hyb3", "injweoff", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            MonitorLog.i("HybridMultiMonitor", "Not Found NewWebOfflineMonitor");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb3", "injweoff", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.webx.monitor.falconx.NewFalconXMonitor");
            C624402Ox.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "beginMonitor", C624402Ox.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "getInstance", new Object[0]));
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mon1.hyb3", "injfal1x", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            MonitorLog.i("HybridMultiMonitor", "Not Found NewFalconXMonitor");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.mon1.hyb3", "injfal1x", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th2);
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.monitorV2.forest.ForestMonitorHelper");
            C624402Ox.LIZJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3, "startMonitor", C624402Ox.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3));
        } catch (ClassNotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.mon1.hyb3", "injfor5", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            MonitorLog.i("HybridMultiMonitor", "Not Found ForestMonitorHelper");
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.mon1.hyb3", "injfor5", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th3);
        }
    }

    public ARunnableS387S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
