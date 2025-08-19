package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2263108n4 extends FrameLayout {
    public static int f;
    public static boolean g;
    public PoiLoadingMode a;
    public PoiSkinMode b;
    public final DoubleColorBallAnimationView c;
    public final LottieAnimationView d;
    public PoiLoadingShowStyle e;

    public final PoiLoadingMode getPoiLoadingMode() {
        return this.a;
    }

    public final PoiSkinMode getPoiSkinMode() {
        return this.b;
    }

    public final boolean LIZJ() {
        PoiLoadingShowStyle poiLoadingShowStyle = this.e;
        if (poiLoadingShowStyle != PoiLoadingShowStyle.LOCAL_LIFE && poiLoadingShowStyle != PoiLoadingShowStyle.LOCAL_LIFE_WITH_DOUBLE_BALL) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        this.e = PoiLoadingShowStyle.DOUBLE_BALL;
        this.c.setVisibility(0);
        this.d.setVisibility(8);
    }

    public final void LJ() {
        this.e = PoiLoadingShowStyle.LOCAL_LIFE;
        this.c.setVisibility(8);
        this.d.setVisibility(0);
    }

    public final void LJFF() {
        if (this.c.getVisibility() == 0) {
            this.c.LIZIZ();
        }
        if (this.d.getVisibility() == 0) {
            this.d.playAnimation();
        }
    }

    public final void LJI() {
        if (this.c.getVisibility() == 0) {
            this.c.LIZJ();
        }
        if (this.d.getVisibility() == 0) {
            this.d.cancelAnimation();
        }
    }

    public final void setPoiLoadingMode(PoiLoadingMode poiLoadingMode) {
        Intrinsics.checkNotNullParameter(poiLoadingMode, "<set-?>");
        this.a = poiLoadingMode;
    }

    public final void setPoiSkinMode(PoiSkinMode poiSkinMode) {
        Intrinsics.checkNotNullParameter(poiSkinMode, "<set-?>");
        this.b = poiSkinMode;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.LocalLifeLoadingLayout", "com_ss_android_ugc_aweme_poi_ui_LocalLifeLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2263108n4(Context context, PoiLoadingMode poiLoadingMode, PoiSkinMode poiSkinMode) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiLoadingMode, "poiLoadingMode");
        Intrinsics.checkNotNullParameter(poiSkinMode, "poiSkinMode");
        this.a = poiLoadingMode;
        this.b = poiSkinMode;
        this.e = PoiLoadingShowStyle.DOUBLE_BALL;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d297d, this);
        if (!g) {
            f = ABManager.getInstance().getIntValue(true, "local_life_loading_experiment", 31744, 0);
            g = true;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0409d5, R.attr.__res_0x7f0409de});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = C2263308n6.LIZ(typedArrayObtainStyledAttributes.getInt(0, this.a.getMode()));
        this.b = C2263408n7.LIZ(typedArrayObtainStyledAttributes.getInt(1, this.b.getMode()));
        typedArrayObtainStyledAttributes.recycle();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ga__res_0x7f0a2d33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = doubleColorBallAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pzc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = lottieAnimationView;
        int i = f;
        if (i != 1) {
            if (i != 2) {
                LIZLLL();
                return;
            }
            int i2 = C2263208n5.LIZ[this.a.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    LIZLLL();
                    return;
                }
                LIZ(158.0f, 44.0f, "lotti_load_more_loading_light_exp2/", "poi_load_more_animation_light_exp2.json", "lotti_load_more_loading_dark_exp2/", "poi_load_more_animation_dark_exp2.json", -26.0f);
                this.e = PoiLoadingShowStyle.LOCAL_LIFE_WITH_DOUBLE_BALL;
                doubleColorBallAnimationView.setVisibility(0);
                lottieAnimationView.setVisibility(0);
                return;
            }
            LIZ(180.0f, 49.0f, "lotti_full_screen_loading_light_exp2/", "poi_full_screen_animation_light_exp2.json", "lotti_full_screen_loading_dark_exp2/", "poi_full_screen_animation_dark_exp2.json", 0.0f);
            LJ();
            return;
        }
        int i3 = C2263208n5.LIZ[this.a.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                LIZLLL();
                return;
            } else {
                LIZ(138.0f, 53.0f, "lotti_load_more_loading_light_exp1/", "poi_load_more_animation_light_exp1.json", "lotti_load_more_loading_dark_exp1/", "poi_load_more_animation_dark_exp1.json", 0.0f);
                LJ();
                return;
            }
        }
        LIZ(128.0f, 96.5f, "lotti_full_screen_loading_light_exp1/", "poi_full_screen_animation_light_exp1.json", "lotti_full_screen_loading_dark_exp1/", "poi_full_screen_animation_dark_exp1.json", 0.0f);
        LJ();
    }

    public final void LIZ(float f2, float f3, String str, String str2, String str3, String str4, float f4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = (int) UIUtils.dip2Px(getContext(), f2);
            marginLayoutParams.height = (int) UIUtils.dip2Px(getContext(), f3);
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), f4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
        }
        if (TiktokSkinHelper.isNightMode() && this.b != PoiSkinMode.FORCE_WHITE) {
            LottieAnimationView lottieAnimationView = this.d;
            lottieAnimationView.setImageAssetsFolder(str3);
            lottieAnimationView.setAnimation(str4);
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.playAnimation();
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.d;
        lottieAnimationView2.setImageAssetsFolder(str);
        lottieAnimationView2.setAnimation(str2);
        lottieAnimationView2.setRepeatCount(-1);
        lottieAnimationView2.playAnimation();
    }
}
