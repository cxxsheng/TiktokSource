package com.bytedance.android.ad.sheo.components.ratingbar;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RatingView extends LinearLayout {
    public Drawable customImg;
    public float emptyOpacity;
    public float score;
    public int starColor;
    public int starSize;
    public ImageView[] stars;

    public boolean com_bytedance_android_ad_sheo_components_ratingbar_RatingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ad_sheo_components_ratingbar_RatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        int i = 0;
        setOrientation(0);
        this.stars = new ImageView[5];
        do {
            ImageView imageView = new ImageView(getContext());
            this.stars[i] = imageView;
            addView(imageView);
            i++;
        } while (i < 5);
    }

    private void updateLayout() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i = 0;
        do {
            ImageView imageView = this.stars[i];
            int i2 = this.starSize;
            addView(imageView, new LinearLayout.LayoutParams(i2, i2));
            i++;
        } while (i < 5);
    }

    private void updateStars() {
        boolean z;
        float f = this.score;
        int i = (int) f;
        int i2 = 0;
        if (f % 1.0f != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        do {
            if (i2 < i) {
                Drawable drawable = this.customImg;
                if (drawable != null) {
                    this.stars[i2].setImageDrawable(drawable);
                } else {
                    this.stars[i2].setImageResource(R.drawable.__res_0x7f085cc1);
                }
                this.stars[i2].setColorFilter(this.starColor);
            } else if (i2 == i && z) {
                Drawable drawable2 = this.customImg;
                if (drawable2 != null) {
                    this.stars[i2].setImageDrawable(drawable2);
                } else {
                    this.stars[i2].setImageResource(R.drawable.__res_0x7f085cc1);
                }
                this.stars[i2].setColorFilter(this.starColor);
            } else {
                Drawable drawable3 = this.customImg;
                if (drawable3 != null) {
                    this.stars[i2].setImageDrawable(drawable3);
                } else {
                    this.stars[i2].setImageResource(R.drawable.__res_0x7f085cc1);
                }
                this.stars[i2].setColorFilter(this.starColor);
                this.stars[i2].setAlpha(this.emptyOpacity);
            }
            this.stars[i2].getLayoutParams().width = this.starSize;
            this.stars[i2].getLayoutParams().height = this.starSize;
            i2++;
        } while (i2 < 5);
    }

    public void setColor(int i) {
        this.starColor = i;
        updateStars();
    }

    public void setCustomImg(Drawable drawable) {
        this.customImg = drawable;
        updateStars();
    }

    public void setEmptyOpacity(float f) {
        this.emptyOpacity = f;
        updateStars();
    }

    public void setSize(int i) {
        this.starSize = i;
        updateStars();
    }

    public RatingView(Context context) {
        super(context);
        this.emptyOpacity = 100.0f;
        this.starSize = CameraPositionSearchWaitTime.DEFAULT;
        init();
    }

    public void setScore(float f) {
        this.score = Math.round(f * 2.0f) / 2;
        updateStars();
    }

    public RatingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.emptyOpacity = 100.0f;
        this.starSize = CameraPositionSearchWaitTime.DEFAULT;
        init();
    }

    public static boolean com_bytedance_android_ad_sheo_components_ratingbar_RatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RatingView ratingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(ratingView.com_bytedance_android_ad_sheo_components_ratingbar_RatingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, ratingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.com7.ratingbar.RatingView", "com_bytedance_android_ad_sheo_components_ratingbar_RatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.emptyOpacity = 100.0f;
        this.starSize = CameraPositionSearchWaitTime.DEFAULT;
        init();
    }
}
