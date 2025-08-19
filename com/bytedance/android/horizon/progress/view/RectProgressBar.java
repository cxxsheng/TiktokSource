package com.bytedance.android.horizon.progress.view;

import X.C0XNL;
import X.C1660600tCp;
import X.C836580Wl3;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RectProgressBar extends View {
    public static final /* synthetic */ int o = 0;
    public final RectF a;
    public final Path b;
    public final float[] c;
    public int d;
    public float drawPercentProgress;
    public int e;
    public int f;
    public float g;
    public long h;
    public ValueAnimator i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f5548m;
    public final Paint n;

    public enum CornerPos {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT
    }

    public final float getDrawPercentProgress() {
        return this.drawPercentProgress;
    }

    public final int getOrientation() {
        return this.d;
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        boolean zPerformLongClick = super.performLongClick();
        if (zPerformLongClick) {
            this.l = true;
        }
        return zPerformLongClick;
    }

    public final void setAnimationInterval(long j) {
        this.h = j;
    }

    public final void setOrientation(int i) {
        this.d = i;
    }

    public final void setDrawPercentProgress(float f) {
        this.drawPercentProgress = f;
        invalidate();
    }

    public final void setProgressBarConfig(C1660600tCp c1660600tCp) {
        if (c1660600tCp != null) {
            float f = 0;
            if (0.0f > f) {
                this.g = 0.0f;
            }
            float f2 = c1660600tCp.LIZ;
            if (f2 > f) {
                this.j = f2;
            }
            if (0.0f > f) {
                this.k = 0.0f;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            zOnTouchEvent = true;
            if (numValueOf.intValue() == 1) {
                if (isEnabled() && isClickable() && !this.l) {
                    performClick();
                }
            } else if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 3)) {
                this.l = false;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.hor.progress.v.RectProgressBar", "com_bytedance_android_horizon_progress_view_RectProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectProgressBar(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        this.g = TypedValue.applyDimension(1, 1.5f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics());
        this.h = 300L;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2, "Resources.getSystem()");
        this.j = TypedValue.applyDimension(1, 7.0f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2.getDisplayMetrics());
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem3, "Resources.getSystem()");
        this.k = TypedValue.applyDimension(1, 3.0f, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem3.getDisplayMetrics());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.e);
        paint.setStyle(Paint.Style.FILL);
        this.f5548m = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.f);
        paint2.setStyle(Paint.Style.FILL);
        this.n = paint2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas != null) {
            if (getOrientation() == 0) {
                this.a.set(0.0f, this.j, getWidth(), this.j + this.k);
            } else {
                this.a.set(0.0f, 0.0f, getWidth(), getHeight());
            }
            this.n.setColor(this.f);
            RectF rectF = this.a;
            float f = this.g;
            canvas.drawRoundRect(rectF, f, f, this.n);
            this.b.reset();
            Arrays.fill(this.c, 0.0f);
            if (getOrientation() == 0) {
                float width = getWidth() * this.drawPercentProgress;
                float width2 = getWidth();
                float f2 = this.g;
                if (width2 > f2) {
                    float f3 = this.drawPercentProgress;
                    if (f3 != 0.0f) {
                        float width3 = f3 * getWidth();
                        float f4 = this.g;
                        float f5 = 2 * f4;
                        if (width3 <= f5) {
                            RectF rectF2 = this.a;
                            float f6 = this.j;
                            rectF2.set(0.0f, f6, f5, this.k + f6);
                            RectF rectF3 = this.a;
                            float f7 = this.g;
                            canvas.drawRoundRect(rectF3, f7, f7, this.f5548m);
                            Arrays.fill(this.c, 0.0f);
                            return;
                        }
                        LIZ(CornerPos.TOP_LEFT, f4);
                        LIZ(CornerPos.BOTTOM_LEFT, this.g);
                        LIZ(CornerPos.TOP_RIGHT, this.g);
                        LIZ(CornerPos.BOTTOM_RIGHT, this.g);
                        RectF rectF4 = this.a;
                        float f8 = this.j;
                        rectF4.set(0.0f, f8, width, this.k + f8);
                        this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                        canvas.drawPath(this.b, this.f5548m);
                        return;
                    }
                    return;
                }
                LIZ(CornerPos.TOP_LEFT, f2);
                LIZ(CornerPos.BOTTOM_LEFT, this.g);
                LIZ(CornerPos.TOP_RIGHT, this.g);
                LIZ(CornerPos.BOTTOM_RIGHT, this.g);
                RectF rectF5 = this.a;
                float f9 = this.j;
                rectF5.set(0.0f, f9, width, this.k + f9);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.f5548m);
                return;
            }
            float height = getHeight() * this.drawPercentProgress;
            float height2 = getHeight();
            float f10 = this.g;
            if (height2 > f10) {
                float f11 = this.drawPercentProgress;
                if (f11 == 0.0f) {
                    return;
                }
                float height3 = f11 * getHeight();
                float f12 = this.g;
                float f13 = 2;
                if (height3 <= f12 * f13) {
                    this.a.set(0.0f, 0.0f, getWidth(), this.g * f13);
                    this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                    canvas.drawPath(this.b, this.f5548m);
                    return;
                }
                LIZ(CornerPos.TOP_LEFT, f12);
                LIZ(CornerPos.TOP_RIGHT, this.g);
                LIZ(CornerPos.BOTTOM_LEFT, this.g);
                LIZ(CornerPos.BOTTOM_RIGHT, this.g);
                this.a.set(0.0f, this.g / f13, getWidth(), height);
                this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
                canvas.drawPath(this.b, this.f5548m);
                return;
            }
            LIZ(CornerPos.TOP_LEFT, f10);
            LIZ(CornerPos.BOTTOM_LEFT, this.g);
            LIZ(CornerPos.TOP_RIGHT, this.g);
            LIZ(CornerPos.BOTTOM_RIGHT, this.g);
            this.a.set(0.0f, 0.0f, getWidth(), height);
            this.b.addRoundRect(this.a, this.c, Path.Direction.CW);
            canvas.drawPath(this.b, this.f5548m);
        }
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C836580Wl3.LIZ[cornerPos.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        float[] fArr = this.c;
                        fArr[6] = f;
                        fArr[7] = f;
                        return;
                    }
                    return;
                }
                float[] fArr2 = this.c;
                fArr2[4] = f;
                fArr2[5] = f;
                return;
            }
            float[] fArr3 = this.c;
            fArr3[2] = f;
            fArr3[3] = f;
            return;
        }
        float[] fArr4 = this.c;
        fArr4[0] = f;
        fArr4[1] = f;
    }

    public final void LIZIZ(float f, boolean z) {
        boolean z2;
        float f2 = this.drawPercentProgress;
        if (f > 0 && f <= f2) {
            clearAnimation();
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            setDrawPercentProgress(f);
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 && f > f2 && f < 1.0f) {
            clearAnimation();
            ValueAnimator valueAnimator2 = this.i;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawPercentProgress", f2, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(this.h);
            objectAnimatorOfFloat.setAutoCancel(true);
            this.i = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        clearAnimation();
        ValueAnimator valueAnimator3 = this.i;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        setDrawPercentProgress(f);
    }
}
