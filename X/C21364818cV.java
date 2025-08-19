package X;

import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.core.ui.compliance.slide.SplashAdLeftSlideView;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364818cV extends C21366418cl implements InterfaceC21372218dh {
    public InterfaceC21363318cG d;
    public C847650X6y e;
    public C1681306bQ f;
    public int g;
    public C21351818aP h;

    private final View getClickAnchorView() {
        C18ZB c18zb;
        ViewParent viewParent = this.f;
        if (!(viewParent instanceof C18ZB) || (c18zb = (C18ZB) viewParent) == null) {
            return null;
        }
        return c18zb.getAnchorView();
    }

    public final View getSplashSlideUpArrowView() {
        C1681306bQ c1681306bQ = this.f;
        if (!(c1681306bQ instanceof C1681306bQ) || c1681306bQ == null) {
            return null;
        }
        return c1681306bQ.getMSlideTips();
    }

    public final View getSplashSlideUpButton() {
        C1681306bQ c1681306bQ = this.f;
        if (!(c1681306bQ instanceof C1681306bQ) || c1681306bQ == null) {
            return null;
        }
        return c1681306bQ.getMAdButton();
    }

    public final boolean LJIIL() {
        C21351818aP c21351818aP;
        if (this.e != null || ((c21351818aP = this.h) != null && c21351818aP.LJIILJJIL && c21351818aP.LJIIIZ == 3)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "slide");
        HashMap<String, Object> map2 = new HashMap<>();
        if (slideOverInfo.LIZ) {
            if (LJIIL()) {
                map.put("refer", "splash");
                map2.put("button_type", "slip");
                map2.put("trigger_method", "hand_slide_up");
            } else {
                int i = this.g;
                if (i == 4) {
                    map2.put("trigger_method", "slide");
                } else if (i == 3) {
                    map2.put("trigger_method", "slide_up");
                }
                SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
                if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                    map2.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
                } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                    map2.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
                }
            }
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map, map2, this.g);
            }
        } else {
            AbstractC21360818br mEventCallBack2 = getMEventCallBack();
            if (mEventCallBack2 != null) {
                mEventCallBack2.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), null, null);
            }
        }
        if (this.g == 3) {
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
            int i2 = (int) (slideOverInfo.LIZLLL - slideOverInfo.LIZIZ);
            int i3 = (int) (slideOverInfo.LJ - slideOverInfo.LIZJ);
            boolean z = slideOverInfo.LIZ;
            splashMonitorEventManagerLIZ.getClass();
            SplashMonitorEventManager.LJFF(i2, i3, 2, z);
        }
    }

    public final void LJIIJ(C21364718cU slideOnlyInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(slideOnlyInfo, "slideOnlyInfo");
        C847650X6y c847650X6y = new C847650X6y(getContext());
        String strLIZ = C21346118Yu.LIZ(slideOnlyInfo.LIZLLL);
        if (strLIZ != null && strLIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = new View(c847650X6y.getContext());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c847650X6y.getResources(), R.color.__res_0x7f061a93), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c847650X6y.getResources(), R.color.__res_0x7f061a94)});
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            view.setBackground(gradientDrawable);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) C2198208cb.LIZIZ(c847650X6y.getContext(), 300.0f));
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            c847650X6y.addView(view);
            TextView textView = new TextView(c847650X6y.getContext());
            c847650X6y.b = textView;
            textView.setId(R.id.ytq);
            SceneContextHookUtil.setViewInvokePoint(textView, "com.ss.android.ad.splash.core.ui.compliance.slide.SlideOnlyView.addButtonText()");
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(14);
            layoutParams2.addRule(12);
            layoutParams2.setMargins(0, 0, 0, (int) C2198208cb.LIZIZ(c847650X6y.getContext(), 120));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c847650X6y.b, layoutParams2);
            c847650X6y.b.setGravity(17);
            c847650X6y.b.setTextSize(1, 14.0f);
            c847650X6y.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ccffffff"));
            c847650X6y.addView(c847650X6y.b);
            TextView textView2 = new TextView(c847650X6y.getContext());
            c847650X6y.a = textView2;
            textView2.setId(R.id.ytp);
            SceneContextHookUtil.setViewInvokePoint(textView2, "com.ss.android.ad.splash.core.ui.compliance.slide.SlideOnlyView.addButtonText()");
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(14);
            layoutParams3.setMargins(0, 0, 0, (int) C2198208cb.LIZIZ(c847650X6y.getContext(), 2.0f));
            layoutParams3.addRule(2, R.id.ytq);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c847650X6y.a, layoutParams3);
            c847650X6y.a.setGravity(17);
            c847650X6y.a.setTextSize(1, 20.0f);
            c847650X6y.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
            c847650X6y.addView(c847650X6y.a);
            C21348218Zp c21348218Zp = new C21348218Zp(c847650X6y.getContext());
            ImageView imageViewLIZ = c21348218Zp.LIZ(null);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) C2198208cb.LIZIZ(c847650X6y.getContext(), 150.0f), (int) C2198208cb.LIZIZ(c847650X6y.getContext(), 150.0f));
            layoutParams4.addRule(14);
            layoutParams4.addRule(2, R.id.ytp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams4);
            C847650X6y.LIZ(c21348218Zp, strLIZ);
            c847650X6y.addView(imageViewLIZ);
        }
        String str = slideOnlyInfo.LIZ;
        String str2 = slideOnlyInfo.LIZIZ;
        int i = slideOnlyInfo.LIZJ;
        if (i > 0) {
            c847650X6y.c = C2198208cb.LIZIZ(c847650X6y.getContext(), i);
        }
        TextView textView3 = c847650X6y.b;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        TextView textView4 = c847650X6y.a;
        if (textView4 != null) {
            textView4.setText(str);
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams5.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c847650X6y, layoutParams5);
        c847650X6y.setSlideCallback(this);
        addView(c847650X6y);
        this.e = c847650X6y;
    }

    @Override // X.C21366418cl, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        if (motionEvent != null) {
            InterfaceC21363318cG interfaceC21363318cG = this.d;
            if (interfaceC21363318cG != null) {
                zOnTouchEvent = interfaceC21363318cG.onTouchEvent(motionEvent);
            } else {
                C847650X6y c847650X6y = this.e;
                if (c847650X6y != null) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 3) {
                                InterfaceC21372218dh interfaceC21372218dh = c847650X6y.d;
                                if (interfaceC21372218dh != null) {
                                    interfaceC21372218dh.LIZLLL(new C21365118cY(false, c847650X6y.e, c847650X6y.f, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, 0.0f));
                                }
                                c847650X6y.e = 0.0f;
                                c847650X6y.f = 0.0f;
                            }
                        } else {
                            float x = motionEvent.getX() - c847650X6y.e;
                            float y = motionEvent.getY() - c847650X6y.f;
                            if (y < 0.0f) {
                                zOnTouchEvent = true;
                            }
                            float fSqrt = (float) Math.sqrt(Math.pow(x, 2.0d) + Math.pow(y, 2.0d));
                            if (zOnTouchEvent && fSqrt > c847650X6y.c) {
                                InterfaceC21372218dh interfaceC21372218dh2 = c847650X6y.d;
                                if (interfaceC21372218dh2 != null) {
                                    interfaceC21372218dh2.LIZLLL(new C21365118cY(true, c847650X6y.e, c847650X6y.f, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, C2198208cb.LIZLLL(fSqrt, c847650X6y.getContext())));
                                }
                            } else {
                                InterfaceC21372218dh interfaceC21372218dh3 = c847650X6y.d;
                                if (interfaceC21372218dh3 != null) {
                                    interfaceC21372218dh3.LIZLLL(new C21365118cY(false, c847650X6y.e, c847650X6y.f, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, C2198208cb.LIZLLL(fSqrt, c847650X6y.getContext())));
                                }
                            }
                            c847650X6y.e = 0.0f;
                            c847650X6y.f = 0.0f;
                        }
                    } else {
                        c847650X6y.e = motionEvent.getX();
                        c847650X6y.f = motionEvent.getY();
                    }
                    zOnTouchEvent = true;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.unit.v.SlideContainerView", "com_ss_android_ad_splash_unit_view_SlideContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21364818cV(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        if (LJIIL()) {
            map.put("refer", "splash");
        }
        HashMap<String, Object> map2 = new HashMap<>();
        if (LJIIL()) {
            map2.put("button_type", "click");
        }
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(f, f2), map, map2, 0);
        }
    }

    public final void LJIIJJI(C21364118cO slideAreaData, C21351818aP c21351818aP, boolean z) {
        int i;
        NormalAdButton normalAdButton;
        View mAdButton;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(slideAreaData, "slideAreaData");
        this.h = c21351818aP;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context, new C21369718dI(slideAreaData.LJ, slideAreaData.LJFF, slideAreaData.LIZIZ, slideAreaData.LIZJ, slideAreaData.LIZLLL, slideAreaData.LJI));
        if (interfaceC21363318cGLIZ != null) {
            interfaceC21363318cGLIZ.LJ(this);
        } else {
            interfaceC21363318cGLIZ = null;
        }
        this.d = interfaceC21363318cGLIZ;
        if (slideAreaData.LJ == 1) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            SplashAdLeftSlideView splashAdLeftSlideView = new SplashAdLeftSlideView(context2);
            splashAdLeftSlideView.LIZ(slideAreaData);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(11);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(splashAdLeftSlideView, layoutParams);
            addView(splashAdLeftSlideView);
            InterfaceC21363318cG interfaceC21363318cG = this.d;
            if (interfaceC21363318cG != null) {
                interfaceC21363318cG.LIZIZ(new ALambdaS851S0100000_20(splashAdLeftSlideView, 252));
            }
            i = 4;
        } else {
            i = 3;
            if (c21351818aP != null) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                C1681306bQ c1681306bQ = new C1681306bQ(context3);
                c1681306bQ.setOrientation(1);
                Context context4 = c1681306bQ.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                C08M4 c08m4 = new C08M4(context4);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C0X7D.LIZLLL(48, c08m4), C0X7D.LIZLLL(32, c08m4));
                layoutParams2.gravity = 1;
                layoutParams2.bottomMargin = C0X7D.LIZLLL(12, c08m4);
                c08m4.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08m4, layoutParams2);
                c1681306bQ.addView(c08m4);
                c1681306bQ.b = c08m4;
                int i2 = c21351818aP.LJIIIZ;
                if (i2 != 3) {
                    if (i2 != 5) {
                        Context context5 = c1681306bQ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "context");
                        normalAdButton = new NormalAdButton(context5);
                    } else {
                        final Context context6 = c1681306bQ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "context");
                        normalAdButton = new NormalAdButton(context6) { // from class: X.0X6j
                            @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                            public final void LJ(C21351818aP clickArea) {
                                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                            }

                            @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                            public int getHorizontalSpace() {
                                return C0X7D.LIZLLL(64, this);
                            }

                            @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                            public int getVerticalSpace() {
                                return C0X7D.LIZLLL(10, this);
                            }

                            {
                                Intrinsics.checkNotNullParameter(context6, "context");
                                new LinkedHashMap();
                                super(context6);
                            }

                            @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.SplashDoubleTextButton", "com_ss_android_ad_splash_core_ui_compliance_slide_SplashDoubleTextButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                            public final void LJI(C21351818aP clickArea) {
                                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                                LinearLayout linearLayout = new LinearLayout(getContext());
                                linearLayout.setOrientation(1);
                                linearLayout.setGravity(17);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
                                TextView titleTv = getTitleTv();
                                titleTv.setText(clickArea.LIZ());
                                titleTv.setMaxLines(1);
                                titleTv.setTypeface(Typeface.DEFAULT_BOLD);
                                titleTv.setTextColor(-1);
                                getTitleTv().setTextSize(1, 18.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleTv, new LinearLayout.LayoutParams(-2, -2));
                                linearLayout.addView(titleTv);
                                TextView textView = new TextView(getContext());
                                textView.setText(clickArea.LJIILL);
                                textView.setMaxLines(1);
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setAlpha(0.5f);
                                textView.setTextColor(-1);
                                textView.setTextSize(1, 14.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
                                linearLayout.addView(textView);
                                addView(linearLayout);
                            }
                        };
                    }
                } else {
                    final Context context7 = c1681306bQ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "context");
                    normalAdButton = new NormalAdButton(context7) { // from class: X.0X6f
                        @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                        public final void LJ(C21351818aP clickArea) {
                            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                        }

                        {
                            Intrinsics.checkNotNullParameter(context7, "context");
                            new LinkedHashMap();
                            super(context7);
                        }

                        @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                        public final void LJI(C21351818aP clickArea) {
                            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                            super.LJI(clickArea);
                            getTitleTv().setTextSize(1, 17.0f);
                        }

                        @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.SlideTipsAdButton", "com_ss_android_ad_splash_core_ui_compliance_slide_SlideTipsAdButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                }
                C0X7D.LIZ(normalAdButton, c21351818aP.LIZ());
                normalAdButton.LIZIZ(c21351818aP);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 17;
                c1681306bQ.addView(normalAdButton, layoutParams3);
                c1681306bQ.a = normalAdButton;
                c1681306bQ.setId(R.id.yss);
                SceneContextHookUtil.setViewInvokePoint(c1681306bQ, "com.ss.android.ad.splash.unit.view.SlideContainerView.attachSlideButtonView()");
                C0X7D.LJFF(C0X7D.LJIIJJI(z, this, c1681306bQ), getClickAnchorView());
                ViewGroup.LayoutParams layoutParams4 = c1681306bQ.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null && c21351818aP.LJIILIIL > 0.0f) {
                    String str = ScreenUtils.LIZ;
                    marginLayoutParams.bottomMargin = (int) (ScreenUtils.LIZIZ(c1681306bQ.getContext(), true) * c21351818aP.LJIILIIL);
                }
                if (c21351818aP.LJIILJJIL && (mAdButton = c1681306bQ.getMAdButton()) != null) {
                    TimonTransmit.android_view_View_post(mAdButton, new ARunnableS175S0200000_44(mAdButton, this, 17));
                }
                this.f = c1681306bQ;
            }
        }
        this.g = i;
    }
}
