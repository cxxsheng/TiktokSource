package com.bytedance.android.live.effect.base;

import X.C0XNL;
import X.C1394740mI1;
import X.C1621630sBy;
import X.InterfaceC1394760mI3;
import X.RunnableC1394730mI0;
import X.RunnableC1394770mI4;
import Y.AUListenerS6S0102000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.reflect.Field;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class AdjustPercentBar extends View {
    public static Drawable g1;
    public boolean A;
    public boolean B;
    public final Rect C;
    public C1394740mI1 D;
    public String E;
    public float F;
    public float G;
    public float H;
    public boolean H0;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f5755J;
    public int K;
    public int L;
    public String L0;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f5756O;
    public boolean P;
    public float P0;
    public boolean Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public final int U;
    public final RunnableC1394730mI0 V;
    public final TransmitHandler V0;
    public int W;
    public int a;
    public int b;
    public final RunnableC1394770mI4 b1;
    public final int c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5757m;
    public int n;
    public Paint o;
    public Paint p;
    public Paint q;
    public Paint r;
    public Paint s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f5758t;
    public Paint u;
    public int v;
    public int w;
    public String x;
    public float y;
    public boolean z;

    public void setIsTwoWayMode(boolean z) {
    }

    public int getMaxPercent() {
        return this.M;
    }

    public int getMinPercent() {
        return this.N;
    }

    public int getPercent() {
        return this.v;
    }

    public int getRange() {
        return this.L;
    }

    @Override // android.view.View
    public final void buildDrawingCache() {
        super.buildDrawingCache();
    }

    public final void LIZ() {
        int i;
        this.q.setColor(-1);
        Paint paint = new Paint();
        this.r = paint;
        paint.setStrokeWidth(12.0f);
        this.r.setStyle(Paint.Style.STROKE);
        this.r.setAntiAlias(true);
        Paint paint2 = this.r;
        if (this.R) {
            i = this.g;
        } else {
            i = this.l;
        }
        paint2.setColor(i);
        this.r.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        this.H0 = true;
        invalidate();
    }

    public final void LJ() {
        int iLIZJ;
        this.i = this.a / 2;
        if (this.H0) {
            iLIZJ = this.b / 2;
        } else {
            iLIZJ = C1621630sBy.LIZJ(32.0f);
        }
        this.j = iLIZJ;
        this.k = (this.a - (this.f5755J * 2.0f)) / this.L;
        this.B = true;
        invalidate();
    }

    public final void LJI() {
        float f;
        TimonTransmit.android_view_View_removeCallbacks(this, this.V);
        if (!this.H0 && !this.T && !TextUtils.isEmpty(this.x)) {
            ValueAnimator valueAnimator = this.S;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.S.cancel();
            }
            Paint paint = this.u;
            if (this.R) {
                f = 0.0f;
            } else {
                f = 3.0f;
            }
            paint.setShadowLayer(C1621630sBy.LIZJ(f), 0.0f, 0.0f, this.h);
            setTextAlpha(255);
            this.T = true;
            invalidate();
        }
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z) {
        super.buildDrawingCache(z);
    }

    public void setDefaultCircleRadius(int i) {
        this.n = i;
    }

    public void setLevelAdjustBarTitle(String str) {
        this.E = str;
    }

    public void setTextInCenter(boolean z) {
        this.Q = z;
    }

    public void setOnLevelChangeListener(InterfaceC1394760mI3 interfaceC1394760mI3) {
        this.D = new C1394740mI1(this, interfaceC1394760mI3);
    }

    public void setPercent(int i) {
        this.v = i;
        invalidate();
    }

    public void setDefaultCircleConfig(int i) {
        Paint paint = this.s;
        if (paint != null) {
            paint.setColor(C1621630sBy.LJ(i));
        }
    }

    public void setTextAlpha(int i) {
        this.W = i;
        this.u.setAlpha(i);
        this.f5758t.setAlpha(i);
    }

    public final int LIZJ(int i) {
        int i2;
        int i3;
        int i4 = this.K;
        if (i4 > 1) {
            if (i % i4 >= i4 / 2.0f) {
                i3 = (i / i4) + 1;
            } else {
                i3 = i / i4;
            }
            i = i3 * i4;
        }
        if (i > this.L) {
            i2 = this.M;
        } else if (i <= 0) {
            i2 = this.N;
        } else {
            i2 = i + this.N;
        }
        if (this.N != 0 || this.f5756O != 0) {
            int i5 = this.f5756O;
            if (i2 >= i5 - 2 && i2 <= i5 + 2) {
                return i5;
            }
        }
        return i2;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 24) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        }
        if (isEnabled()) {
            if (this.v > this.N) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (this.v < this.M) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
        }
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, this.N, this.M, this.v));
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = View.class.getDeclaredField("mContentDescription");
            declaredField.setAccessible(true);
            declaredField.set(this, charSequence);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ba.adj2", "secon2des3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            super.setContentDescription(charSequence);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.ba.adj2", "secon2des3", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            super.setContentDescription(charSequence);
        }
    }

    public void setCurrentProgress(int i) {
        if (this.D != null && this.v != i) {
            int iMin = Math.min(this.M, Math.max(i, this.N));
            this.v = iMin;
            this.D.LIZLLL(iMin);
        }
        invalidate();
        sendAccessibilityEvent(4);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String string;
        String str;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.M - this.N);
        accessibilityEvent.setCurrentItemIndex(this.v);
        if (getTag() != null) {
            string = getTag().toString();
        } else {
            string = "";
        }
        if (this.v < 0) {
            str = "负";
        } else {
            str = " ";
        }
        if (this.N < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("实际效果，");
            sb.append(str);
            sb.append(Math.abs(this.v));
            sb.append("，");
            sb.append(string);
            setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        setContentDescription(string);
    }

    public final void LJFF(boolean z) {
        this.o.setColor(this.e);
        if (z) {
            this.o.setShadowLayer(C1621630sBy.LIZJ(1.0f), 0.0f, 0.0f, this.h);
        } else {
            this.o.clearShadowLayer();
        }
        this.p.setColor(this.f);
        if (z) {
            this.p.setShadowLayer(C1621630sBy.LIZJ(1.0f), 0.0f, 0.0f, this.h);
        } else {
            this.p.clearShadowLayer();
        }
        this.q.setColor(this.l);
        if (z) {
            this.q.setShadowLayer(C1621630sBy.LIZJ(3.0f), 0.0f, 0.0f, this.h);
        } else {
            this.q.clearShadowLayer();
        }
        this.s.setColor(this.e);
        this.f5758t.setColor(this.f5757m);
        this.u.setColor(this.e);
        setTextAlpha(this.W);
        this.R = false;
        if (g1 == null) {
            g1 = getResources().getDrawable(R.drawable.__res_0x7f086730);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String strValueOf;
        Paint paint;
        int i;
        Drawable drawable;
        super.onDraw(canvas);
        if (!this.B) {
            return;
        }
        int i2 = this.v;
        int i3 = this.N;
        float f = this.f5755J;
        float f2 = this.k;
        float f3 = ((i2 - i3) * f2) + f;
        float f4 = ((this.f5756O - i3) * f2) + f;
        float f5 = this.j;
        canvas.drawLine(f, f5, this.a - f, f5, this.p);
        if (this.P) {
            float f6 = this.f5755J;
            float f7 = this.j;
            canvas.drawLine(f6, f7, f3, f7, this.o);
        } else {
            float f8 = this.j;
            f3 = f3;
            canvas.drawLine(f3, f8, f4, f8, this.o);
        }
        int i4 = 255;
        this.q.setAlpha(255);
        this.s.setAlpha(255);
        this.u.setAlpha(255);
        this.f5758t.setAlpha(255);
        canvas.drawCircle(f3, this.j, this.H, this.q);
        Paint paint2 = this.r;
        if (paint2 != null) {
            canvas.drawCircle(f3, this.j, this.H + 4.0f, paint2);
        }
        int i5 = this.f5756O;
        int i6 = this.N;
        if (i5 >= i6 && i5 <= this.M && ((i6 != 0 || i5 != 0) && !this.H0)) {
            canvas.drawCircle(f4, this.j, this.n, this.s);
        }
        if (this.H0) {
            return;
        }
        int i7 = this.U;
        if (i7 == Integer.MIN_VALUE) {
            i7 = this.v;
        }
        if (this.P0 == 0.0f) {
            strValueOf = String.valueOf(i7);
        } else {
            strValueOf = this.L0;
            if (strValueOf == null) {
                strValueOf = "";
            }
        }
        if (!TextUtils.isEmpty(this.E) && !TextUtils.isEmpty(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.E);
            sb.append(" ");
            sb.append(strValueOf);
            this.x = StringBuilderCache.release(sb);
        } else {
            this.x = strValueOf;
        }
        if (TextUtils.isEmpty(this.x)) {
            return;
        }
        if (this.Q) {
            paint = this.u;
        } else {
            paint = this.f5758t;
        }
        Paint paint3 = this.f5758t;
        String str = this.x;
        paint3.getTextBounds(str, 0, str.length(), this.C);
        int iWidth = this.C.width();
        int iLIZJ = C1621630sBy.LIZJ(14.0f);
        if (this.Q) {
            i = this.i;
        } else {
            i = (int) f3;
        }
        int iLIZJ2 = (i - (iWidth / 2)) - C1621630sBy.LIZJ(1.0f);
        int i8 = (int) ((this.j - iLIZJ) - this.F);
        if (this.R) {
            drawable = null;
        } else {
            drawable = g1;
        }
        if (!this.Q && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int iMax = Math.max(iWidth, intrinsicWidth);
            float f9 = this.P0;
            if (f9 == 1.0f) {
                i4 = this.W;
                iMax += intrinsicWidth;
            } else if (f9 > 0.0f) {
                iMax = (int) (((int) (((iMax - intrinsicWidth) * f9) + r1)) + (intrinsicWidth * f9));
            } else {
                i4 = this.W;
            }
            float fLIZJ = this.j - C1621630sBy.LIZJ(57.0f);
            drawable.setAlpha(i4);
            drawable.setBounds(0, 0, iMax, drawable.getIntrinsicHeight());
            canvas.save();
            canvas.translate(i - (iMax / 2.0f), fLIZJ);
            drawable.draw(canvas);
            canvas.restore();
        }
        float f10 = this.P0;
        if (f10 > 0.0f && f10 < 1.0f) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (this.P0 * 255.0f));
            canvas.drawText(this.x, iLIZJ2, i8, paint);
            paint.setAlpha(alpha);
            return;
        }
        canvas.drawText(this.x, iLIZJ2, i8, paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1394740mI1 c1394740mI1;
        boolean z = true;
        if (this.A) {
            boolean z2 = false;
            if ((motionEvent.getAction() == 0 && (motionEvent.getX() < this.f5755J - this.d || motionEvent.getX() > C1621630sBy.LJJI() - (this.f5755J - this.d))) || (motionEvent.getAction() == 0 && Math.abs(motionEvent.getY() - this.j) > this.b - this.j)) {
                z = false;
            } else {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3 && (c1394740mI1 = this.D) != null) {
                                c1394740mI1.LIZ(this.v);
                            }
                        } else {
                            LJI();
                            setCurrentProgress(LIZJ((this.w - this.N) + ((int) ((motionEvent.getX() - this.y) / this.k))));
                        }
                    } else {
                        float x = motionEvent.getX();
                        if (this.z && Math.abs(x - this.y) <= C1621630sBy.LIZJ(3.0f)) {
                            int iLIZJ = LIZJ((int) ((x - this.f5755J) / this.k));
                            C1394740mI1 c1394740mI12 = this.D;
                            if (c1394740mI12 != null) {
                                this.v = iLIZJ;
                                c1394740mI12.LIZLLL(iLIZJ);
                                this.D.LIZ(iLIZJ);
                            }
                            int i = this.v;
                            this.A = false;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setTarget(this);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS6S0102000_29(i, iLIZJ, this, 0));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0mI2
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    this.a.A = true;
                                    super.onAnimationEnd(animator);
                                }
                            });
                            valueAnimatorOfFloat.setDuration(50L);
                            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                            valueAnimatorOfFloat.start();
                        } else {
                            C1394740mI1 c1394740mI13 = this.D;
                            if (c1394740mI13 != null) {
                                c1394740mI13.LIZ(this.v);
                            }
                        }
                    }
                } else {
                    LJI();
                    this.w = this.v;
                    float x2 = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x2 - (this.f5755J + ((this.v - this.N) * this.k))) <= this.c * 2.5d && Math.abs(y - this.j) <= this.c * 2.5d) {
                        z2 = true;
                    }
                    this.z = !z2;
                    float x3 = motionEvent.getX();
                    this.y = x3;
                    int iLIZJ2 = LIZJ((int) ((x3 - this.f5755J) / this.k));
                    if (this.v != iLIZJ2) {
                        this.v = iLIZJ2;
                        this.w = iLIZJ2;
                        C1394740mI1 c1394740mI14 = this.D;
                        if (c1394740mI14 != null) {
                            c1394740mI14.LIZLLL(iLIZJ2);
                        }
                        invalidate();
                    }
                }
                C1394740mI1 c1394740mI15 = this.D;
                if (c1394740mI15 != null) {
                    c1394740mI15.LIZIZ();
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ba.adj2", "com_bytedance_android_live_effect_base_AdjustPercentBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!isEnabled()) {
            return false;
        }
        if (i != 4096 && i != 8192) {
            if (i != 16908349) {
                return super.performAccessibilityAction(i, bundle);
            }
            if (Build.VERSION.SDK_INT < 24 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                return false;
            }
            setCurrentProgress((int) bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"));
            return true;
        }
        int iMax = Math.max(1, Math.round((this.M - this.N) / 20.0f));
        if (i == 8192) {
            iMax = -iMax;
        }
        setCurrentProgress(this.v + iMax);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0mI4] */
    public AdjustPercentBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int iLIZJ = C1621630sBy.LIZJ(4.0f);
        int iLIZJ2 = C1621630sBy.LIZJ(9.0f);
        this.c = iLIZJ2;
        int iLIZJ3 = C1621630sBy.LIZJ(2.0f);
        this.d = C1621630sBy.LIZJ(10.0f);
        this.n = iLIZJ3;
        this.A = true;
        this.B = false;
        this.C = new Rect();
        this.E = null;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = 0.0f;
        this.f5755J = C1621630sBy.LIZJ(40.0f);
        this.P = true;
        this.Q = false;
        this.T = true;
        this.U = Integer.MIN_VALUE;
        this.V = new RunnableC1394730mI0(this);
        this.W = 0;
        this.H0 = false;
        this.P0 = 0.1f;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdjustPercentBar_<init>_mHandler");
        this.V0 = transmitHandler;
        this.b1 = new Runnable() { // from class: X.0mI4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e5d, R.attr.__res_0x7f040e5e, R.attr.__res_0x7f040e60, R.attr.__res_0x7f040e65, R.attr.__res_0x7f040e66, R.attr.__res_0x7f040e7b, R.attr.__res_0x7f040e7c, R.attr.__res_0x7f040e7d, R.attr.__res_0x7f040e7e});
            String string = typedArrayObtainStyledAttributes.getString(5);
            this.E = string == null ? "" : string;
            typedArrayObtainStyledAttributes.getColor(6, ViewCompat.MEASURED_STATE_MASK);
            this.G = typedArrayObtainStyledAttributes.getDimension(8, C1621630sBy.LIZJ(14.0f));
            this.F = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.f5755J = typedArrayObtainStyledAttributes.getDimension(0, C1621630sBy.LIZJ(40.0f));
            this.H = typedArrayObtainStyledAttributes.getDimension(3, iLIZJ2);
            this.I = typedArrayObtainStyledAttributes.getDimension(2, iLIZJ);
            this.K = typedArrayObtainStyledAttributes.getInt(4, 1);
            this.f5757m = typedArrayObtainStyledAttributes.getColor(1, -1);
            typedArrayObtainStyledAttributes.recycle();
            setLayerType(1, null);
            this.e = -1;
            this.f = 1040187391;
            this.g = ViewCompat.MEASURED_STATE_MASK;
            this.h = 1073741824;
            C1621630sBy.LJ(R.color.transparent);
            this.l = C1621630sBy.LJFF("#ff4e33", -1);
            Paint paint = new Paint();
            this.o = paint;
            paint.setStyle(Paint.Style.FILL);
            this.o.setStrokeWidth(this.I);
            this.o.setStrokeCap(Paint.Cap.ROUND);
            this.o.setAntiAlias(true);
            Paint paint2 = new Paint();
            this.p = paint2;
            paint2.setStyle(Paint.Style.FILL);
            this.p.setStrokeWidth(this.I);
            this.p.setStrokeCap(Paint.Cap.ROUND);
            this.p.setAntiAlias(true);
            Paint paint3 = new Paint();
            this.q = paint3;
            paint3.setStyle(Paint.Style.FILL);
            this.q.setAntiAlias(true);
            Paint paint4 = new Paint();
            this.s = paint4;
            paint4.setStyle(Paint.Style.FILL);
            this.s.setAntiAlias(true);
            Paint paint5 = new Paint();
            this.f5758t = paint5;
            paint5.setTextSize(this.G);
            this.f5758t.setAntiAlias(true);
            Paint paint6 = new Paint();
            this.u = paint6;
            paint6.setTextSize(this.G);
            this.u.setAntiAlias(true);
            LJFF(true);
            setImportantForAccessibility(1);
            setFocusable(true);
            setFocusableInTouchMode(true);
            setClickable(true);
            if (Build.VERSION.SDK_INT >= 26) {
                setFocusedByDefault(true);
            }
        }
    }

    public final void LIZIZ(int i, int i2, int i3) {
        this.e = i;
        this.f = i2;
        this.l = i3;
        LJFF(false);
    }

    public final void LIZLLL(int i, int i2, int i3, boolean z) {
        this.M = i;
        this.N = i2;
        if (i3 <= i && i3 >= i2) {
            this.f5756O = i3;
        } else {
            this.f5756O = i;
        }
        this.L = i - i2;
        this.P = z;
        if (this.a > 0 && this.b > 0) {
            LJ();
        }
        invalidate();
        this.L0 = null;
        this.P0 = 0.0f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b != getMeasuredHeight() || this.a != getMeasuredWidth()) {
            this.a = getMeasuredWidth();
            this.b = getMeasuredHeight();
            LJ();
        }
    }
}
