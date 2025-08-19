package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05M1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05M1 extends FrameLayout {
    public int a;
    public final Lazy b;
    public DmtTextView c;

    public final int getTargetHeight() {
        return this.a;
    }

    public final void LIZ() {
        getStatusView().reset();
    }

    public final void LIZIZ() {
        getStatusView().showEmpty();
    }

    public final void LIZJ() {
        getStatusView().showError();
    }

    public final void LIZLLL() {
        getStatusView().showLoading();
    }

    private final DmtStatusView getStatusView() {
        return (DmtStatusView) this.b.getValue();
    }

    public final void setTargetHeight(int i) {
        this.a = i;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailLoadingView", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05M1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 267));
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setBackground(ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082025));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        linearLayout.addView(imageView, new FrameLayout.LayoutParams(UnitUtils.dp2px(80.0d), UnitUtils.dp2px(80.0d)));
        DmtTextView dmtTextView = new DmtTextView(linearLayout.getContext());
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(17.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse));
        dmtTextView.setText("暂无回答");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = UnitUtils.dp2px(16.0d);
        layoutParams.bottomMargin = UnitUtils.dp2px(6.0d);
        linearLayout.addView(dmtTextView, layoutParams);
        DmtTextView dmtTextView2 = new DmtTextView(linearLayout.getContext());
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(14.0f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextReverse3));
        dmtTextView2.setText("成为第一个回答问题的人吧");
        linearLayout.addView(dmtTextView2);
        builderCreateDefaultBuilder.setEmptyView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        ImageView imageView2 = new ImageView(linearLayout2.getContext());
        imageView2.setBackground(ContextCompat.getDrawable(imageView2.getContext(), R.drawable.__res_0x7f08348a));
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        linearLayout2.addView(imageView2, new FrameLayout.LayoutParams(UnitUtils.dp2px(80.0d), UnitUtils.dp2px(80.0d)));
        DmtTextView dmtTextView3 = new DmtTextView(linearLayout2.getContext());
        dmtTextView3.getPaint().setFakeBoldText(true);
        dmtTextView3.setGravity(17);
        dmtTextView3.setTextSize(17.0f);
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.TextReverse));
        dmtTextView3.setText(R.string.__res_0x7f11322b);
        linearLayout2.addView(dmtTextView3);
        DmtTextView dmtTextView4 = new DmtTextView(linearLayout2.getContext());
        dmtTextView4.setGravity(17);
        dmtTextView4.setTextSize(14.0f);
        dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView4.getContext(), R.color.TextReverse3));
        dmtTextView4.setText("请重新刷新页面");
        linearLayout2.addView(dmtTextView4);
        DmtTextView dmtTextView5 = new DmtTextView(linearLayout2.getContext());
        dmtTextView5.getPaint().setFakeBoldText(true);
        dmtTextView5.setGravity(17);
        dmtTextView5.setTextSize(15.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(8.0d));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInputReverse));
        dmtTextView5.setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3)), gradientDrawable, null));
        dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView5.getContext(), R.color.TextReverse));
        dmtTextView5.setText("刷新");
        this.c = dmtTextView5;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UnitUtils.dp2px(114.0d), UnitUtils.dp2px(44.0d));
        layoutParams2.topMargin = UnitUtils.dp2px(40.0d);
        linearLayout2.addView(dmtTextView5, layoutParams2);
        builderCreateDefaultBuilder.setErrorView(linearLayout2);
        statusView.setBuilder(builderCreateDefaultBuilder);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        addView(statusView, layoutParams3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.a;
        if (i3 < 0) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        }
    }
}
