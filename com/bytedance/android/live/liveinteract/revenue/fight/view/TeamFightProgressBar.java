package com.bytedance.android.live.liveinteract.revenue.fight.view;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC2285271EQg;
import Y.AUListenerS231S0100000_49;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes46.dex */
public class TeamFightProgressBar extends View {
    public static final int r = C1621630sBy.LIZJ(16.0f);
    public static final int s = C1621630sBy.LIZJ(20.0f);
    public float a;
    public final Paint b;
    public int c;
    public int d;
    public final RectF e;
    public final RectF f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5957m;
    public ValueAnimator n;
    public InterfaceC2285271EQg o;
    public boolean p;
    public boolean q;

    public int getLeftValue() {
        return this.c;
    }

    public float getProgress() {
        return this.a;
    }

    public int getRightValue() {
        return this.d;
    }

    private Path getClipPath() {
        float leftPaddingOffset = getLeftPaddingOffset();
        float topPaddingOffset = getTopPaddingOffset();
        float rightPaddingOffset = getRightPaddingOffset();
        float width = (getWidth() - leftPaddingOffset) - rightPaddingOffset;
        float height = (getHeight() - topPaddingOffset) - getBottomPaddingOffset();
        Path path = new Path();
        path.moveTo(leftPaddingOffset, topPaddingOffset);
        float f = width + leftPaddingOffset;
        path.lineTo(f, topPaddingOffset);
        float f2 = height + topPaddingOffset;
        path.lineTo(f, f2);
        path.lineTo(leftPaddingOffset, f2);
        path.lineTo(leftPaddingOffset, topPaddingOffset);
        path.close();
        return path;
    }

    public void setOnProgressChangeListener(InterfaceC2285271EQg interfaceC2285271EQg) {
        this.o = interfaceC2285271EQg;
    }

    public void setEnlarge(boolean z) {
        this.q = z;
        invalidate();
    }

    public final int LIZ(boolean z) {
        if (z) {
            if (this.q) {
                return s;
            }
            return r;
        }
        return r;
    }

    public final void LIZIZ(int i) {
        if (this.l == i) {
            return;
        }
        this.l = i;
        invalidate();
    }

    public final void LIZJ(int i) {
        if (this.f5957m == i) {
            return;
        }
        this.f5957m = i;
        invalidate();
    }

    public void setLeftValue(int i) {
        this.p = false;
        this.c = i;
        if (this.d + i == 0) {
            this.p = true;
            setProgress(0.5f);
        } else {
            setProgress(i / (i + r2));
        }
    }

    public void setRightValue(int i) {
        this.p = false;
        this.d = i;
        int i2 = this.c;
        if (i + i2 == 0) {
            this.p = true;
            setProgress(0.5f);
        } else {
            setProgress(i2 / (i2 + i));
        }
    }

    private void setProgress(float f) {
        this.o.LIZIZ();
        float f2 = this.a;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.n.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
        this.n = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.n.addUpdateListener(new AUListenerS231S0100000_49(this, 6));
        this.n.start();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.fig.v.TeamFightProgressBar", "com_bytedance_android_live_liveinteract_revenue_fight_view_TeamFightProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.a;
        int width = getWidth();
        float width2 = (f * (width - (r1 * 2))) + this.k;
        if (width2 > 0.0f) {
            int i = this.l;
            if (width2 < i) {
                width2 = i;
            }
        }
        if (getWidth() - width2 > 0.0f && getWidth() - width2 < this.f5957m) {
            width2 = getWidth() - this.f5957m;
        }
        RectF rectF = this.e;
        rectF.right = width2;
        rectF.bottom = LIZ(true);
        RectF rectF2 = this.f;
        rectF2.left = width2;
        rectF2.top = (LIZ(true) - LIZ(false)) / 2;
        RectF rectF3 = this.f;
        rectF3.bottom = rectF3.top + LIZ(false);
        this.f.right = getWidth();
        canvas.clipPath(getClipPath());
        if (this.p) {
            RectF rectF4 = this.e;
            this.b.setShader(new LinearGradient(rectF4.left, rectF4.top, rectF4.right, LIZ(true), this.g, this.h, Shader.TileMode.MIRROR));
            canvas.drawRect(this.e, this.b);
            RectF rectF5 = this.f;
            this.b.setShader(new LinearGradient(rectF5.left, rectF5.top, rectF5.right, LIZ(false), this.i, this.j, Shader.TileMode.MIRROR));
            canvas.drawRect(this.f, this.b);
        } else {
            RectF rectF6 = this.f;
            this.b.setShader(new LinearGradient(rectF6.left, rectF6.top, rectF6.right, LIZ(false), this.i, this.j, Shader.TileMode.MIRROR));
            canvas.drawRect(this.f, this.b);
            RectF rectF7 = this.e;
            this.b.setShader(new LinearGradient(rectF7.left, rectF7.top, rectF7.right, LIZ(true), this.g, this.h, Shader.TileMode.MIRROR));
            float fLIZJ = width2 + C1621630sBy.LIZJ(7.0f);
            float height = getHeight();
            Path path = new Path();
            float f2 = fLIZJ - 0.0f;
            float f3 = height - 0.0f;
            float f4 = 2;
            float f5 = f2 / f4;
            float f6 = 24.0f;
            if (24.0f <= f5) {
                f5 = 24.0f;
            }
            float f7 = f3 / f4;
            if (24.0f > f7) {
                f6 = f7;
            }
            float f8 = f2 - (f4 * f5);
            float f9 = f3 - (f4 * f6);
            path.moveTo(fLIZJ, 0.0f + f6);
            float f10 = -f6;
            float f11 = -f5;
            path.rQuadTo(0.0f, f10, f11, f10);
            path.rLineTo(-f8, 0.0f);
            path.rLineTo(f11, 0.0f);
            path.rLineTo(0.0f, f6);
            path.rLineTo(0.0f, f9);
            path.rLineTo(0.0f, f6);
            path.rLineTo(f5, 0.0f);
            path.rLineTo(f8, 0.0f);
            path.rQuadTo(f5, 0.0f, f5, f10);
            path.rLineTo(0.0f, -f9);
            path.close();
            canvas.drawPath(path, this.b);
        }
        this.b.setShader(null);
    }

    public TeamFightProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        this.k = C1621630sBy.LIZJ(30.0f);
        this.l = 0;
        this.f5957m = 0;
        this.p = true;
        this.q = false;
        this.d = 0;
        this.c = 0;
        this.a = 0.5f;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fd2d55");
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff3ce3");
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7ddeff");
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#606bff");
        Paint paint = new Paint();
        this.b = paint;
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setStyle(Paint.Style.FILL);
        paint.setDither(true);
        paint.setAntiAlias(true);
        this.e = new RectF(0.0f, 0.0f, this.a * getWidth(), LIZ(true));
        this.f = new RectF(this.a * getWidth(), 0.0f, getWidth(), LIZ(false));
    }
}
