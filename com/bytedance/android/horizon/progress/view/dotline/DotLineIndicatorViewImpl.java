package com.bytedance.android.horizon.progress.view.dotline;

import X.AbstractC2359191HGo;
import X.C1664120tIV;
import X.C2359181HGn;
import X.C975510bNq;
import Y.AUListenerS10S0100001_51;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes48.dex */
public final class DotLineIndicatorViewImpl extends AbstractC2359191HGo<View> {
    public static final C975510bNq LJIIJ = new C975510bNq();
    public int LIZIZ;
    public int LIZJ;
    public float LIZLLL;
    public float LJ;
    public final Map<Integer, Integer> LJFF;
    public final Paint LJI;
    public final Paint LJII;
    public final RectF LJIIIIZZ;
    public final RectF LJIIIZ;

    public enum SizeType {
        BIG,
        MID,
        SMALL
    }

    public final int LJ() {
        return LIZJ(8);
    }

    public final int LJFF() {
        return LIZJ(9);
    }

    public final int LJI() {
        return LIZJ(11);
    }

    public final int LJII() {
        return LIZJ(16);
    }

    public final float LJIIIZ() {
        return this.LIZJ + this.LIZLLL;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ > LIZJ(15)) {
            return true;
        }
        return false;
    }

    public final int LJIIJJI() {
        return (RangesKt___RangesKt.coerceAtLeast(this.LIZIZ - 1, 0) * LJFF()) + LIZJ(7) + (LJ() * 2);
    }

    public final int LJIIJ() {
        return (LIZJ(25) * 2) + Math.max(LJIILIIL(SizeType.BIG), Math.max(LJIILIIL(SizeType.MID), LJIILIIL(SizeType.SMALL)));
    }

    public final int LIZJ(int i) {
        Integer num = this.LJFF.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int LJIIL(SizeType sizeType) {
        int i = C2359181HGn.LIZLLL[sizeType.ordinal()];
        int i2 = 3;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = 21;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = 10;
            }
        }
        return LIZJ(i2);
    }

    public final int LJIILIIL(SizeType sizeType) {
        int i;
        int i2 = C2359181HGn.LIZ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 22;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 12;
            }
        } else {
            i = 4;
        }
        return LIZJ(i);
    }

    public final int LJIILJJIL(SizeType sizeType) {
        int i;
        int i2 = C2359181HGn.LIZJ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 23;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 13;
            }
        } else {
            i = 5;
        }
        return LIZJ(i);
    }

    public final int LJIILL(SizeType sizeType) {
        int i;
        int i2 = C2359181HGn.LIZIZ[sizeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 24;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 14;
            }
        } else {
            i = 6;
        }
        return LIZJ(i);
    }

    public final float LJIIIIZZ(int i) {
        boolean z;
        int iLIZJ;
        int iLIZJ2;
        float f = i;
        float fLJFF = (LJFF() * f) + LJ();
        if (this.LIZLLL == ((int) r1)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f > LJIIIZ()) {
                iLIZJ2 = LIZJ(7);
            } else {
                C975510bNq c975510bNq = LJIIJ;
                float fLJIIIZ = LJIIIZ();
                c975510bNq.getClass();
                if (i != C975510bNq.LJ(fLJIIIZ)) {
                    return fLJFF;
                }
                iLIZJ2 = LIZJ(7) / 2;
            }
            return fLJFF + iLIZJ2;
        }
        C975510bNq c975510bNq2 = LJIIJ;
        float fLJIIIZ2 = LJIIIZ();
        c975510bNq2.getClass();
        if (i > C975510bNq.LIZLLL(fLJIIIZ2)) {
            iLIZJ = LIZJ(7);
        } else {
            if (i < C975510bNq.LJ(LJIIIZ())) {
                return fLJFF;
            }
            if (i == C975510bNq.LJ(LJIIIZ())) {
                return C975510bNq.LIZIZ((LIZJ(7) / 2) + fLJFF, fLJFF, C975510bNq.LIZJ(this.LIZLLL));
            }
            if (i == C975510bNq.LIZLLL(LJIIIZ())) {
                return C975510bNq.LIZIZ(LIZJ(7) + fLJFF, fLJFF + (LIZJ(7) / 2), C975510bNq.LIZJ(this.LIZLLL));
            }
            iLIZJ = LIZJ(7) / 2;
        }
        return fLJFF + iLIZJ;
    }

    public final void LIZIZ(int i, Canvas canvas) {
        int iSave = canvas.save();
        try {
            canvas.translate(LJIIIIZZ(i), 0.0f);
            ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(this, 5);
            C975510bNq c975510bNq = LJIIJ;
            float fLJIILLIIL = LJIILLIIL(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975510bNq), aLambdaS935S0100000_51);
            float fLJIILLIIL2 = LJIILLIIL(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975510bNq), new ALambdaS935S0100000_51(this, 3));
            float f = 2;
            LIZ((-fLJIILLIIL) / f, (-fLJIILLIIL2) / f, fLJIILLIIL / f, fLJIILLIIL2 / f, LJIILLIIL(i, new DotLineIndicatorViewImpl$realIndexToAttr$1(c975510bNq), new ALambdaS935S0100000_51(this, 4)), LJIILLIIL(i, new DotLineIndicatorViewImpl$realIndexToColor$1(c975510bNq), new ALambdaS935S0100000_51(this, 2)), canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void LJIIZILJ(int i, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "owner.animate()");
        viewPropertyAnimatorAnimate.cancel();
        int i2 = this.LIZJ;
        this.LIZJ = i;
        this.LIZ.invalidate();
        if (!z) {
            this.LIZLLL = 0.0f;
            this.LIZ.invalidate();
            return;
        }
        this.LIZLLL += i2 - i;
        this.LIZ.invalidate();
        float f = this.LIZLLL;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate2, "owner.animate()");
        viewPropertyAnimatorAnimate2.setDuration(LIZJ(0)).setUpdateListener(new AUListenerS10S0100001_51(this, f, 0)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotLineIndicatorViewImpl(View owner, AttributeSet attributeSet) {
        Integer numValueOf;
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LJFF = new LinkedHashMap();
        this.LJI = new Paint();
        this.LJII = new Paint();
        this.LJIIIIZZ = new RectF();
        this.LJIIIZ = new RectF();
        if (attributeSet != null) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "owner.context");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04012e, R.attr.__res_0x7f0401cd, R.attr.__res_0x7f0401d0, R.attr.__res_0x7f04020b, R.attr.__res_0x7f040210, R.attr.__res_0x7f040211, R.attr.__res_0x7f040212, R.attr.__res_0x7f0404dc, R.attr.__res_0x7f040662, R.attr.__res_0x7f040711, R.attr.__res_0x7f040906, R.attr.__res_0x7f040907, R.attr.__res_0x7f040908, R.attr.__res_0x7f040909, R.attr.__res_0x7f04090a, R.attr.__res_0x7f040957, R.attr.__res_0x7f040a0a, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c19, R.attr.__res_0x7f040c1a, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c66, R.attr.__res_0x7f040c6b, R.attr.__res_0x7f040c6c, R.attr.__res_0x7f040c6e, R.attr.__res_0x7f040eea});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.DotLineIndicatorView)");
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(index);
                if (typedValuePeekValue != null) {
                    numValueOf = Integer.valueOf(typedValuePeekValue.type);
                    if (numValueOf != null && numValueOf.intValue() == 5) {
                        this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0)));
                    }
                } else {
                    numValueOf = null;
                }
                IntRange intRange = new IntRange(28, 31);
                if (numValueOf != null) {
                    if (intRange.contains(numValueOf.intValue())) {
                        this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0)));
                    } else if (numValueOf.intValue() == 16) {
                        this.LJFF.put(Integer.valueOf(index), Integer.valueOf(typedArrayObtainStyledAttributes.getInt(index, 0)));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (Color.alpha(LIZJ(17)) != 0 && LIZJ(20) != 0) {
                this.LJI.setShadowLayer(LIZJ(20), LIZJ(18), LIZJ(19), LIZJ(17));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL(int r13, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Float, java.lang.Integer> r14, kotlin.jvm.functions.Function1<? super com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorViewImpl.SizeType, java.lang.Integer> r15) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorViewImpl.LJIILLIIL(int, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1):int");
    }

    public final void LIZ(float f, float f2, float f3, float f4, float f5, int i, Canvas canvas) {
        this.LJI.setColor(i);
        this.LJIIIIZZ.set(f, f2, f3, f4);
        int iLIZJ = LIZJ(2);
        if (Color.alpha(LIZJ(1)) != 0 && iLIZJ != 0) {
            RectF rectF = this.LJIIIZ;
            RectF rectF2 = this.LJIIIIZZ;
            float f6 = iLIZJ;
            rectF.set(rectF2.left - f6, rectF2.top - f6, rectF2.right + f6, rectF2.bottom + f6);
            float f7 = f5 + f6;
            this.LJII.setColor(LIZJ(1));
            RectF rectF3 = this.LJIIIZ;
            RectF rectF4 = this.LJIIIIZZ;
            Paint paint = this.LJII;
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    canvas.drawDoubleRoundRect(rectF3, f7, f7, rectF4, f5, f5, paint);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.hor.progress.v.dot.dot1", "drarin", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1664120tIV.LIZ.getClass();
                        ALog.e("DotLineIndicator drawRing", thM1869exceptionOrNullimpl);
                    }
                }
            } else {
                canvas.drawRoundRect(rectF3, f7, f7, paint);
            }
        }
        canvas.drawRoundRect(this.LJIIIIZZ, f5, f5, this.LJI);
    }
}
