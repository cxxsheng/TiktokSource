package com.bytedance.android.livesdk.feed.banner;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livesdk.feed.banner.RoundIndicatorView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundIndicatorView extends View {
    public int a;
    public int b;
    public float c;
    public float d;
    public float e;
    public Paint f;
    public int g;
    public float h;
    public float i;
    public int j;
    public ViewPager k;

    public void setLocation(int i) {
        this.j = i;
        invalidate();
    }

    public void setCount(int i) {
        this.g = i;
        measure(0, 0);
        invalidate();
    }

    public void setSizeDp(float f) {
        float fLIZJ = C1621630sBy.LIZJ(f);
        this.d = fLIZJ;
        this.e = fLIZJ / 2.0f;
        invalidate();
    }

    public void setSpaceDp(float f) {
        this.c = C1621630sBy.LIZJ(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.k = viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.04AG
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    RoundIndicatorView roundIndicatorView = this.a;
                    int i2 = roundIndicatorView.g;
                    if (i2 > 0) {
                        int i3 = i % i2;
                        if (i3 < i2) {
                            roundIndicatorView.setLocation(i3);
                        } else {
                            roundIndicatorView.setLocation(0);
                        }
                    }
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban.RoundIndicatorView", "com_bytedance_android_livesdk_feed_banner_RoundIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.h = getPaddingLeft();
        this.i = getPaddingTop();
        this.f.setColor(this.b);
        float f = this.h;
        for (int i = 0; i < this.g; i++) {
            if (this.j == i) {
                this.f.setColor(this.a);
            } else {
                this.f.setColor(this.b);
            }
            float f2 = this.e;
            canvas.drawCircle(f + f2, this.i + f2, f2, this.f);
            f += this.d + this.c;
        }
    }

    public RoundIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040af0, R.attr.__res_0x7f040af1, R.attr.__res_0x7f040af2, R.attr.__res_0x7f040af3, R.attr.__res_0x7f040af4, R.attr.__res_0x7f040e9d, R.attr.__res_0x7f040e9e, R.attr.__res_0x7f040e9f, R.attr.__res_0x7f040ea0, R.attr.__res_0x7f040ea1}, 0, 0);
        this.c = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.d = dimension;
        this.e = dimension / 2.0f;
        this.b = typedArrayObtainStyledAttributes.getColor(1, -1726079458);
        this.a = typedArrayObtainStyledAttributes.getColor(2, -10704);
        this.g = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.j = 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = getPaddingLeft() + getPaddingRight();
            int i3 = this.g;
            if (i3 > 0) {
                size = (int) (size + (i3 * this.d) + ((i3 - 1) * this.c));
            }
            if (mode == Integer.MIN_VALUE) {
                size = Math.max(size, getSuggestedMinimumWidth());
            }
        }
        if (mode2 != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop();
            if (this.g > 0) {
                size2 += (int) this.d;
            }
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.max(size2, getSuggestedMinimumHeight());
            }
        }
        setMeasuredDimension(size, size2);
    }
}
