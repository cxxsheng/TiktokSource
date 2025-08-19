package com.bytedance.android.ad.sheo.components.progressbar;

import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class SHProgressBar extends FrameLayout {
    public float mCornerRadiusLB;
    public float mCornerRadiusLT;
    public View mProgressBar;
    public TextView mTextView;

    public boolean com_bytedance_android_ad_sheo_components_progressbar_SHProgressBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ad_sheo_components_progressbar_SHProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setText(String str) {
        this.mTextView.setText(str);
    }

    public void setTextColor(int i) {
        this.mTextView.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.mTextView.setTextSize(i);
    }

    public SHProgressBar(Context context) {
        super(context);
        init(context);
    }

    public void setFontWeight(int i) {
        this.mTextView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        this.mTextView.getPaint().setStrokeWidth(((i * 100) - 400.0f) / 300.0f);
    }

    public void setProgress(float f) {
        int width = getWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mProgressBar.getLayoutParams();
        layoutParams.width = (int) ((f / 100.0f) * width);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mProgressBar, layoutParams);
        requestLayout();
    }

    private void init(Context context) {
        View view = new View(context);
        this.mProgressBar = view;
        addView(view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mProgressBar.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.height = -1;
        layoutParams.gravity = 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mProgressBar, layoutParams);
        TextView textView = new TextView(context);
        this.mTextView = textView;
        textView.setTextColor(-1);
        this.mTextView.setTextSize(14.0f);
        this.mTextView.setGravity(17);
        addView(this.mTextView);
    }

    public void setProgressColor(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        float f = this.mCornerRadiusLT;
        float f2 = this.mCornerRadiusLB;
        gradientDrawable.setCornerRadii(new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f2, f2});
        this.mProgressBar.setBackground(gradientDrawable);
    }

    public SHProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public void setCornerRadius(float f, float f2) {
        this.mCornerRadiusLT = f;
        this.mCornerRadiusLB = f2;
    }

    public static boolean com_bytedance_android_ad_sheo_components_progressbar_SHProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SHProgressBar sHProgressBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(sHProgressBar.com_bytedance_android_ad_sheo_components_progressbar_SHProgressBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, sHProgressBar);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.com7.pro35.SHProgressBar", "com_bytedance_android_ad_sheo_components_progressbar_SHProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SHProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }
}
