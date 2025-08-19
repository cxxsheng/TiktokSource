package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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

/* renamed from: X.05Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1379405Lh extends FrameLayout {
    public int a;
    public final Lazy b;
    public final DmtTextView c;
    public DmtTextView d;

    public final int getTargetHeight() {
        return this.a;
    }

    public final DmtStatusView getStatusView() {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailLoadingView", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379405Lh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 260));
        DmtStatusView statusView = getStatusView();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(14.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        dmtTextView.setText(R.string.__res_0x7f11226e);
        this.c = dmtTextView;
        builderCreateDefaultBuilder.setEmptyView(dmtTextView);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        DmtTextView dmtTextView2 = new DmtTextView(linearLayout.getContext());
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(15.0f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060198));
        dmtTextView2.setText(R.string.__res_0x7f1107b8);
        linearLayout.addView(dmtTextView2);
        DmtTextView dmtTextView3 = new DmtTextView(linearLayout.getContext());
        dmtTextView3.getPaint().setFakeBoldText(true);
        dmtTextView3.setGravity(17);
        dmtTextView3.setTextSize(15.0f);
        dmtTextView3.setTypeface(Typeface.DEFAULT_BOLD);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(8.0d));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInputReverse));
        dmtTextView3.setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3)), gradientDrawable, null));
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060198));
        dmtTextView3.setText(R.string.__res_0x7f117687);
        this.d = dmtTextView3;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UnitUtils.dp2px(114.0d), UnitUtils.dp2px(44.0d));
        layoutParams.topMargin = UnitUtils.dp2px(16.0d);
        linearLayout.addView(dmtTextView3, layoutParams);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        statusView.setBuilder(builderCreateDefaultBuilder);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        addView(statusView, layoutParams2);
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
