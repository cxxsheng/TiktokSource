package X;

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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048H, reason: invalid class name */
/* loaded from: classes12.dex */
public class C048H extends View {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public int g;
    public int h;
    public Paint i;
    public final PorterDuffXfermode j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1151m;
    public int n;
    public boolean o;
    public long p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f1152t;
    public float u;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZJ();
    }

    public final void LIZIZ() {
        LIZ();
        this.o = true;
        this.l = true;
        postInvalidate();
    }

    public final void LIZJ() {
        this.o = false;
        this.f1151m = false;
        this.k = 0.0f;
    }

    public final void LIZ() {
        this.p = -1L;
        if (this.q <= 0) {
            setProgressBarInfo(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070533));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.q > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.i == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(Paint.Style.FILL);
            this.i = paint;
        }
        this.f1151m = true;
    }

    public final void setCycleBias(int i) {
        this.n = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZIZ();
        } else {
            LIZJ();
        }
    }

    public final void setProgress(float f) {
        if (!this.f1151m) {
            LIZ();
        }
        this.k = f;
        this.o = false;
        this.l = false;
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.DoubleColorBallAnimationView", "com_bytedance_android_ec_core_widget_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgressBarInfo(int i) {
        if (i > 0) {
            this.q = i;
            this.r = i / 2.0f;
            float f = (i >> 1) * this.d;
            this.s = f;
            float f2 = (this.c * i) + f;
            this.f1152t = f2;
            this.u = i - (f2 * 2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if ((this.o || !this.l) && this.f1151m) {
            boolean z = false;
            if (this.l) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.p < 0) {
                    this.p = jNanoTime;
                }
                float f3 = (jNanoTime - this.p) / this.e;
                this.k = f3;
                int i3 = (int) f3;
                if (((this.n + i3) & 1) == 1) {
                    z = true;
                }
                this.k = f3 - i3;
            }
            float f4 = this.k;
            if (f4 < 0.5d) {
                f = 2 * f4 * f4;
            } else {
                float f5 = 2;
                f = ((f5 * f4) * (f5 - f4)) - 1;
            }
            int i4 = this.q;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.i, 31);
            float f6 = (this.u * f) + this.f1152t;
            if (f < 0.5d) {
                f2 = f * 2.0f;
            } else {
                float f7 = 2;
                f2 = f7 - (f * f7);
            }
            float f8 = this.a * f2;
            float f9 = this.s;
            float f10 = (f8 * f9) + f9;
            Paint paint = this.i;
            Intrinsics.checkNotNull(paint);
            if (z) {
                i = this.h;
            } else {
                i = this.g;
            }
            paint.setColor(i);
            Paint paint2 = this.i;
            if (paint2 != null) {
                canvas.drawCircle(f6, this.r, f10, paint2);
            }
            float f11 = this.q - f6;
            float f12 = this.s;
            float f13 = f12 - ((f2 * this.b) * f12);
            Paint paint3 = this.i;
            Intrinsics.checkNotNull(paint3);
            if (z) {
                i2 = this.g;
            } else {
                i2 = this.h;
            }
            paint3.setColor(i2);
            Paint paint4 = this.i;
            Intrinsics.checkNotNull(paint4);
            paint4.setXfermode(this.j);
            Paint paint5 = this.i;
            if (paint5 != null) {
                canvas.drawCircle(f11, this.r, f13, paint5);
            }
            Paint paint6 = this.i;
            Intrinsics.checkNotNull(paint6);
            paint6.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            postInvalidateDelayed(this.f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C048H(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b10);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b11);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.q > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C048H(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0.25f;
        this.b = 0.375f;
        this.c = 0.16f;
        this.d = 0.32f;
        this.e = 400.0f;
        this.f = 17L;
        this.j = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.p = -1L;
        this.q = -1;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b10);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b11);
    }
}
