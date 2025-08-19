package X;

import O.O;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.top.right.ITopRightEntranceService;
import com.ss.android.ugc.aweme.top.right.TopRightEntranceServiceDummy;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140670fgE extends PopupWindow {
    public final Lazy LIZ;
    public AnimatorSet LIZIZ;
    public AnimatorSet LIZJ;
    public Disposable LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Activity LJI;
    public final C1136690fZo LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public int LJIILIIL;
    public float LJIILJJIL;
    public final C05KN LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public Function0<Unit> LJIJ;
    public Function0<Unit> LJIJI;
    public Function1<? super String, Unit> LJIJJ;
    public View LJIJJLI;

    public final float LIZIZ() {
        return ((Number) this.LJIIL.getValue()).floatValue();
    }

    public final boolean LIZJ() {
        return ((Boolean) this.LJIIIIZZ.getValue()).booleanValue();
    }

    public final void LIZLLL() {
        View closeIcon;
        View goldText;
        View goldIcon;
        View guideText;
        View guideContainer;
        View commendText;
        C05KN c05kn = this.LJIILL;
        if (c05kn != null && (commendText = c05kn.getCommendText()) != null) {
            commendText.setVisibility(8);
        }
        C05KN c05kn2 = this.LJIILL;
        if (c05kn2 != null && (guideContainer = c05kn2.getGuideContainer()) != null) {
            guideContainer.setVisibility(8);
        }
        C05KN c05kn3 = this.LJIILL;
        if (c05kn3 != null && (guideText = c05kn3.getGuideText()) != null) {
            guideText.setVisibility(8);
        }
        C05KN c05kn4 = this.LJIILL;
        if (c05kn4 != null && (goldIcon = c05kn4.getGoldIcon()) != null) {
            goldIcon.setVisibility(8);
        }
        C05KN c05kn5 = this.LJIILL;
        if (c05kn5 != null && (goldText = c05kn5.getGoldText()) != null) {
            goldText.setVisibility(8);
        }
        C05KN c05kn6 = this.LJIILL;
        if (c05kn6 != null && (closeIcon = c05kn6.getCloseIcon()) != null) {
            closeIcon.setVisibility(8);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        ALog.i("AssistantCaption", "dismiss is called.");
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        View viewLIZIZ = C1021840caZ.LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setAlpha(1.0f);
        }
        AnimatorSet animatorSet = this.LIZIZ;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LIZIZ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LIZIZ = null;
        AnimatorSet animatorSet3 = this.LIZJ;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.LIZJ;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.LIZJ = null;
        Function0<Unit> function0 = this.LJIJI;
        if (function0 != null) {
            function0.invoke();
        }
        this.LJIJI = null;
        this.LJIJJ = null;
        if (!this.LJI.isFinishing() && isShowing()) {
            try {
                if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(this);
                }
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl.v.cap1.ass31", "odes", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("AssistantCaption", O.C("errorMsg = ", e.getMessage()));
            }
        }
        View contentView = getContentView();
        if (contentView != null) {
            TimonTransmit.android_view_View_removeCallbacks(contentView, (Runnable) this.LJIIZILJ.getValue());
        }
    }

    public C1140670fgE(final FragmentActivity activity, final C1136690fZo assistantModel) {
        C05KN c05kn;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(223));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(206));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(224));
        this.LJI = activity;
        this.LJII = assistantModel;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 176));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(464));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 348));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 347));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 174));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS550S0200000_25(this, assistantModel, 28));
        this.LJIILLIIL = lazy;
        if (LIZJ()) {
            final C1140570fg4 c1140570fg4 = (C1140570fg4) lazy.getValue();
            c05kn = new C05KN(activity, c1140570fg4, assistantModel) { // from class: X.0fgL
                public Map<Integer, View> c;

                @Override // X.C05KN
                public View getCommendContainer() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d94);
                }

                @Override // X.C05KN
                public View getGuideContainer() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kct);
                }

                @Override // X.C05KN
                public View getCloseIcon() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cy4);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getCommendText() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d95);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getContainerView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGoldIcon() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j5l);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGoldText() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6f);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGuideText() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i2r);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getLuckyBagView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p9_);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
                @Override // X.C05KN
                public final void LIZ() {
                    String topRightEntranceUrl;
                    Drawable defaultTopRightEntranceDrawable;
                    String strLIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    String strLIZJ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
                    String strLIZ2;
                    boolean z;
                    String strLJ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
                    String strLIZIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor6;
                    String strLIZ3;
                    String strLIZIZ2;
                    String strLIZJ2;
                    String strLIZLLL;
                    String strLIZIZ3;
                    FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d026a, this);
                    ITopRightEntranceService iTopRightEntranceServiceLIZ = TopRightEntranceServiceDummy.LIZ();
                    String strLIZ4 = null;
                    if (iTopRightEntranceServiceLIZ != null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        topRightEntranceUrl = iTopRightEntranceServiceLIZ.getTopRightEntranceUrl(context);
                    } else {
                        topRightEntranceUrl = null;
                    }
                    ITopRightEntranceService iTopRightEntranceServiceLIZ2 = TopRightEntranceServiceDummy.LIZ();
                    if (iTopRightEntranceServiceLIZ2 != null) {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        defaultTopRightEntranceDrawable = iTopRightEntranceServiceLIZ2.getDefaultTopRightEntranceDrawable(context2);
                    } else {
                        defaultTopRightEntranceDrawable = null;
                    }
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p9_);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) topRightEntranceUrl);
                    ScaleType scaleType = ScaleType.FIT_XY;
                    lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
                    lightenImageRequestBuilderLoad.LJIJJ = defaultTopRightEntranceDrawable;
                    lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0csa
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }
                    });
                    TextView textView = (TextView) LIZIZ(R.id.d95);
                    C1137050faO c1137050faOLJ = getModel().LJ();
                    if (c1137050faOLJ != null) {
                        strLIZ = c1137050faOLJ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    textView.setText(strLIZ);
                    try {
                        C1137050faO c1137050faOLJ2 = getModel().LJ();
                        if (c1137050faOLJ2 == null || (strLIZIZ3 = c1137050faOLJ2.LIZIZ()) == null) {
                            strLIZIZ3 = "#161823";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionWithCommendView", O.C("commendReasonColor errorMsg = ", th.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    }
                    ((TextView) LIZIZ(R.id.d95)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    TextView textView2 = (TextView) LIZIZ(R.id.i2r);
                    C1137920fbn c1137920fbnLJI = getModel().LJI();
                    if (c1137920fbnLJI != null) {
                        strLIZJ = c1137920fbnLJI.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    textView2.setText(strLIZJ);
                    try {
                        C1137920fbn c1137920fbnLJI2 = getModel().LJI();
                        if (c1137920fbnLJI2 == null || (strLIZLLL = c1137920fbnLJI2.LIZLLL()) == null) {
                            strLIZLLL = "#161823";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZLLL);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionWithCommendView", O.C("guideTextColor errorMsg = ", th2.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    }
                    ((TextView) LIZIZ(R.id.i2r)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                    C1137920fbn c1137920fbnLJI3 = getModel().LJI();
                    if (c1137920fbnLJI3 != null) {
                        strLIZ2 = c1137920fbnLJI3.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    if (strLIZ2 != null && strLIZ2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        ((ImageView) LIZIZ(R.id.j5l)).setVisibility(8);
                        LIZIZ(R.id.j6f).setVisibility(8);
                    } else {
                        C1137920fbn c1137920fbnLJI4 = getModel().LJI();
                        if (c1137920fbnLJI4 != null) {
                            strLJ = c1137920fbnLJI4.LJ();
                        } else {
                            strLJ = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) strLJ);
                        lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f081874;
                        lightenImageRequestBuilderLoad2.intoImageView((ImageView) LIZIZ(R.id.j5l));
                        lightenImageRequestBuilderLoad2.display();
                        TextView textView3 = (TextView) LIZIZ(R.id.j6f);
                        C1137920fbn c1137920fbnLJI5 = getModel().LJI();
                        if (c1137920fbnLJI5 != null) {
                            strLIZ4 = c1137920fbnLJI5.LIZ();
                        }
                        textView3.setText(strLIZ4);
                        try {
                            C1137920fbn c1137920fbnLJI6 = getModel().LJI();
                            if (c1137920fbnLJI6 == null || (strLIZIZ = c1137920fbnLJI6.LIZIZ()) == null) {
                                strLIZIZ = "#F58900";
                            }
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                            ALog.e("AssistantCaptionWithCommendView", O.C("goldAmountColor errorMsg = ", th3.getMessage()));
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900");
                        }
                        ((TextView) LIZIZ(R.id.j6f)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
                    }
                    try {
                        C1140760fgN c1140760fgNLIZLLL = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL == null || (strLIZJ2 = c1140760fgNLIZLLL.LIZJ()) == null) {
                            strLIZJ2 = "#ECF8FF";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ2);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionWithCommendView", O.C("startColor errorMsg = ", th4.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECF8FF");
                    }
                    try {
                        C1140760fgN c1140760fgNLIZLLL2 = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL2 == null || (strLIZIZ2 = c1140760fgNLIZLLL2.LIZIZ()) == null) {
                            strLIZIZ2 = "#F4FFFC";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ2);
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionWithCommendView", O.C("midColor errorMsg = ", th5.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F4FFFC");
                    }
                    String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "#FFF3F3";
                    try {
                        C1140760fgN c1140760fgNLIZLLL3 = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL3 == null || (strLIZ3 = c1140760fgNLIZLLL3.LIZ()) == null) {
                            strLIZ3 = "#FFF3F3";
                        }
                        strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ3);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor6 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    } catch (Throwable th6) {
                        CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.dyl.v.cap1.ass5", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionWithCommendView", O.C("endColor errorMsg = ", th6.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor6});
                    gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 16.0f));
                    setBackground(gradientDrawable);
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF");
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor7);
                    gradientDrawable2.setCornerRadius(UIUtils.dip2Px(getContext(), 8.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kct).setBackground(gradientDrawable2);
                }

                public final View LIZIZ(int i) {
                    if (this.c == null) {
                        this.c = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            return null;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl.v.cap1.ass5", "com_ss_android_ugc_aweme_dylite_assistant_view_caption_AssistantCaptionWithCommendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(activity, c1140570fg4, assistantModel, null);
                    Intrinsics.checkNotNullParameter(activity, "context");
                    Intrinsics.checkNotNullParameter(c1140570fg4, "captionClickListener");
                    Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
                    this.c = new LinkedHashMap();
                }
            };
            this.LJIILL = c05kn;
        } else {
            final C1140570fg4 c1140570fg42 = (C1140570fg4) lazy.getValue();
            c05kn = new C05KN(activity, c1140570fg42, assistantModel) { // from class: X.0fgM
                public Map<Integer, View> c;

                @Override // X.C05KN
                public View getGuideContainer() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kct);
                }

                @Override // X.C05KN
                public View getCloseIcon() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cy4);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getContainerView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGoldIcon() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j5l);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGoldText() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6f);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getGuideText() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i2r);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN
                public View getLuckyBagView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p9_);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v10, types: [int] */
                /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
                @Override // X.C05KN
                public final void LIZ() {
                    String topRightEntranceUrl;
                    Drawable defaultTopRightEntranceDrawable;
                    String strLJ;
                    String strLIZJ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5;
                    String strLIZ;
                    String strLIZIZ;
                    String strLIZJ2;
                    String strLIZIZ2;
                    String strLIZLLL;
                    FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d0269, this);
                    ITopRightEntranceService iTopRightEntranceServiceLIZ = TopRightEntranceServiceDummy.LIZ();
                    String strLIZ2 = null;
                    if (iTopRightEntranceServiceLIZ != null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        topRightEntranceUrl = iTopRightEntranceServiceLIZ.getTopRightEntranceUrl(context);
                    } else {
                        topRightEntranceUrl = null;
                    }
                    ITopRightEntranceService iTopRightEntranceServiceLIZ2 = TopRightEntranceServiceDummy.LIZ();
                    if (iTopRightEntranceServiceLIZ2 != null) {
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        defaultTopRightEntranceDrawable = iTopRightEntranceServiceLIZ2.getDefaultTopRightEntranceDrawable(context2);
                    } else {
                        defaultTopRightEntranceDrawable = null;
                    }
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p9_);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) topRightEntranceUrl);
                    ScaleType scaleType = ScaleType.FIT_XY;
                    lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
                    lightenImageRequestBuilderLoad.LJIJJ = defaultTopRightEntranceDrawable;
                    lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0csZ
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }
                    });
                    C1137920fbn c1137920fbnLJI = getModel().LJI();
                    if (c1137920fbnLJI != null) {
                        strLJ = c1137920fbnLJI.LJ();
                    } else {
                        strLJ = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) strLJ);
                    lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f081874;
                    lightenImageRequestBuilderLoad2.intoImageView((ImageView) LIZIZ(R.id.j5l));
                    lightenImageRequestBuilderLoad2.display();
                    TextView textView = (TextView) LIZIZ(R.id.i2r);
                    C1137920fbn c1137920fbnLJI2 = getModel().LJI();
                    if (c1137920fbnLJI2 != null) {
                        strLIZJ = c1137920fbnLJI2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    textView.setText(strLIZJ);
                    try {
                        C1137920fbn c1137920fbnLJI3 = getModel().LJI();
                        if (c1137920fbnLJI3 == null || (strLIZLLL = c1137920fbnLJI3.LIZLLL()) == null) {
                            strLIZLLL = "#161823";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZLLL);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.v.cap1.ass12", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionView", O.C("guideTextColor errorMsg = ", th.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    }
                    ((TextView) LIZIZ(R.id.i2r)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    TextView textView2 = (TextView) LIZIZ(R.id.j6f);
                    C1137920fbn c1137920fbnLJI4 = getModel().LJI();
                    if (c1137920fbnLJI4 != null) {
                        strLIZ2 = c1137920fbnLJI4.LIZ();
                    }
                    textView2.setText(strLIZ2);
                    try {
                        C1137920fbn c1137920fbnLJI5 = getModel().LJI();
                        if (c1137920fbnLJI5 == null || (strLIZIZ2 = c1137920fbnLJI5.LIZIZ()) == null) {
                            strLIZIZ2 = "#F58900";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dyl.v.cap1.ass12", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionView", O.C("goldAmountColor errorMsg = ", th2.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900");
                    }
                    ((TextView) LIZIZ(R.id.j6f)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                    try {
                        C1140760fgN c1140760fgNLIZLLL = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL == null || (strLIZJ2 = c1140760fgNLIZLLL.LIZJ()) == null) {
                            strLIZJ2 = "#ECF8FF";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.dyl.v.cap1.ass12", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionView", O.C("startColor errorMsg = ", th3.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECF8FF");
                    }
                    try {
                        C1140760fgN c1140760fgNLIZLLL2 = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL2 == null || (strLIZIZ = c1140760fgNLIZLLL2.LIZIZ()) == null) {
                            strLIZIZ = "#F4FFFC";
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.dyl.v.cap1.ass12", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionView", O.C("midColor errorMsg = ", th4.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F4FFFC");
                    }
                    String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "#FFF3F3";
                    try {
                        C1140760fgN c1140760fgNLIZLLL3 = getModel().LIZLLL();
                        if (c1140760fgNLIZLLL3 == null || (strLIZ = c1140760fgNLIZLLL3.LIZ()) == null) {
                            strLIZ = "#FFF3F3";
                        }
                        strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.dyl.v.cap1.ass12", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("AssistantCaptionView", O.C("endColor errorMsg = ", th5.getMessage()));
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5});
                    gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 16.0f));
                    setBackground(gradientDrawable);
                }

                public final View LIZIZ(int i) {
                    if (this.c == null) {
                        this.c = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            return null;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // X.C05KN, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl.v.cap1.ass12", "com_ss_android_ugc_aweme_dylite_assistant_view_caption_AssistantCaptionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(activity, c1140570fg42, assistantModel, null);
                    Intrinsics.checkNotNullParameter(activity, "context");
                    Intrinsics.checkNotNullParameter(c1140570fg42, "captionClickListener");
                    Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
                    this.c = new LinkedHashMap();
                }
            };
            this.LJIILL = c05kn;
        }
        setContentView(c05kn);
        setAnimationStyle(0);
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 175));
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, C1140670fgE.class.getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ(this, view);
        }
        LIZ(this, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
