package com.bytedance.android.livelite.view;

import X.C04M5;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class DoubleColorBallAnimationView extends View {
    public int a;
    public int b;
    public Paint c;
    public final PorterDuffXfermode d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;
    public long i;
    public int j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6220m;
    public float n;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = false;
        this.g = false;
        this.e = 0.0f;
    }

    public final void LIZ() {
        this.i = -1L;
        if (this.j <= 0) {
            setProgressBarInfo(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070c64));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.j > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.c == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(Paint.Style.FILL);
            this.c = paint;
        }
        this.g = true;
        this.h = true;
        this.f = true;
        postInvalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZ();
            return;
        }
        this.h = false;
        this.g = false;
        this.e = 0.0f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.liv12.v.DoubleColorBallAnimationView", "com_bytedance_android_livelite_view_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.j = i;
            this.k = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.l = f;
            float f2 = (i * 0.16f) + f;
            this.f6220m = f2;
            this.n = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        super.onDraw(canvas);
        if ((this.h || !this.f) && this.g) {
            boolean z = false;
            if (this.f) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.i < 0) {
                    this.i = jNanoTime;
                }
                float f3 = (jNanoTime - this.i) / 400.0f;
                this.e = f3;
                int i3 = (int) f3;
                if ((i3 & 1) == 1) {
                    z = true;
                }
                this.e = f3 - i3;
            }
            float f4 = this.e;
            if (f4 < 0.5d) {
                f = f4 * 2.0f * f4;
            } else {
                f = ((f4 * 2.0f) * (2.0f - f4)) - 1.0f;
            }
            int i4 = this.j;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.c, 31);
            float f5 = (this.n * f) + this.f6220m;
            if (f < 0.5d) {
                f2 = f * 2.0f;
            } else {
                f2 = 2.0f - (f * 2.0f);
            }
            float f6 = this.l;
            float f7 = (0.25f * f2 * f6) + f6;
            Paint paint = this.c;
            if (paint != null) {
                if (z) {
                    i = this.b;
                } else {
                    i = this.a;
                }
                paint.setColor(i);
                canvas.drawCircle(f5, this.k, f7, this.c);
                float f8 = this.j - f5;
                float f9 = this.l;
                float f10 = f9 - ((f2 * 0.375f) * f9);
                Paint paint2 = this.c;
                if (z) {
                    i2 = this.a;
                } else {
                    i2 = this.b;
                }
                paint2.setColor(i2);
                this.c.setXfermode(this.d);
                canvas.drawCircle(f8, this.k, f10, this.c);
                this.c.setXfermode(null);
            }
            canvas.restoreToCount(iSaveLayer);
            C04M5 c04m5 = C04M5.LIZ;
            if (c04m5.getValue().longValue() > 0) {
                postInvalidateDelayed(c04m5.getValue().longValue());
            } else {
                postInvalidateDelayed(17L);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.j > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = -1L;
        this.j = -1;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062449);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06244a);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062449);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06244a);
    }
}
