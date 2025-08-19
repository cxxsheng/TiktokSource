package X;

import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21351418aL extends AbstractC21351918aQ {
    public final ViewGroup LIZLLL;
    public AwemeSplashInfo.ClickArea LJ;
    public Runnable LJFF;
    public Runnable LJI;
    public final String LJII;

    public final Runnable LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21351418aL(AwemeSplashMask maskView) {
        super(maskView);
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.LIZLLL = maskView;
        this.LJII = "TopViewBreathHandler";
    }

    public final void LIZIZ(C21388618gL c21388618gL, final BDASplashBlingRoundLayout splashButton, final ViewGroup splashBtnRootArea, final View splashBtnContent, Rect touchRect, View.OnTouchListener splashAdButtonTouchDelegate) {
        boolean z;
        Runnable runnable;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        final C21388618gL waveBgView = c21388618gL;
        Intrinsics.checkNotNullParameter(waveBgView, "waveBgView");
        Intrinsics.checkNotNullParameter(splashButton, "splashButton");
        Intrinsics.checkNotNullParameter(splashBtnRootArea, "splashBtnRootArea");
        Intrinsics.checkNotNullParameter(splashBtnContent, "splashBtnContent");
        Intrinsics.checkNotNullParameter(touchRect, "touchRect");
        Intrinsics.checkNotNullParameter(splashAdButtonTouchDelegate, "splashAdButtonTouchDelegate");
        Aweme aweme = this.LIZIZ;
        AwemeSplashInfo.ClickArea clickArea = this.LJ;
        if (aweme == null || CommonAdDataBaseUtils.LJJJJZI(aweme)) {
            return;
        }
        splashButton.setCornerRadius(UIUtils.dip2Px(this.LIZJ, 32.0f));
        final Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null) {
            waveBgView = waveBgView;
            TimonTransmit.android_view_View_post(splashButton, new Runnable() { // from class: X.18aM
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x01fd  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 824
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21351518aM.run():void");
                }
            });
        }
        if (clickArea == null) {
            return;
        }
        if (clickArea.getStyleEdition() > 0) {
            String strLIZIZ = C21375818eH.LIZIZ(aweme);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                String strLIZ = C21375818eH.LIZ(aweme, strLIZIZ);
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                String str = this.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("button, backgroundColor with alpha ");
                sb.append(strLIZ);
                sb.append("origin color ");
                sb.append(strLIZIZ);
                splashAdLogger.d(str, StringBuilderCache.release(sb));
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.ha.top10", "inwavbt", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -7829368;
                }
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.co.mas.ha.top10", "inwavbt", "java/lang/Exception", ProfileManager.VERSION);
                }
                splashButton.setButtonColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
            }
            if (clickArea.getBreathArea() == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                splashButton.setBlingDrawable(this.LIZJ.getResources().getDrawable(R.drawable.__res_0x7f085c76));
                Runnable runnable2 = new Runnable() { // from class: X.0WnX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final BDASplashBlingRoundLayout bDASplashBlingRoundLayout = splashButton;
                        Drawable drawable = bDASplashBlingRoundLayout.j;
                        if (drawable != null && bDASplashBlingRoundLayout.getWidth() > 0 && drawable.getBounds().width() > 0) {
                            Animator animator = bDASplashBlingRoundLayout.g;
                            if ((animator != null && animator.isStarted()) || bDASplashBlingRoundLayout.h) {
                                return;
                            }
                            bDASplashBlingRoundLayout.h = true;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-drawable.getBounds().width(), bDASplashBlingRoundLayout.getWidth());
                            valueAnimatorOfFloat.setDuration(1600L);
                            valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(bDASplashBlingRoundLayout, 126));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0WnW
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    bDASplashBlingRoundLayout.setCurrentBlingTranslation(Float.NaN);
                                }
                            });
                            bDASplashBlingRoundLayout.g = valueAnimatorOfFloat;
                            valueAnimatorOfFloat.start();
                        }
                    }
                };
                this.LJFF = runnable2;
                TimonTransmit.android_view_View_postDelayed(this.LIZLLL, runnable2, 400L);
            }
            final AwemeSplashInfo.ClickArea clickArea2 = this.LJ;
            if (clickArea2 != null && clickArea2.getBreathArea() != null) {
                final C21388618gL c21388618gL2 = waveBgView;
                runnable = new Runnable() { // from class: X.18aN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float left;
                        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
                        AwemeSplashInfo.ClickArea.ClickExtraSize breathArea = clickArea2.getBreathArea();
                        Context context = this.LIZJ;
                        float top = 0.0f;
                        if (breathArea != null) {
                            left = breathArea.getLeft();
                        } else {
                            left = 0.0f;
                        }
                        final int iDip2Px = (int) UIUtils.dip2Px(context, left);
                        Context context2 = this.LIZJ;
                        if (breathArea != null) {
                            top = breathArea.getTop();
                        }
                        final int iDip2Px2 = (int) UIUtils.dip2Px(context2, top);
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickArea2.getBgColor());
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.com1.spl.co.mas.ha.TopViewBreathHandler$getWaveAction$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3FFFFFFF");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                        final C21388618gL c21388618gL3 = c21388618gL2;
                        final View view = splashButton;
                        final C21351418aL c21351418aL = this;
                        TimonTransmit.android_view_View_post(c21388618gL3, new Runnable() { // from class: X.0lUJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final View view2 = view;
                                if (view2 != null) {
                                    final C21351418aL c21351418aL2 = c21351418aL;
                                    final C21388618gL c21388618gL4 = c21388618gL3;
                                    final int i = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
                                    final int i2 = iDip2Px;
                                    final int i3 = iDip2Px2;
                                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0lUH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                Rect rect = new Rect();
                                                int x = (int) view2.getX();
                                                int y = (int) view2.getY();
                                                rect.left = x;
                                                rect.top = y;
                                                rect.right = x + view2.getWidth();
                                                rect.bottom = y + view2.getHeight();
                                                SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                                                String str2 = c21351418aL2.LJII;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("button, getWaveAction startWave width ");
                                                sb2.append(view2.getWidth());
                                                splashAdLogger2.d(str2, StringBuilderCache.release(sb2));
                                                C21388618gL c21388618gL5 = c21388618gL4;
                                                int i4 = i;
                                                c21388618gL5.LIZJ(i4, Color.alpha(i4), i2, i3, rect);
                                            } catch (Exception e4) {
                                                CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.com1.spl.co.mas.ha.TopViewBreathHandler$getWaveAction$1$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                };
            } else {
                runnable = null;
            }
            this.LJI = runnable;
            if (runnable != null) {
                TimonTransmit.android_view_View_postDelayed(this.LIZLLL, runnable, 400L);
            }
            String borderColor = clickArea.getBorderColor();
            float borderWidth = clickArea.getBorderWidth();
            if (!TextUtils.isEmpty(borderColor) && borderWidth != 0.0f) {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(borderColor);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.com1.spl.co.mas.ha.top10", "inwavbt", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -7829368;
                }
                splashButton.LIZJ(UIUtils.dip2Px(this.LIZJ, borderWidth), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
            C21375818eH.LIZJ(splashBtnRootArea, aweme);
        }
        if (CommonAdDataBaseUtils.LJJZZIII(aweme)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(splashBtnRootArea, splashAdButtonTouchDelegate);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZLLL, splashAdButtonTouchDelegate);
        }
    }
}
