package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo;

import X.C0XNL;
import X.C1621630sBy;
import X.C1641050shI;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class GiftComboProgressBar extends View {
    public Paint a;
    public float b;
    public int c;
    public float d;
    public float e;
    public final RectF f;
    public float g;
    public AnimatorSet h;
    public long i;
    public Paint j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final Point f6469m;
    public float n;
    public float o;
    public int p;
    public Animator q;
    public float r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f6470t;
    public int u;
    public float v;
    public final NextLiveData<Boolean> w;
    public final NextLiveData<Boolean> x;

    public final long getCountDownTime() {
        return this.i;
    }

    public final NextLiveData<Boolean> getShowCountDown() {
        return this.x;
    }

    public final void setCountDownTime(long j) {
        this.i = j;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.new67.GiftComboProgressBar", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_newcombo_GiftComboProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas2);
        int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        float f = this.e * this.g;
        if (this.f6469m != null) {
            canvas2.rotate(this.d, r6.x, r6.y);
        }
        RectF rectF = this.f;
        Paint paint = this.j;
        if (rectF != null && paint != null) {
            paint.setStrokeWidth(this.l);
            Paint paint2 = this.j;
            if (paint2 != null) {
                paint2.setStrokeCap(Paint.Cap.ROUND);
            }
            canvas2.drawArc(rectF, 0.0f, this.e, false, paint);
        }
        RectF rectF2 = this.f;
        Paint paint3 = this.a;
        if (rectF2 != null && paint3 != null) {
            canvas2 = canvas2;
            canvas2.drawArc(rectF2, f, this.e - f, false, paint3);
        }
        RectF rectF3 = this.f;
        Paint paint4 = this.f6470t;
        if (rectF3 != null && paint4 != null) {
            paint4.setAlpha((int) (this.r * 255));
            float f2 = this.v * 155.0f;
            canvas2.drawArc(rectF3, f2 + 155.0f, -f2, false, paint4);
            canvas2.drawArc(rectF3, 155.0f - f2, this.v * 155.0f, false, paint4);
        }
        int i = (int) (this.e / this.p);
        Point point = this.f6469m;
        Paint paint5 = this.j;
        if (point != null && paint5 != null) {
            paint5.setStrokeWidth(this.o);
            Paint paint6 = this.j;
            if (paint6 != null) {
                paint6.setStrokeCap(Paint.Cap.BUTT);
            }
            Paint paint7 = this.j;
            if (paint7 != null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            }
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    float f3 = this.n + point.x;
                    float f4 = point.y;
                    canvas2.drawLine(f3, f4, f3 + this.l, f4, paint5);
                    canvas2.rotate(this.p, point.x, point.y);
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            Paint paint8 = this.j;
            if (paint8 != null) {
                paint8.setXfermode(null);
            }
        }
        canvas2.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iLIZIZ = C1641050shI.LIZIZ(150);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                iLIZIZ = size;
            }
        } else {
            iLIZIZ = RangesKt___RangesKt.coerceAtMost(iLIZIZ, size);
        }
        int iLIZIZ2 = C1641050shI.LIZIZ(150);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                iLIZIZ2 = size2;
            }
        } else {
            iLIZIZ2 = RangesKt___RangesKt.coerceAtMost(iLIZIZ2, size2);
        }
        setMeasuredDimension(iLIZIZ, iLIZIZ2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftComboProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.i = 8000L;
        this.w = new NextLiveData<>();
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(nextLiveData, (NextLiveData<Boolean>) 264));
        this.x = nextLiveData;
        this.f = new RectF();
        this.f6469m = new Point();
        this.b = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bba);
        this.c = C1621630sBy.LJ(R.color.__res_0x7f061ced);
        this.l = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bb9);
        this.k = C1621630sBy.LJ(R.color.__res_0x7f061cee);
        this.d = -65.0f;
        this.e = 310.0f;
        this.o = 4.0f;
        C1621630sBy.LJ(R.color.__res_0x7f061cee);
        this.p = 10;
        this.u = C1621630sBy.LJ(R.color.__res_0x7f061cec);
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(this.c);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setAntiAlias(true);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setStyle(Paint.Style.STROKE);
        }
        Paint paint4 = this.a;
        if (paint4 != null) {
            paint4.setStrokeWidth(this.b);
        }
        Paint paint5 = this.a;
        if (paint5 != null) {
            paint5.setStrokeCap(Paint.Cap.ROUND);
        }
        Paint paint6 = new Paint();
        this.j = paint6;
        paint6.setAntiAlias(true);
        Paint paint7 = this.j;
        if (paint7 != null) {
            paint7.setColor(this.k);
        }
        Paint paint8 = this.j;
        if (paint8 != null) {
            paint8.setStyle(Paint.Style.STROKE);
        }
        Paint paint9 = this.j;
        if (paint9 != null) {
            paint9.setStrokeWidth(this.l);
        }
        Paint paint10 = this.j;
        if (paint10 != null) {
            paint10.setStrokeCap(Paint.Cap.ROUND);
        }
        Paint paint11 = new Paint();
        this.f6470t = paint11;
        paint11.setColor(this.u);
        Paint paint12 = this.f6470t;
        if (paint12 != null) {
            paint12.setAntiAlias(true);
        }
        Paint paint13 = this.f6470t;
        if (paint13 != null) {
            paint13.setStyle(Paint.Style.STROKE);
        }
        Paint paint14 = this.f6470t;
        if (paint14 != null) {
            paint14.setStrokeWidth(this.b);
        }
        Paint paint15 = this.f6470t;
        if (paint15 != null) {
            paint15.setStrokeCap(Paint.Cap.ROUND);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fMax = Math.max(this.b, this.l);
        int i5 = ((int) fMax) * 2;
        float fMin = Math.min(((i - getPaddingLeft()) - getPaddingRight()) - i5, ((i2 - getPaddingTop()) - getPaddingBottom()) - i5) / 2;
        this.n = fMin;
        Point point = this.f6469m;
        if (point != null) {
            point.x = i / 2;
            point.y = i2 / 2;
            RectF rectF = this.f;
            if (rectF != null) {
                rectF.left = (point.x - fMin) - (fMax / 2);
                rectF.top = (point.y - fMin) - (fMax / 2);
                rectF.right = point.x + fMin + (fMax / 2);
                rectF.bottom = point.y + fMin + (fMax / 2);
            }
        }
    }
}
