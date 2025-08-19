package Y;

import X.C1764010vtc;
import X.C1785350wS2;
import X.C1789370wYW;
import X.C1799200woN;
import X.C1799510wos;
import X.C492840JEh;
import android.content.Context;
import android.view.TextureView;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.room.InvalidationTracker;
import com.GlobalProxyLancet;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameManager;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VESurfaceCallback;
import com.ss.android.vesdk.camera.ICameraPreview;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ARunnableS371S0100000_35 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$23(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1764010vtc.LJIJJ((C1764010vtc) aRunnableS371S0100000_35.l0);
    }

    public static final void run$5(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((InvalidationTracker) aRunnableS371S0100000_35.l0).onAutoCloseCallback();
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$13(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((TECameraServer) aRunnableS371S0100000_35.l0).mCameraInstance = null;
    }

    public static final void run$17(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((MainProcessProxyActivity) aRunnableS371S0100000_35.l0).finish();
    }

    public static final void run$18(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((MainProcessProxyActivity) aRunnableS371S0100000_35.l0).finish();
    }

    public static final void run$22(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity) aRunnableS371S0100000_35.l0).finish();
    }

    public static final void run$0(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1785350wS2 c1785350wS2 = (C1785350wS2) aRunnableS371S0100000_35.l0;
        c1785350wS2.b.LIZ(c1785350wS2.c, c1785350wS2.d);
    }

    public static final void run$1(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1785350wS2 c1785350wS2 = (C1785350wS2) aRunnableS371S0100000_35.l0;
        c1785350wS2.b.LIZ(c1785350wS2.c, c1785350wS2.d);
    }

    public static final void run$10(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    public static final void run$11(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("END TRANSACTION", Collections.emptyList());
    }

    public static final void run$19(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        VESurfaceCallback this$0 = (VESurfaceCallback) aRunnableS371S0100000_35.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ();
    }

    public static final void run$2(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1785350wS2 c1785350wS2 = (C1785350wS2) aRunnableS371S0100000_35.l0;
        c1785350wS2.b.LIZ(c1785350wS2.c, c1785350wS2.d);
    }

    public static final void run$20(ARunnableS371S0100000_35 aRunnableS371S0100000_35) throws JSONException {
        ICameraPreview iCameraPreview = ((TERecorder) aRunnableS371S0100000_35.l0).LJII;
        if (iCameraPreview instanceof VECameraCapture) {
            ((VECameraCapture) iCameraPreview).LJJIII();
        }
    }

    public static final void run$26(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aRunnableS371S0100000_35.l0, R.string.__res_0x7f118049, 1));
    }

    public static final void run$27(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aRunnableS371S0100000_35.l0, R.string.__res_0x7f118048, 1));
    }

    public static final void run$29(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        LineChartView lineChartView = (LineChartView) aRunnableS371S0100000_35.l0;
        lineChartView.LJFF();
        lineChartView.requestLayout();
        lineChartView.postInvalidate();
    }

    public static final void run$3(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1785350wS2 c1785350wS2 = (C1785350wS2) aRunnableS371S0100000_35.l0;
        c1785350wS2.b.LIZ(c1785350wS2.c, c1785350wS2.d);
    }

    public static final void run$4(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1785350wS2 c1785350wS2 = (C1785350wS2) aRunnableS371S0100000_35.l0;
        c1785350wS2.b.LIZ(c1785350wS2.c, c1785350wS2.d);
    }

    public static final void run$6(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    public static final void run$7(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    public static final void run$8(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("TRANSACTION SUCCESSFUL", Collections.emptyList());
    }

    public static final void run$9(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        ((C1789370wYW) aRunnableS371S0100000_35.l0).b.LIZ("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    public static final void run$12(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((C1799200woN) aRunnableS371S0100000_35.l0).LJII.LIZIZ.getApplicationContext(), "今天TA接受到的邀请太多啦，明天再试试吧", 0));
    }

    public static final void run$15(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aRunnableS371S0100000_35.l0;
        appbrandLiveWindow.LJIJ.setVisibility(8);
        appbrandLiveWindow.LIZLLL("0");
    }

    public static final void run$21(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        C1799510wos c1799510wos = (C1799510wos) aRunnableS371S0100000_35.l0;
        c1799510wos.getClass();
        BdpLogger.w("JavaGameRecorder", "retrying to start record...");
        c1799510wos.LIZ.LIZLLL.startRecord();
    }

    public static final void run$25(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        TextureView textureView = (TextureView) aRunnableS371S0100000_35.l0;
        AnimaXLog.LIZIZ("AnimaXFirstFrameAwareSurfaceTexture", "Triggering layer update via opacity toggle");
        boolean zIsOpaque = textureView.isOpaque();
        textureView.setOpaque(!zIsOpaque);
        textureView.setOpaque(zIsOpaque);
    }

    public static final void run$28(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        LineChartView lineChartView = (LineChartView) aRunnableS371S0100000_35.l0;
        lineChartView.H.setClickable(lineChartView.LIZ(true));
        lineChartView.I.setClickable(lineChartView.LIZ(false));
    }

    public static final void run$14(ARunnableS371S0100000_35 aRunnableS371S0100000_35) throws JSONException {
        AdDownloadModel adDownloadModel = (AdDownloadModel) aRunnableS371S0100000_35.l0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creative_id", adDownloadModel.getId());
            jSONObject.put("log_extra", adDownloadModel.getLogExtra());
            MiniAppManager.inst().setAdJson(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl", "lambda$processAdDownloadModel$2", "java/lang/Exception", ProfileManager.VERSION);
            MiniAppService.inst().getBaseLibDepend().catchException(e);
        }
    }

    public static final void run$24(ARunnableS371S0100000_35 aRunnableS371S0100000_35) throws JSONException {
        AdDownloadModel adDownloadModel = (AdDownloadModel) aRunnableS371S0100000_35.l0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creative_id", adDownloadModel.getId());
            jSONObject.put("log_extra", adDownloadModel.getLogExtra());
            MiniGameManager.inst().setAdJson(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.BdpAdDependServiceImpl", "lambda$processAdDownloadModel$5", "java/lang/Exception", ProfileManager.VERSION);
            MiniGameService.inst().getBaseLibDepend().catchException(e);
        }
    }

    public static final void run$16(ARunnableS371S0100000_35 aRunnableS371S0100000_35) {
        final AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aRunnableS371S0100000_35.l0;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) appbrandLiveWindow.LJIIIIZZ.getLayoutParams();
        layoutParams.rightMargin = -C492840JEh.LIZ(appbrandLiveWindow.LJFF.getApplicationContext(), 100.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appbrandLiveWindow.LJIIIIZZ, layoutParams);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -C492840JEh.LIZ(appbrandLiveWindow.LIZ, 112.0f), 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0x5X
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                appbrandLiveWindow.LJIIIIZZ.clearAnimation();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) appbrandLiveWindow.LJIIIIZZ.getLayoutParams();
                layoutParams2.rightMargin = C492840JEh.LIZ(appbrandLiveWindow.LIZ, 12.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appbrandLiveWindow.LJIIIIZZ, layoutParams2);
            }
        });
        appbrandLiveWindow.LJIIIIZZ.setAnimation(translateAnimation);
        translateAnimation.startNow();
    }

    public ARunnableS371S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
