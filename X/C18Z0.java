package X;

import Y.ATListenerS649S0100000_44;
import android.content.Context;
import android.graphics.PointF;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.ui.compliance.button.normal.SplashAdWaveButton;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Z0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Z0 extends RelativeLayout implements C18YX, C0IOF, C18YV {
    public C18YD a;
    public C18Z3 b;
    public C21344218Yb c;
    public final C0IOE d;
    public final RelativeLayout e;
    public long f;
    public boolean g;

    @Override // X.C18YX
    public final void LIZ() {
    }

    @Override // X.C18YX
    public final void LJI() {
    }

    @Override // X.C18YX
    public final void LIZLLL() {
        C18Z3 c18z3 = this.b;
        if (c18z3 != null) {
            c18z3.onRenderStart();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C21344218Yb c21344218Yb = this.c;
        if (c21344218Yb != null) {
            c21344218Yb.destroy();
        }
    }

    @Override // X.C18YX
    public final void LIZJ() throws JSONException {
        C18XP.LIZ(this.a, "show_over", new JSONObject(), new JSONObject());
        C18Z3 c18z3 = this.b;
        if (c18z3 != null) {
            c18z3.onSplashTimeout();
        }
        QmiHandler.removeMessages2(this.d, -1);
    }

    @Override // X.C18YX
    public final void LJ() throws JSONException {
        C18XP.LIZ(this.a, "show_failed", new JSONObject(), new JSONObject());
        C18Z3 c18z3 = this.b;
        if (c18z3 != null) {
            c18z3.onRenderFinish(0L, false);
        }
        QmiHandler.removeMessages2(this.d, -1);
    }

    public final boolean LJFF() {
        C18YD c18yd = this.a;
        if (c18yd == null) {
            return false;
        }
        C18YM c18ymLJJIJIL = c18yd.LJJIJIL(c18yd.w);
        Intrinsics.checkNotNullExpressionValue(c18ymLJJIJIL, "splashAd.generateSplashAdInfo(null)");
        C18YP c18yp = new C18YP();
        c18yp.LIZIZ = C21342318Xi.LJIJJLI(c18yd.f4461m);
        c18yp.LIZ = C21342318Xi.LJIJJLI(c18yd.l);
        c18yp.LIZLLL = C21342318Xi.LJIJJLI(c18yd.v);
        c18yp.LJ = C21342318Xi.LJIJJLI(c18yd.o);
        c18ymLJJIJIL.LJIIIZ = new C18YO(c18yp);
        c18ymLJJIJIL.LJIIZILJ = 0;
        C18Z3 c18z3 = this.b;
        if (c18z3 != null) {
            c18z3.onClick(c18ymLJJIJIL);
            return true;
        }
        return true;
    }

    @Override // X.C0IOF
    public final void handleMsg(Message message) throws JSONException {
        if (message != null && message.what == -1) {
            this.g = true;
            C21344218Yb c21344218Yb = this.c;
            if (c21344218Yb != null) {
                c21344218Yb.LIZ();
            }
            C18Z3 c18z3 = this.b;
            if (c18z3 != null) {
                c18z3.onSplashTimeout();
            }
        }
    }

    public C18Z0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "MiniSplashAdView_<init>_mHandler");
        this.d = c0ioe;
        this.e = new RelativeLayout(context);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.v.MiniSplashAdView", "com_ss_android_ad_splash_view_MiniSplashAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C18YV
    public final void LJIIIIZZ(C18YQ c18yq, int i) {
        if (LJFF()) {
            C21344218Yb c21344218Yb = this.c;
            if (c21344218Yb != null) {
                c21344218Yb.destroy();
            }
            QmiHandler.removeMessages2(this.d, -1);
        }
    }

    @Override // X.C18YX
    public final void LJII(long j, boolean z) throws JSONException {
        View anchorView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        long j2;
        long j3;
        C21342518Xk c21342518Xk;
        IAdTrackerDepend iAdTrackerDepend;
        this.f = System.currentTimeMillis();
        C18YD c18yd = this.a;
        List<String> list = null;
        if (c18yd != null) {
            C18XP.LIZ(c18yd, "show", new JSONObject(), new JSONObject());
            if (c18yd.LJJJJL() && (c21342518Xk = c18yd.C) != null && c21342518Xk.LIZ != null && (iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdTrackerDepend.class, null, 2, null)) != null) {
                C21342518Xk c21342518Xk2 = c18yd.C;
                if (c21342518Xk2 != null) {
                    list = c21342518Xk2.LIZ;
                }
                iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("show", list, c18yd.k, c18yd.getLogExtra(), null, true, -1L, null));
            }
        }
        C18YD c18yd2 = this.a;
        if (c18yd2 != null) {
            C0IOE c0ioe = this.d;
            Message messageObtain = Message.obtain();
            messageObtain.what = -1;
            if (c18yd2.T2 >= 0) {
                j2 = c18yd2.V2.LIZIZ;
            } else {
                j2 = c18yd2.f;
            }
            c0ioe.sendMessageDelayed(messageObtain, j2);
            C18Z3 c18z3 = this.b;
            if (c18z3 != null) {
                if (c18yd2.T2 >= 0) {
                    j3 = c18yd2.V2.LIZIZ;
                } else {
                    j3 = c18yd2.f;
                }
                c18z3.onRenderFinish(j3, true);
            }
        }
        C18YD c18yd3 = this.a;
        if (c18yd3 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C18Z2 c18z2 = new C18Z2(context, c18yd3, this.e, this);
            C21351818aP c21351818aP = c18z2.LIZIZ.p1;
            if (c21351818aP != null && c21351818aP.LIZ().length() > 0) {
                C21363818cL c21363818cL = c18z2.LIZIZ.p;
                if (c21363818cL != null) {
                    c21363818cL.LJJIIZI = 1501;
                }
                RelativeLayout relativeLayout = c18z2.LIZJ;
                SplashAdWaveButton splashAdWaveButton = new SplashAdWaveButton(c18z2.LIZ);
                splashAdWaveButton.LIZ(c21351818aP);
                splashAdWaveButton.setId(R.id.yss);
                SceneContextHookUtil.setViewInvokePoint(splashAdWaveButton, "com.ss.android.ad.splash.compliance.MiniSplashComplianceManager.attachButtonStyleView()");
                RelativeLayout relativeLayoutLJIIJJI = C0X7D.LJIIJJI(false, relativeLayout, splashAdWaveButton);
                SplashAdWaveButton splashAdWaveButton2 = c18z2.LJ;
                if ((splashAdWaveButton2 instanceof C18ZB) && splashAdWaveButton2 != null) {
                    anchorView = splashAdWaveButton2.getAnchorView();
                } else {
                    anchorView = null;
                }
                C0X7D.LJFF(relativeLayoutLJIIJJI, anchorView);
                ViewGroup.LayoutParams layoutParams = splashAdWaveButton.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && c21351818aP.LJIILIIL > 0.0f) {
                    String str = ScreenUtils.LIZ;
                    marginLayoutParams.bottomMargin = (int) (ScreenUtils.LIZIZ(splashAdWaveButton.getContext(), true) * c21351818aP.LJIILIIL);
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(splashAdWaveButton, new ATListenerS649S0100000_44(c18z2, 4));
                c18z2.LJ = splashAdWaveButton;
            }
        }
    }

    @Override // X.C18YV
    public final void LIZIZ(C18YQ c18yq, int i, PointF clickPoint, JSONObject extraJson, JSONObject adExtraJson) throws JSONException {
        IAdTrackerDepend iAdTrackerDepend;
        Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        Intrinsics.checkNotNullParameter(adExtraJson, "adExtraJson");
        C18XP.LIZ(this.a, "click", extraJson, adExtraJson);
        C18YD c18yd = this.a;
        if (c18yd != null && c18yd.H != null && (iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdTrackerDepend.class, null, 2, null)) != null) {
            iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("click", c18yd.H, c18yd.k, c18yd.getLogExtra(), null, true, -1L, null));
        }
        if (LJFF()) {
            C21344218Yb c21344218Yb = this.c;
            if (c21344218Yb != null) {
                c21344218Yb.destroy();
            }
            QmiHandler.removeMessages2(this.d, -1);
        }
    }
}
