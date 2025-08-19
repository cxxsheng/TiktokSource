package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C2199608cp;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReserveButton2 extends ConstraintLayout {
    public IUniversalBtnConfig a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final ProcessView e;

    public final IUniversalBtnConfig getConfig() {
        return this.a;
    }

    public final void setTitleTextColor(int i) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public final void setTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(text);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.ReserveButton2", "com_bytedance_android_gamecp_business_gamedetail_view_ReserveButton2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setConfig(IUniversalBtnConfig iUniversalBtnConfig) {
        ProcessView processView;
        this.a = iUniversalBtnConfig;
        if (iUniversalBtnConfig != null) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText(iUniversalBtnConfig.getMainText(getContext()));
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setTextColor(iUniversalBtnConfig.getMainTextColor(getContext()));
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView3);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setText(iUniversalBtnConfig.getSubText(getContext()));
            }
            TextView textView5 = this.d;
            if (textView5 != null) {
                textView5.setTextColor(iUniversalBtnConfig.getSubTextColor(getContext()));
            }
            TextView textView6 = this.d;
            if (textView6 != null) {
                C2199608cp.LIZ(400, textView6);
            }
            if (!TextUtils.isEmpty(iUniversalBtnConfig.getSubText(getContext()))) {
                TextView textView7 = this.d;
                if (textView7 != null) {
                    if (!TextUtils.isEmpty(textView7.getText())) {
                        TextView textView8 = this.d;
                        if (textView8 != null) {
                            textView8.setVisibility(0);
                        }
                    } else {
                        TextView textView9 = this.d;
                        if (textView9 != null) {
                            textView9.setVisibility(8);
                        }
                    }
                }
            } else {
                TextView textView10 = this.d;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 8.0f));
        IUniversalBtnConfig iUniversalBtnConfig2 = this.a;
        if (iUniversalBtnConfig2 != null) {
            gradientDrawable.setColor(iUniversalBtnConfig2.getBackground(getContext()));
        }
        View view = this.b;
        if (view != null) {
            view.setBackground(gradientDrawable);
        }
        IUniversalBtnConfig iUniversalBtnConfig3 = this.a;
        if (iUniversalBtnConfig3 != null && (processView = this.e) != null) {
            processView.setColor(iUniversalBtnConfig3.getMainTextColor(getContext()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReserveButton2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReserveButton2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d1410, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040889, R.attr.__res_0x7f040dd9});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_layout);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.c = textView;
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kx);
        ProcessView processView = (ProcessView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.urp);
        this.e = processView;
        if (textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimension(1, UtilityKotlinExtentionsKt.LIZLLL(15)));
        }
        if (processView != null) {
            processView.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(0, UtilityKotlinExtentionsKt.LIZIZ(2)));
        }
    }
}
