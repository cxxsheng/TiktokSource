package X;

import Y.AUListenerS219S0100000_35;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0wNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782390wNG extends View implements C08KJ {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final Paint h;
    public final List<C1782420wNJ> i;
    public ValueAnimator j;
    public ValueAnimator k;

    @Override // X.C08KJ
    public final void LIZ() {
    }

    @Override // X.C08KJ
    public final void onAttachToMagicIndicator() {
    }

    @Override // X.C08KJ
    public final void onDetachFromMagicIndicator() {
    }

    @Override // X.C08KJ
    public final void onPageScrolled() {
    }

    public int getCircleCount() {
        return this.g;
    }

    public int getCurrentIndex() {
        return this.e;
    }

    public int getRadius() {
        return this.c;
    }

    public int getSelectedColor() {
        return this.a;
    }

    public int getSpacing() {
        return this.d;
    }

    public int getUnselectedColor() {
        return this.b;
    }

    public final void LIZIZ() {
        ((ArrayList) this.i).clear();
        if (this.g > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.c;
            int i2 = (i * 2) + this.d;
            int paddingLeft = i + getPaddingLeft();
            for (int i3 = 0; i3 < this.g; i3++) {
                ((ArrayList) this.i).add(new C1782420wNJ(new PointF(paddingLeft, height), this.b));
                paddingLeft += i2;
            }
            int i4 = this.e;
            if (i4 >= 0 && i4 < ((ArrayList) this.i).size()) {
                ((C1782420wNJ) ((ArrayList) this.i).get(this.e)).LIZIZ = this.a;
            }
        }
    }

    @Override // X.C08KJ
    public final void onPageSelected(int i) {
        setCurrentIndex(i);
    }

    public void setUnselectedColor(int i) {
        this.b = i;
    }

    public void setSelectedColor(int i) {
        this.a = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.g = i;
        LIZIZ();
        invalidate();
    }

    public void setRadius(int i) {
        this.c = i;
        LIZIZ();
        invalidate();
    }

    public void setSpacing(int i) {
        this.d = i;
        LIZIZ();
        invalidate();
    }

    public C1782390wNG(Context context) {
        super(context);
        this.h = new Paint(1);
        this.i = new ArrayList();
        this.c = (int) C496360JRv.LIZIZ(3.0f);
        this.d = (int) C496360JRv.LIZIZ(8.0f);
        this.a = ResUtils.getColor(context, R.color.__res_0x7f060e1c);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.h.setStyle(Paint.Style.FILL);
        int size = ((ArrayList) this.i).size();
        for (int i = 0; i < size; i++) {
            PointF pointF = ((C1782420wNJ) ((ArrayList) this.i).get(i)).LIZ;
            this.h.setColor(((C1782420wNJ) ((ArrayList) this.i).get(i)).LIZIZ);
            canvas.drawCircle(pointF.x, pointF.y, this.c, this.h);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.Indicator.CircleNavigator", "com_minigame_merge_miniapp_titlemenu_Indicator_CircleNavigator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCurrentIndex(int i) {
        this.f = this.e;
        this.e = i;
        if (this.j == null) {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(this.a, this.b);
            this.j = valueAnimatorOfArgb;
            final float f = 0.25f;
            final float f2 = 0.1f;
            valueAnimatorOfArgb.setInterpolator(new Interpolator(f, f2, f, f2) { // from class: X.0WTb
                public final float LIZ;
                public final float LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;

                public static float LIZ(float f3, float f4, float f5) {
                    if (f3 == 0.0f || f3 == 1.0f) {
                        return f3;
                    }
                    float f6 = ((f4 - 0.0f) * f3) + 0.0f;
                    float f7 = f4 + ((f5 - f4) * f3);
                    float f8 = f6 + ((f7 - f6) * f3);
                    return f8 + (((f7 + (((f5 + ((1.0f - f5) * f3)) - f7) * f3)) - f8) * f3);
                }

                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f3) {
                    float f4;
                    float f5 = 0.0f;
                    if (f3 > 0.0f) {
                        if (f3 >= 1.0f) {
                            f5 = 1.0f;
                        } else {
                            float fLIZ = 0.0f;
                            float f6 = 1.0f;
                            f5 = f3;
                            float f7 = 0.0f;
                            for (int i2 = 0; i2 < 8; i2++) {
                                fLIZ = LIZ(f5, this.LIZ, this.LIZJ);
                                double dLIZ = (LIZ(f5 + 1.0E-4f, this.LIZ, this.LIZJ) - fLIZ) / 1.0E-4f;
                                float f8 = fLIZ - f3;
                                if (Math.abs(f8) < 1.0E-4f) {
                                    break;
                                }
                                if (Math.abs(dLIZ) < 9.999999747378752E-5d) {
                                    break;
                                }
                                if (fLIZ < f3) {
                                    f7 = f5;
                                } else {
                                    f6 = f5;
                                }
                                f5 = (float) (f5 - (f8 / dLIZ));
                            }
                            for (int i3 = 0; Math.abs(fLIZ - f3) > 1.0E-4f && i3 < 8; i3++) {
                                if (fLIZ < f3) {
                                    f4 = (f5 + f6) / 2.0f;
                                    f7 = f5;
                                } else {
                                    f4 = (f5 + f7) / 2.0f;
                                    f6 = f5;
                                }
                                f5 = f4;
                                fLIZ = LIZ(f5, this.LIZ, this.LIZJ);
                            }
                        }
                    }
                    return LIZ(f5, this.LIZIZ, this.LIZLLL);
                }

                {
                    this.LIZ = f;
                    this.LIZIZ = f2;
                    this.LIZJ = f;
                    this.LIZLLL = f2;
                }
            });
            this.j.setDuration(400L);
            this.j.addUpdateListener(new AUListenerS219S0100000_35(this, 8));
        }
        if (this.k == null) {
            ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(this.b, this.a);
            this.k = valueAnimatorOfArgb2;
            final float f3 = (float) 0.25d;
            final float f4 = (float) 0.1d;
            valueAnimatorOfArgb2.setInterpolator(new Interpolator(f3, f4, f3, f4) { // from class: X.0WTb
                public final float LIZ;
                public final float LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;

                public static float LIZ(float f32, float f42, float f5) {
                    if (f32 == 0.0f || f32 == 1.0f) {
                        return f32;
                    }
                    float f6 = ((f42 - 0.0f) * f32) + 0.0f;
                    float f7 = f42 + ((f5 - f42) * f32);
                    float f8 = f6 + ((f7 - f6) * f32);
                    return f8 + (((f7 + (((f5 + ((1.0f - f5) * f32)) - f7) * f32)) - f8) * f32);
                }

                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f32) {
                    float f42;
                    float f5 = 0.0f;
                    if (f32 > 0.0f) {
                        if (f32 >= 1.0f) {
                            f5 = 1.0f;
                        } else {
                            float fLIZ = 0.0f;
                            float f6 = 1.0f;
                            f5 = f32;
                            float f7 = 0.0f;
                            for (int i2 = 0; i2 < 8; i2++) {
                                fLIZ = LIZ(f5, this.LIZ, this.LIZJ);
                                double dLIZ = (LIZ(f5 + 1.0E-4f, this.LIZ, this.LIZJ) - fLIZ) / 1.0E-4f;
                                float f8 = fLIZ - f32;
                                if (Math.abs(f8) < 1.0E-4f) {
                                    break;
                                }
                                if (Math.abs(dLIZ) < 9.999999747378752E-5d) {
                                    break;
                                }
                                if (fLIZ < f32) {
                                    f7 = f5;
                                } else {
                                    f6 = f5;
                                }
                                f5 = (float) (f5 - (f8 / dLIZ));
                            }
                            for (int i3 = 0; Math.abs(fLIZ - f32) > 1.0E-4f && i3 < 8; i3++) {
                                if (fLIZ < f32) {
                                    f42 = (f5 + f6) / 2.0f;
                                    f7 = f5;
                                } else {
                                    f42 = (f5 + f7) / 2.0f;
                                    f6 = f5;
                                }
                                f5 = f42;
                                fLIZ = LIZ(f5, this.LIZ, this.LIZJ);
                            }
                        }
                    }
                    return LIZ(f5, this.LIZIZ, this.LIZLLL);
                }

                {
                    this.LIZ = f3;
                    this.LIZIZ = f4;
                    this.LIZJ = f3;
                    this.LIZLLL = f4;
                }
            });
            this.k.setDuration(400L);
            TimonTransmit.android_animation_Animator_addListener(this.k, new C1782410wNI(this));
            this.k.addUpdateListener(new AUListenerS219S0100000_35(this, 9));
        }
        this.j.start();
        this.k.start();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int paddingTop = 0;
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                size = 0;
            }
        } else {
            int i3 = this.g;
            size = getPaddingRight() + (this.c * i3 * 2) + ((i3 - 1) * this.d) + getPaddingLeft();
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE && mode2 != 0) {
            if (mode2 == 1073741824) {
                paddingTop = size2;
            }
        } else {
            paddingTop = (this.c * 2) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, paddingTop);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LIZIZ();
    }
}
