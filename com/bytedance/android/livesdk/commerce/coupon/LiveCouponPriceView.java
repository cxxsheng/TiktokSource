package com.bytedance.android.livesdk.commerce.coupon;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveCouponPriceView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public final Paint d;
    public int e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6424m;
    public final float n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f6425t;

    public void setYangTextSize(float f) {
        this.j = f;
        this.a.setTextSize(f);
        requestLayout();
        invalidate();
    }

    public void setPriceBold(boolean z) {
        this.o = z;
        this.p = z;
        if (z) {
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.p) {
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
        }
        requestLayout();
        invalidate();
    }

    public void setPriceTextSize(float f) {
        this.k = f;
        this.b.setTextSize(f);
        this.c.setTextSize((f * 2.0f) / 3.0f);
        requestLayout();
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.LiveCouponPriceView", "com_bytedance_android_livesdk_commerce_coupon_LiveCouponPriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPriceText(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.s && str.contains(".")) {
                int iIndexOf = str.indexOf(".");
                this.h = str.substring(0, iIndexOf);
                this.i = str.substring(iIndexOf);
            } else {
                this.h = str;
                this.i = null;
            }
            requestLayout();
            invalidate();
        }
    }

    public void setPriceTextColor(int i) {
        this.e = i;
        this.a.setColor(i);
        this.b.setColor(this.e);
        this.c.setColor(this.e);
        this.d.setColor(this.e);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f;
        super.draw(canvas);
        if (!TextUtils.isEmpty(this.f) || !TextUtils.isEmpty(this.h)) {
            float height = getHeight();
            Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
            Paint.FontMetrics fontMetrics2 = this.b.getFontMetrics();
            if (this.j > this.k) {
                float paddingTop = getPaddingTop();
                float f2 = fontMetrics.descent;
                f = (paddingTop + (((height + f2) - fontMetrics.ascent) / 2.0f)) - f2;
            } else {
                float paddingTop2 = getPaddingTop();
                float f3 = fontMetrics2.descent;
                f = (paddingTop2 + (((height + f3) - fontMetrics2.ascent) / 2.0f)) - f3;
            }
            float paddingLeft = getPaddingLeft();
            if (!this.g && !TextUtils.isEmpty(this.f)) {
                canvas.drawText(this.f, getPaddingLeft(), f, this.a);
                paddingLeft += this.f6425t + this.f6424m;
            }
            if (!TextUtils.isEmpty(this.h)) {
                canvas.drawText(this.h, paddingLeft, f, this.b);
                if (!TextUtils.isEmpty(this.i)) {
                    canvas.drawText(this.i, paddingLeft + this.b.measureText(this.h), f, this.c);
                }
            }
            if (this.r) {
                this.d.setColor(this.e);
                this.d.setStrokeWidth(this.n);
                canvas.drawLine(3.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth(), getMeasuredHeight() / 2.0f, this.d);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float fMeasureText;
        if (!TextUtils.isEmpty(this.f)) {
            Rect rect = new Rect();
            Paint paint = this.a;
            String str = this.f;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.f6425t = rect.width();
        }
        int mode = View.MeasureSpec.getMode(i);
        int defaultSize = View.getDefaultSize(getMinimumWidth(), i);
        if (mode != 1073741824) {
            float f = 0.0f;
            if (!TextUtils.isEmpty(this.h)) {
                fMeasureText = this.b.measureText(this.h);
                if (!TextUtils.isEmpty(this.i)) {
                    fMeasureText += this.c.measureText(this.i);
                }
            } else {
                fMeasureText = 0.0f;
            }
            if (!this.g) {
                f = this.f6425t + this.f6424m;
            }
            float paddingRight = f + fMeasureText + getPaddingRight() + getPaddingLeft() + 0.5f;
            if (defaultSize == 0) {
                defaultSize = (int) paddingRight;
            } else {
                defaultSize = (int) Math.min(paddingRight, defaultSize);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int defaultSize2 = View.getDefaultSize(getMinimumHeight(), i2);
        if (mode2 != 1073741824) {
            float paddingBottom = this.k + getPaddingBottom() + getPaddingTop() + 0.5f;
            if (defaultSize2 == 0) {
                defaultSize2 = Math.round(paddingBottom);
            } else {
                defaultSize2 = Math.round(Math.min(paddingBottom, defaultSize2));
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public LiveCouponPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Paint();
        this.e = -364470;
        this.g = false;
        this.k = UIUtils.sp2px(getContext(), 20.0f);
        this.f6424m = 0.0f;
        this.n = UIUtils.sp2px(getContext(), 1.0f);
        this.f6425t = 0.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040558, R.attr.__res_0x7f04055c, R.attr.__res_0x7f04055d, R.attr.__res_0x7f04055e, R.attr.__res_0x7f04055f, R.attr.__res_0x7f040560, R.attr.__res_0x7f04056f, R.attr.__res_0x7f040570, R.attr.__res_0x7f040572, R.attr.__res_0x7f040573, R.attr.__res_0x7f040649, R.attr.__res_0x7f040a18, R.attr.__res_0x7f040a19, R.attr.__res_0x7f040a1b, R.attr.__res_0x7f040a1c, R.attr.__res_0x7f040a1d, R.attr.__res_0x7f040c3c, R.attr.__res_0x7f040c75, R.attr.__res_0x7f040dba, R.attr.__res_0x7f040f4c});
            this.h = typedArrayObtainStyledAttributes.getString(13);
            this.e = typedArrayObtainStyledAttributes.getColor(14, -364470);
            this.k = typedArrayObtainStyledAttributes.getDimension(15, this.k);
            this.l = typedArrayObtainStyledAttributes.getDimension(12, 0.0f);
            this.j = typedArrayObtainStyledAttributes.getDimension(19, 0.0f);
            this.g = typedArrayObtainStyledAttributes.getBoolean(10, false);
            this.f6424m = typedArrayObtainStyledAttributes.getDimension(17, this.f6424m);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.o = z;
            this.p = z;
            this.q = z;
            this.r = typedArrayObtainStyledAttributes.getBoolean(16, this.r);
            this.s = typedArrayObtainStyledAttributes.getBoolean(18, false);
            typedArrayObtainStyledAttributes.recycle();
            setPriceText(this.h);
        }
        if (this.l == 0.0f) {
            this.l = (this.k * 2.0f) / 3.0f;
        }
        if (this.j == 0.0f) {
            this.j = (this.k * 2.0f) / 3.0f;
        }
        this.f = context.getString(R.string.__res_0x7f11a555);
        Paint paint = new Paint();
        this.a = paint;
        paint.setTextSize(this.j);
        this.a.setColor(this.e);
        this.a.setAntiAlias(true);
        if (this.q) {
            this.a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setTextSize(this.k);
        this.b.setColor(this.e);
        this.b.setAntiAlias(true);
        if (this.o) {
            this.b.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint();
        this.c = paint3;
        if (this.s) {
            paint3.setTextSize(this.l);
        } else {
            paint3.setTextSize(this.k);
        }
        this.c.setColor(this.e);
        this.c.setAntiAlias(true);
        if (this.p) {
            this.c.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
