package X;

import Y.ARunnableS345S0100000_8;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0FMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393150FMw extends View {
    public static final int[] f = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] g = new int[0];
    public C393160FMx a;
    public Boolean b;
    public Long c;
    public Runnable d;
    public Function0<Unit> e;

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    public final void LIZLLL() {
        setRippleState(false);
    }

    public final void LIZIZ() {
        this.e = null;
        Runnable runnable = this.d;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
            Runnable runnable2 = this.d;
            Intrinsics.checkNotNull(runnable2);
            runnable2.run();
        } else {
            C393160FMx c393160FMx = this.a;
            if (c393160FMx != null) {
                c393160FMx.setState(g);
            }
        }
        C393160FMx c393160FMx2 = this.a;
        if (c393160FMx2 == null) {
            return;
        }
        c393160FMx2.setVisible(false, false);
        unscheduleDrawable(c393160FMx2);
    }

    public C393150FMw(Context context) {
        super(context);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void setRippleState$lambda$2(C393150FMw c393150FMw) {
        C393160FMx c393160FMx = c393150FMw.a;
        if (c393160FMx != null) {
            c393160FMx.setState(g);
        }
        c393150FMw.d = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setRippleState(boolean z) {
        long jLongValue;
        int[] iArr;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.d;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
            runnable.run();
        }
        Long l = this.c;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentAnimationTimeMillis - jLongValue;
        if (!z) {
            if (j < 5) {
                ARunnableS345S0100000_8 aRunnableS345S0100000_8 = new ARunnableS345S0100000_8(this, 0);
                this.d = aRunnableS345S0100000_8;
                TimonTransmit.android_view_View_postDelayed(this, aRunnableS345S0100000_8, 50L);
                this.c = Long.valueOf(jCurrentAnimationTimeMillis);
            }
            iArr = g;
        } else {
            iArr = f;
        }
        C393160FMx c393160FMx = this.a;
        if (c393160FMx != null) {
            c393160FMx.setState(iArr);
        }
        this.c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public final void LJ(int i, float f2, long j, long j2) {
        C393160FMx c393160FMx = this.a;
        if (c393160FMx == null) {
            return;
        }
        Integer num = c393160FMx.c;
        if (num == null || num.intValue() != i) {
            c393160FMx.c = Integer.valueOf(i);
            C393170FMy.LIZ.LIZ(c393160FMx, i);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f2 *= 2;
        }
        long jLIZIZ = C0FBA.LIZIZ(j2, RangesKt___RangesKt.coerceAtMost(f2, 1.0f));
        C0FBA c0fba = c393160FMx.b;
        if (c0fba == null || !ULong.m2047equalsimpl0(c0fba.LIZ, jLIZIZ)) {
            c393160FMx.b = new C0FBA(jLIZIZ);
            c393160FMx.setColor(ColorStateList.valueOf(C0FB9.LJII(jLIZIZ)));
        }
        Rect rect = new Rect(0, 0, MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(j)), MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        c393160FMx.setBounds(rect);
    }

    public final void LIZ(C371010EZs c371010EZs, boolean z, long j, int i, long j2, float f2, Function0<Unit> function0) {
        if (this.a == null || !Intrinsics.areEqual(Boolean.valueOf(z), this.b)) {
            C393160FMx c393160FMx = new C393160FMx(z);
            setBackground(c393160FMx);
            this.a = c393160FMx;
            this.b = Boolean.valueOf(z);
        }
        C393160FMx c393160FMx2 = this.a;
        Intrinsics.checkNotNull(c393160FMx2);
        this.e = function0;
        LJ(i, f2, j, j2);
        if (z) {
            c393160FMx2.setHotspot(C0EYM.LIZLLL(c371010EZs.LIZ), C0EYM.LJ(c371010EZs.LIZ));
        } else {
            c393160FMx2.setHotspot(c393160FMx2.getBounds().centerX(), c393160FMx2.getBounds().centerY());
        }
        setRippleState(true);
    }
}
