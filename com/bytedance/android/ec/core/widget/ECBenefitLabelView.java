package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import X.C623020OOz;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ColorPattern;
import com.bytedance.android.ec.model.DivLinePattern;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.TextPattern;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBenefitLabelView extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public final TextView a;
    public final TextView b;
    public final LinearLayout c;
    public final ECNetImageView d;
    public final VerticalDashLineView e;
    public final View f;
    public int g;
    public final int h;
    public final int i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECBenefitLabelView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECBenefitLabelView", "com_bytedance_android_ec_core_widget_ECBenefitLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextStyle(PromotionBenefitLabel label) {
        TextPattern textPattern;
        Intrinsics.checkNotNullParameter(label, "label");
        if (label.getTextStyle() == this.g || (textPattern = label.getTextPattern()) == null) {
            return;
        }
        this.g = label.getTextStyle();
        getLayoutParams().height = DimensUtilKt.getDp(Integer.valueOf(textPattern.getHeight()));
        this.a.setTextSize(0, DimensUtilKt.getDp(Integer.valueOf(textPattern.getTextSize())));
        this.b.setTextSize(0, DimensUtilKt.getDp(Integer.valueOf(textPattern.getTextSize())));
        int dp = DimensUtilKt.getDp(Integer.valueOf(textPattern.getInnerPadding()));
        this.a.setPadding(dp, 0, dp, 0);
        this.c.setPadding(dp, 0, dp, 0);
    }

    public final void setColorStyle(PromotionBenefitLabel label) {
        ColorPattern colorPattern;
        Intrinsics.checkNotNullParameter(label, "label");
        if (label.getColorStyle() == this.h || (colorPattern = label.getColorPattern()) == null) {
            return;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String leftTextColor = colorPattern.getLeftTextColor();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(leftTextColor);
        if (numLIZIZ != null) {
            this.a.setTextColor(numLIZIZ.intValue());
        }
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(colorPattern.getLeftBgColor());
        if (numLIZIZ2 != null) {
            int iIntValue = numLIZIZ2.intValue();
            TextView textView = this.a;
            float dp = DimensUtilKt.getDp(2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iIntValue);
            gradientDrawable.setCornerRadii(new float[]{dp, dp, 0.0f, 0.0f, 0.0f, 0.0f, dp, dp});
            textView.setBackgroundDrawable(gradientDrawable);
        } else {
            this.a.setBackgroundDrawable(null);
        }
        Integer numLIZIZ3 = ECColorUtils.LIZIZ(colorPattern.getRightTextColor());
        if (numLIZIZ3 != null) {
            this.b.setTextColor(numLIZIZ3.intValue());
        }
        Integer numLIZIZ4 = ECColorUtils.LIZIZ(colorPattern.getRightBgColor());
        if (numLIZIZ4 != null) {
            int iIntValue2 = numLIZIZ4.intValue();
            LinearLayout linearLayout = this.c;
            float dp2 = DimensUtilKt.getDp(2);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iIntValue2);
            gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, dp2, dp2, dp2, dp2, 0.0f, 0.0f});
            linearLayout.setBackgroundDrawable(gradientDrawable2);
        } else {
            this.c.setBackgroundDrawable(null);
        }
        Integer numLIZIZ5 = ECColorUtils.LIZIZ(colorPattern.getBorderColor());
        if (numLIZIZ5 != null) {
            int iIntValue3 = numLIZIZ5.intValue();
            View view = this.f;
            float dp3 = DimensUtilKt.getDp(2);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setStroke(2, iIntValue3);
            gradientDrawable3.setCornerRadius(dp3);
            view.setBackgroundDrawable(gradientDrawable3);
            return;
        }
        this.f.setBackgroundDrawable(null);
    }

    public final void setDivLineStyle(PromotionBenefitLabel label) {
        DivLinePattern divLinePattern;
        boolean z;
        float dp;
        Intrinsics.checkNotNullParameter(label, "label");
        if (label.getDivLineStyle() == this.i || (divLinePattern = label.getDivLinePattern()) == null) {
            return;
        }
        int i = 0;
        if (divLinePattern.getStyle() == 1) {
            z = true;
        } else {
            z = false;
        }
        VerticalDashLineView verticalDashLineView = this.e;
        float dp2 = 0.0f;
        if (z) {
            dp = DimensUtilKt.getDp(2);
            dp2 = DimensUtilKt.getDp(2);
        } else {
            dp = 0.0f;
        }
        verticalDashLineView.LIZ(dp, dp2, (DimensUtilKt.getDp(2) / 2) + 2.0f);
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String divLineColor = divLinePattern.getDivLineColor();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(divLineColor);
        if (numLIZIZ != null) {
            this.e.setDashLineColor(numLIZIZ.intValue());
        }
        TextPattern textPattern = label.getTextPattern();
        if (textPattern != null && divLinePattern.getDivLineHeight() == textPattern.getHeight()) {
            i = 4;
        }
        this.e.getLayoutParams().height = DimensUtilKt.getDp(Integer.valueOf(divLinePattern.getDivLineHeight())) - i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECBenefitLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(PromotionBenefitLabel label, StringBuilder sb) {
        Intrinsics.checkNotNullParameter(label, "label");
        C623020OOz.LIZ(label);
        if (label.getTextPattern() != null && label.getColorPattern() != null && label.getDivLinePattern() != null) {
            String leftText = label.getLeftText();
            if (leftText != null && leftText.length() > 0) {
                this.a.setText(leftText);
                if (sb != null) {
                    sb.append(leftText);
                }
                this.a.setVisibility(0);
                this.e.setVisibility(0);
            } else {
                this.a.setVisibility(8);
                this.e.setVisibility(8);
            }
            this.b.setText(label.getRightText());
            if (sb != null) {
                sb.append(label.getRightText());
            }
            ECUrlModel rightIcon = label.getRightIcon();
            if (rightIcon != null) {
                ECFrescoHelper.bindImage(this.d, rightIcon);
                this.d.getLayoutParams().width = DimensUtilKt.getDp(Integer.valueOf(rightIcon.getWidth()));
                this.d.getLayoutParams().height = DimensUtilKt.getDp(Integer.valueOf(rightIcon.getHeight()));
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
            setTextStyle(label);
            setColorStyle(label);
            setDivLineStyle(label);
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECBenefitLabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = -1;
        this.h = -1;
        this.i = -1;
        View view = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d345e, this, false);
        addView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_4_res_0x7f0a268d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ksf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ECNetImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (VerticalDashLineView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        AccessibilityUtil.LJ(this);
    }
}
