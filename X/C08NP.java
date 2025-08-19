package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08NP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08NP extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ConstraintLayout d;
    public final View e;
    public SkuViewModel f;

    private final int getAtmosphereColor() {
        QLiveData<Integer> qLiveData;
        Integer value;
        SkuViewModel skuViewModel = this.f;
        if (skuViewModel != null && (qLiveData = skuViewModel.V3) != null && (value = qLiveData.getValue()) != null) {
            if (value.intValue() == 2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9E2DF5");
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52");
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.ECBenefitLabelOptimizeView", "com_bytedance_android_ec_common_impl_sku_view_ECBenefitLabelOptimizeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08NP(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d345f, this, false);
        addView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dpv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        AccessibilityUtil.LJ(this);
    }

    public final void LIZ(PromotionBenefitLabel label, SkuViewModel skuViewModel) {
        Intrinsics.checkNotNullParameter(label, "label");
        String leftText = label.getLeftText();
        if (leftText != null && leftText.length() > 0) {
            this.a.setText(leftText);
            this.a.setVisibility(0);
            this.c.setVisibility(0);
        } else {
            this.a.setVisibility(8);
            this.c.setVisibility(8);
        }
        this.b.setText(label.getRightText());
        this.f = skuViewModel;
        int atmosphereColor = getAtmosphereColor();
        this.a.setTextColor(atmosphereColor);
        this.b.setTextColor(atmosphereColor);
        this.c.setTextColor(atmosphereColor);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(2));
        gradientDrawable.setColor(C349340Dg1.LIZ(0.12f, atmosphereColor));
        this.e.setBackgroundDrawable(gradientDrawable);
    }
}
