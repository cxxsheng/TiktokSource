package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.edit.fragment.view.ProfileMultiLineTextView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04E1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04E1 extends FrameLayout {
    public final FrameLayout a;
    public final ProgressBar b;
    public final DuxTextView c;
    public final LottieAnimationView d;
    public final LinearLayout e;
    public final DuxImageView f;
    public final ProfileMultiLineTextView g;

    public final LinearLayout getCompleteHintTextContainer() {
        return this.e;
    }

    public final ProfileMultiLineTextView getCompleteHintTextView() {
        return this.g;
    }

    public final LottieAnimationView getCompletedAnimView() {
        return this.d;
    }

    public final DuxTextView getHintTextView() {
        return this.c;
    }

    public final DuxImageView getIconImageView() {
        return this.f;
    }

    public final FrameLayout getProgressContainer() {
        return this.a;
    }

    public final ProgressBar getProgressView() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.v.ProfileEditProgressView", "com_ss_android_ugc_aweme_profile_edit_fragment_view_ProfileEditProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04E1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        frameLayout.setVisibility(8);
        addView(frameLayout);
        this.a = frameLayout;
        ProgressBar progressBar = new ProgressBar(getRootView().getContext(), null, R.style.Widget_AppCompat_ProgressBar_Horizontal);
        float f = 83;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f2 = 8;
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.topMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, layoutParams);
        progressBar.setMax(100);
        progressBar.setProgressDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084eca));
        frameLayout.addView(progressBar);
        this.b = progressBar;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
        duxTextView.setGravity(1);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        duxTextView.setTextSize(2, 10.0f);
        frameLayout.addView(duxTextView);
        this.c = duxTextView;
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, new FrameLayout.LayoutParams(-1, -1));
        lottieAnimationView.setRepeatCount(0);
        frameLayout.addView(lottieAnimationView);
        this.d = lottieAnimationView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 8388661;
        float f3 = 5;
        layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
        linearLayout.setVisibility(8);
        addView(linearLayout);
        this.e = linearLayout;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams4);
        duxImageView.setScaleType(ImageView.ScaleType.CENTER);
        duxImageView.setImageResource(R.drawable.__res_0x7f08500e);
        linearLayout.addView(duxImageView);
        this.f = duxImageView;
        ProfileMultiLineTextView profileMultiLineTextView = new ProfileMultiLineTextView(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 16;
        profileMultiLineTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(profileMultiLineTextView, layoutParams5);
        profileMultiLineTextView.setGravity(1);
        ProfileLargeFontModeUtil.LIZ.getClass();
        profileMultiLineTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(10));
        profileMultiLineTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        profileMultiLineTextView.setText(R.string.__res_0x7f116e7e);
        linearLayout.addView(profileMultiLineTextView);
        this.g = profileMultiLineTextView;
    }
}
