package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ECLottieAnimationView extends LottieAnimationView {
    public boolean com_bytedance_android_ec_core_widget_ECLottieAnimationView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void initParams() {
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_ec_core_widget_ECLottieAnimationView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_ECLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        setImageFolder("images");
    }

    public void com_bytedance_android_ec_core_widget_ECLottieAnimationView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
        cancelAnimation();
    }

    private void setImageFolder(String str) {
        setImageAssetsFolder(str);
    }

    public static void com_bytedance_android_ec_core_widget_ECLottieAnimationView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ECLottieAnimationView eCLottieAnimationView) {
        eCLottieAnimationView.com_bytedance_android_ec_core_widget_ECLottieAnimationView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(eCLottieAnimationView);
    }

    public ECLottieAnimationView(Context context) {
        super(context);
        init();
    }

    public ECLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public static boolean com_bytedance_android_ec_core_widget_ECLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECLottieAnimationView eCLottieAnimationView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCLottieAnimationView.com_bytedance_android_ec_core_widget_ECLottieAnimationView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCLottieAnimationView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECLottieAnimationView", "com_bytedance_android_ec_core_widget_ECLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
