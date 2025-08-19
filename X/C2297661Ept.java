package X;

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.MovementMethod;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewParent;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Ept, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297661Ept implements MovementMethod {
    public float LIZ;
    public C2297571Epk LIZIZ;
    public VelocityTracker LIZJ;
    public final C2297691Epw LIZLLL;
    public final float LJ;
    public final int LJFF;
    public boolean LJI;
    public float LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final MovementMethod LJIIJJI;
    public final boolean LJIIL;

    @Override // android.text.method.MovementMethod
    public final boolean canSelectArbitrarily() {
        return this.LJIIJJI.canSelectArbitrarily();
    }

    @Override // android.text.method.MovementMethod
    public final void initialize(TextView textView, Spannable spannable) {
        this.LJIIJJI.initialize(textView, spannable);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onGenericMotionEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.LJIIJJI.onGenericMotionEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyDown(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.LJIIJJI.onKeyDown(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyOther(TextView textView, Spannable spannable, KeyEvent keyEvent) {
        return this.LJIIJJI.onKeyOther(textView, spannable, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onKeyUp(TextView textView, Spannable spannable, int i, KeyEvent keyEvent) {
        return this.LJIIJJI.onKeyUp(textView, spannable, i, keyEvent);
    }

    @Override // android.text.method.MovementMethod
    public final void onTakeFocus(TextView textView, Spannable spannable, int i) {
        this.LJIIJJI.onTakeFocus(textView, spannable, i);
    }

    @Override // android.text.method.MovementMethod
    public final boolean onTrackballEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        return this.LJIIJJI.onTrackballEvent(textView, spannable, motionEvent);
    }

    public final void LIZ(final TextView textView, MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        boolean z;
        boolean z2;
        ViewParent parent3;
        int offsetForHorizontal;
        Object[] spans;
        int actionMasked = motionEvent.getActionMasked();
        C2297571Epk c2297571Epk = null;
        int iRoundToInt = 0;
        if (actionMasked == 0) {
            this.LJI = true;
            this.LJII = motionEvent.getX();
            this.LJIIIIZZ = motionEvent.getY();
            C2297691Epw c2297691Epw = this.LIZLLL;
            if (c2297691Epw != null) {
                ValueAnimator valueAnimator = c2297691Epw.LIZ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                c2297691Epw.LIZ = null;
                c2297691Epw.LIZIZ.abortAnimation();
            }
            float x = motionEvent.getX();
            float totalPaddingLeft = (x - textView.getTotalPaddingLeft()) + textView.getScrollX();
            float y = (motionEvent.getY() - textView.getTotalPaddingTop()) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
            Layout layout = textView.getLayout();
            CharSequence text = textView.getText();
            if (layout != null && (text instanceof Spanned) && (spans = ((Spanned) text).getSpans((offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) y), totalPaddingLeft)), offsetForHorizontal, C2297571Epk.class)) != null) {
                c2297571Epk = (C2297571Epk) ArraysKt___ArraysKt.firstOrNull(spans);
            }
            this.LIZIZ = c2297571Epk;
            if (c2297571Epk != null) {
                if (c2297571Epk.LIZIZ > 0.0f && (parent3 = textView.getParent()) != null) {
                    parent3.requestDisallowInterceptTouchEvent(true);
                }
                if (Math.abs(c2297571Epk.LIZ) >= c2297571Epk.LIZIZ && c2297571Epk.LIZJ == 0.0f) {
                    z = false;
                } else {
                    z = true;
                }
                this.LJIIIZ = z;
                if (c2297571Epk.LIZ >= 0 && c2297571Epk.LIZJ == 0.0f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.LJIIJ = z2;
                VelocityTracker velocityTracker = this.LIZJ;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                } else {
                    this.LIZJ = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker2 = this.LIZJ;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else {
            C2297571Epk c2297571Epk2 = this.LIZIZ;
            if (c2297571Epk2 != null && c2297571Epk2.LIZIZ > 0.0f) {
                float fAbs = Math.abs(motionEvent.getX() - this.LJII);
                if (this.LJI && fAbs > this.LJFF) {
                    textView.cancelLongPress();
                    this.LJI = false;
                }
                float fAbs2 = Math.abs(motionEvent.getY() - this.LJIIIIZZ);
                if (fAbs2 > fAbs && fAbs2 > this.LJFF && (parent2 = textView.getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                if (fAbs > fAbs2 && fAbs > this.LJFF) {
                    if (this.LJIIL && (((motionEvent.getX() > this.LJII && !this.LJIIJ) || (motionEvent.getX() < this.LJII && !this.LJIIIZ)) && (parent = textView.getParent()) != null)) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    float x2 = c2297571Epk2.LIZ + (motionEvent.getX() - this.LIZ);
                    float f = c2297571Epk2.LIZIZ;
                    c2297571Epk2.LIZ = Math.max((-f) - (Math.abs(f) * c2297571Epk2.LIZJ), Math.min(Math.abs(c2297571Epk2.LIZIZ) * c2297571Epk2.LIZJ, x2));
                    ViewCompat.postInvalidateOnAnimation(textView);
                }
                VelocityTracker velocityTracker3 = this.LIZJ;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
            if (actionMasked == 1 || actionMasked == 3) {
                final C2297571Epk c2297571Epk3 = this.LIZIZ;
                if (c2297571Epk3 != null) {
                    VelocityTracker velocityTracker4 = this.LIZJ;
                    if (velocityTracker4 != null) {
                        velocityTracker4.computeCurrentVelocity(1000, this.LJ);
                    }
                    try {
                        VelocityTracker velocityTracker5 = this.LIZJ;
                        if (velocityTracker5 != null) {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(velocityTracker5.getXVelocity());
                        }
                    } catch (Exception unused) {
                    }
                    final C2297691Epw c2297691Epw2 = this.LIZLLL;
                    if (c2297691Epw2 != null) {
                        OverScroller overScroller = c2297691Epw2.LIZIZ;
                        int i = (int) c2297571Epk3.LIZ;
                        float f2 = c2297571Epk3.LIZIZ;
                        overScroller.fling(i, 0, iRoundToInt, 0, -((int) f2), 0, 0, 0, (int) (Math.abs(f2) * c2297571Epk3.LIZJ), 0);
                        ValueAnimator valueAnimator2 = c2297691Epw2.LIZ;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator anim = ValueAnimator.ofFloat(0.0f, 1.0f);
                        Intrinsics.checkExpressionValueIsNotNull(anim, "anim");
                        anim.setDuration(Long.MAX_VALUE);
                        anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1Eps
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                if (c2297691Epw2.LIZIZ.computeScrollOffset()) {
                                    C2297571Epk c2297571Epk4 = c2297571Epk3;
                                    float currX = c2297691Epw2.LIZIZ.getCurrX();
                                    float f3 = c2297571Epk4.LIZIZ;
                                    c2297571Epk4.LIZ = Math.max((-f3) - (Math.abs(f3) * c2297571Epk4.LIZJ), Math.min(Math.abs(c2297571Epk4.LIZIZ) * c2297571Epk4.LIZJ, currX));
                                    ViewCompat.postInvalidateOnAnimation(textView);
                                    return;
                                }
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                if (it.getAnimatedFraction() >= 1.0f) {
                                    return;
                                }
                                it.end();
                            }
                        });
                        anim.start();
                        c2297691Epw2.LIZ = anim;
                    }
                }
                this.LIZIZ = null;
                VelocityTracker velocityTracker6 = this.LIZJ;
                if (velocityTracker6 != null) {
                    velocityTracker6.recycle();
                }
                this.LIZJ = null;
            }
        }
        this.LIZ = motionEvent.getX();
    }

    @Override // android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        try {
            LIZ(textView, motionEvent);
        } catch (Exception unused) {
        }
        return this.LJIIJJI.onTouchEvent(textView, spannable, motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2297661Ept(android.content.Context r6, X.C2297671Epu r7, boolean r8) {
        /*
            r5 = this;
            r5.<init>()
            r5.LJIIJJI = r7
            r5.LJIIL = r8
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r4 = android.os.Build.BRAND
            java.lang.String r3 = android.os.Build.MODEL
            java.lang.String r1 = "Xiaomi"
            r2 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r2)
            if (r0 != 0) goto L3d
            boolean r0 = kotlin.text.StringsKt.equals(r4, r1, r2)
            if (r0 != 0) goto L3d
            java.lang.String r1 = "Redmi"
            boolean r0 = kotlin.text.StringsKt.equals(r4, r1, r2)
            if (r0 != 0) goto L3d
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            java.lang.String r0 = "Mi"
            boolean r0 = kotlin.text.StringsKt.startsWith(r3, r0, r2)
            if (r0 != 0) goto L3d
            boolean r0 = kotlin.text.StringsKt.startsWith(r3, r1, r2)
            if (r0 != 0) goto L3d
            X.1Epw r0 = new X.1Epw     // Catch: java.lang.Exception -> L3d
            r0.<init>(r6)     // Catch: java.lang.Exception -> L3d
            goto L3e
        L3d:
            r0 = 0
        L3e:
            r5.LIZLLL = r0
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r6)
            java.lang.String r1 = "ViewConfiguration.get(context)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getScaledMaximumFlingVelocity()
            float r0 = (float) r0
            r5.LJ = r0
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r6)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getScaledTouchSlop()
            r5.LJFF = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2297661Ept.<init>(android.content.Context, X.1Epu, boolean):void");
    }
}
