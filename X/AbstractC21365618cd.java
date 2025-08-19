package X;

import Y.ARunnableS175S0200000_44;
import Y.ARunnableS93S0300000_44;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime$start$4;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21365618cd extends C21366018ch implements InterfaceC21372218dh {
    public int d;
    public final LinearLayout e;
    public final C2139708Js f;
    public InterfaceC21363318cG g;
    public final Map<String, View> h;
    public C049Y i;

    public abstract void LJIIJJI();

    public void LJIILJJIL(GoodsDisplayTransitAnime$start$4.AnonymousClass2 gifListener) {
        Intrinsics.checkNotNullParameter(gifListener, "gifListener");
    }

    public void LJIILL() {
    }

    public final LinearLayout getBottomRootView() {
        return this.e;
    }

    public int getMiddleHeight() {
        return this.d;
    }

    public final C049Y getShadowView() {
        return this.i;
    }

    public Map<String, View> getShopStyleViewMap() {
        return this.h;
    }

    public final Map<String, View> getStyleViewMap() {
        return this.h;
    }

    public final void LJIIL() {
        setClipChildren(false);
        int iLIZLLL = C0X7D.LIZLLL(288, this);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C049Y c049y = new C049Y(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iLIZLLL);
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c049y, layoutParams);
        TimonTransmit.android_view_View_post(c049y, new ARunnableS175S0200000_44(c049y, this, 32));
        addView(c049y);
        this.i = c049y;
        LinearLayout linearLayout = this.e;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, iLIZLLL);
        linearLayout.setPadding(0, C0X7D.LIZLLL(53, linearLayout), 0, 0);
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        linearLayout.setClipChildren(false);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        addView(this.e);
    }

    public void setMiddleHeight(int i) {
        this.d = i;
    }

    public final void setShadowView(C049Y c049y) {
        this.i = c049y;
    }

    @Override // X.C21366018ch, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC21363318cG interfaceC21363318cG;
        if (motionEvent != null && (interfaceC21363318cG = this.g) != null) {
            interfaceC21363318cG.onTouchEvent(motionEvent);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.but.BaseSplashShopButtonContainerView", "com_ss_android_ad_splash_goods_button_BaseSplashShopButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        if (slideOverInfo.LIZ) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("refer", "slide");
            HashMap<String, Object> map2 = new HashMap<>();
            SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
            if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                map2.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
            } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                map2.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
            }
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map, map2, 0);
                return;
            }
            return;
        }
        AbstractC21360818br mEventCallBack2 = getMEventCallBack();
        if (mEventCallBack2 == null) {
            return;
        }
        mEventCallBack2.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), null, null);
    }

    public final void LJIIJ(C21364118cO slideArea) {
        Intrinsics.checkNotNullParameter(slideArea, "slideArea");
        C2139708Js c2139708Js = this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2139708Js, new FrameLayout.LayoutParams(-2, -2));
        c2139708Js.getClass();
        c2139708Js.setOrientation(1);
        c2139708Js.setGravity(1);
        float translationDistance = c2139708Js.a.getTranslationDistance();
        C2145508Ly c2145508Ly = c2139708Js.a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C0X7D.LIZLLL(16, c2139708Js), C0X7D.LIZLLL(18, c2139708Js));
        layoutParams.topMargin = (int) translationDistance;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2145508Ly, layoutParams);
        c2139708Js.addView(c2139708Js.a);
        C2139808Jt c2139808Jt = c2139708Js.b;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, C0X7D.LIZLLL(12, c2139708Js), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2139808Jt, layoutParams2);
        c2139708Js.addView(c2139708Js.b);
        c2139708Js.a.getAnimator().start();
        C2139808Jt c2139808Jt2 = c2139708Js.b;
        String content = slideArea.LIZ;
        c2139808Jt2.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        c2139808Jt2.LIZIZ(new Rect(C0X7D.LIZLLL(16, c2139808Jt2), C0X7D.LIZLLL(8, c2139808Jt2), C0X7D.LIZLLL(16, c2139808Jt2), C0X7D.LIZLLL(8, c2139808Jt2)));
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000");
        c2139808Jt2.setBackground((Drawable) null);
        c2139808Jt2.a.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        c2139808Jt2.invalidate();
        c2139808Jt2.f = true;
        TextView textView = new TextView(c2139808Jt2.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTextColor(-1);
        textView.setText(content);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setShadowLayer(0.0f, 0.0f, C0X7D.LIZIZ(2.0f, textView), 1073741824);
        c2139808Jt2.addView(textView);
        Context context = c2139708Js.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context, new C21369718dI(slideArea.LJ, slideArea.LJFF, slideArea.LIZIZ, slideArea.LIZJ, slideArea.LIZLLL, slideArea.LJI));
        this.g = interfaceC21363318cGLIZ;
        if (interfaceC21363318cGLIZ != null) {
            interfaceC21363318cGLIZ.LJ(this);
        }
        this.e.addView(c2139708Js);
        this.h.put("slide_view", c2139708Js);
    }

    public static void LJIILIIL(AbstractC21365618cd abstractC21365618cd, View targetView) {
        abstractC21365618cd.getClass();
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (targetView.getParent() != null) {
            TimonTransmit.android_view_View_post(targetView, new ARunnableS93S0300000_44(targetView, null, abstractC21365618cd, 6));
        }
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "button");
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(f, f2), map, null, 0);
        }
    }

    public AbstractC21365618cd(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.e = new LinearLayout(context);
        this.f = new C2139708Js(context);
        this.h = new LinkedHashMap();
    }
}
