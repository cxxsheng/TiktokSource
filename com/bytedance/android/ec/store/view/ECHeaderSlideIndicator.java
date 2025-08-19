package com.bytedance.android.ec.store.view;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECHeaderSlideIndicator extends LinearLayout {
    public final View a;
    public final ECLottieAnimationView b;
    public final TextView c;
    public final LinearLayout d;
    public final View e;

    public final ECLottieAnimationView getArrow() {
        return this.b;
    }

    public final TextView getTextView() {
        return this.c;
    }

    public final void LIZ() {
        this.a.setBackgroundColor(-2130706433);
        this.c.setTextColor(-1073741825);
        ECLottieAnimationView eCLottieAnimationView = this.b;
        eCLottieAnimationView.setAnimation("ec_store_lottie_slide_down_arrow_light.json");
        eCLottieAnimationView.setRepeatCount(-1);
        eCLottieAnimationView.playAnimation();
        this.e.setBackgroundColor(-2130706433);
    }

    public final void setText(int i) {
        TextView textView = this.c;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PluginResourcesKt.pluginContext(context, true).getString(i));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECHeaderSlideIndicator", "com_bytedance_android_ec_store_view_ECHeaderSlideIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHeaderSlideIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(17);
        View view = new View(context);
        view.setBackgroundColor(-2130706433);
        Float fValueOf = Float.valueOf(0.5f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, C357840Dtj.LIZIZ(fValueOf));
        layoutParams.weight = 1.0f;
        layoutParams.rightMargin = C357840Dtj.LIZIZ(8);
        addView(view, layoutParams);
        this.a = view;
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C357840Dtj.LIZIZ(24));
        linearLayout.setGravity(17);
        addView(linearLayout, layoutParams2);
        this.d = linearLayout;
        TextView textView = new TextView(context);
        textView.setIncludeFontPadding(false);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-1073741825);
        textView.setText(PluginResourcesKt.pluginContext(context, true).getString(R.string.__res_0x7f112951));
        linearLayout.addView(textView);
        this.c = textView;
        ECLottieAnimationView eCLottieAnimationView = new ECLottieAnimationView(context);
        eCLottieAnimationView.setAnimation("ec_store_lottie_slide_down_arrow_light.json");
        eCLottieAnimationView.setRepeatCount(-1);
        eCLottieAnimationView.playAnimation();
        linearLayout.addView(eCLottieAnimationView, new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(18), C357840Dtj.LIZIZ(18)));
        this.b = eCLottieAnimationView;
        View view2 = new View(context);
        view2.setBackgroundColor(-2130706433);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, C357840Dtj.LIZIZ(fValueOf));
        layoutParams3.weight = 1.0f;
        layoutParams3.leftMargin = C357840Dtj.LIZIZ(8);
        addView(view2, layoutParams3);
        this.e = view2;
    }
}
