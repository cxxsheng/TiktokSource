package com.bytedance.android.horizon.progress.view.dotline;

import X.C0XNL;
import X.C975510bNq;
import X.InterfaceC1076310e0Q;
import X.InterfaceC1661340tE1;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorViewImpl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes48.dex */
public final class DotLineIndicatorView extends View implements InterfaceC1661340tE1 {
    public final DotLineIndicatorViewImpl a;

    public int getPosition() {
        return 0;
    }

    @Override // X.InterfaceC1661340tE1
    public View getRealView() {
        return this;
    }

    @Override // X.InterfaceC1661340tE1
    public final void hB(int i, float f, boolean z, long j) {
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1661340tE1
    public final void reset() {
        this.a.LJIIZILJ(0, false);
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.a.LJIIZILJ(i, true);
    }

    @Override // X.InterfaceC1661340tE1
    public void setPosition(int i) {
        this.a.LJIIZILJ(i, true);
    }

    public void setProgressBarGestureListener(InterfaceC1076310e0Q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1661340tE1
    public final void show(int i) {
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = this.a;
        dotLineIndicatorViewImpl.LIZIZ = i;
        dotLineIndicatorViewImpl.LJ = 0.0f;
        dotLineIndicatorViewImpl.LIZ.requestLayout();
        dotLineIndicatorViewImpl.LIZ.invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.hor.progress.v.dot.DotLineIndicatorView", "com_bytedance_android_horizon_progress_view_dotline_DotLineIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float fLJIILL;
        float fLJIILIIL;
        float fLJIILJJIL;
        int iLJIIL;
        DotLineIndicatorViewImpl.SizeType sizeType;
        DotLineIndicatorViewImpl.SizeType sizeType2;
        super.onDraw(canvas);
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = this.a;
        if (canvas == null) {
            dotLineIndicatorViewImpl.getClass();
            return;
        }
        float f2 = dotLineIndicatorViewImpl.LIZIZ - 1.0f;
        float fLJIIIZ = dotLineIndicatorViewImpl.LJIIIZ();
        int i = 2;
        if (fLJIIIZ >= 0.0f && fLJIIIZ <= f2) {
            if (dotLineIndicatorViewImpl.LIZ.getWidth() >= dotLineIndicatorViewImpl.LJIIJJI()) {
                dotLineIndicatorViewImpl.LJ = 0.0f;
            } else {
                float fLJIIIZ2 = (dotLineIndicatorViewImpl.LJIIIZ() * dotLineIndicatorViewImpl.LJFF()) + (dotLineIndicatorViewImpl.LIZJ(7) / 2) + dotLineIndicatorViewImpl.LJ();
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((fLJIIIZ2 - (dotLineIndicatorViewImpl.LJII() * dotLineIndicatorViewImpl.LJFF())) - (dotLineIndicatorViewImpl.LIZJ(7) / 2)) - dotLineIndicatorViewImpl.LJ(), 0.0f);
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fLJIIIZ2 + (dotLineIndicatorViewImpl.LJII() * dotLineIndicatorViewImpl.LJFF()) + (dotLineIndicatorViewImpl.LIZJ(7) / 2) + dotLineIndicatorViewImpl.LJ(), dotLineIndicatorViewImpl.LJIIJJI());
                int iLJIIJJI = (dotLineIndicatorViewImpl.LJIIJJI() - dotLineIndicatorViewImpl.LIZ.getWidth()) / 2;
                int width = dotLineIndicatorViewImpl.LIZ.getWidth() + iLJIIJJI;
                float f3 = iLJIIJJI;
                if (dotLineIndicatorViewImpl.LJ + fCoerceAtLeast < f3) {
                    dotLineIndicatorViewImpl.LJ = f3 - fCoerceAtLeast;
                }
                float f4 = width;
                if (dotLineIndicatorViewImpl.LJ + fCoerceAtMost > f4) {
                    dotLineIndicatorViewImpl.LJ = f4 - fCoerceAtMost;
                }
            }
            int iSave = canvas.save();
            try {
                float f5 = 2;
                canvas.translate(((dotLineIndicatorViewImpl.LIZ.getWidth() / f5) - (dotLineIndicatorViewImpl.LJIIJJI() / 2)) + dotLineIndicatorViewImpl.LJ, canvas.getHeight() / f5);
                int i2 = dotLineIndicatorViewImpl.LIZIZ;
                for (int i3 = 0; i3 < i2; i3++) {
                    dotLineIndicatorViewImpl.LIZIZ(i3, canvas);
                }
                return;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(dotLineIndicatorViewImpl.LIZIZ, dotLineIndicatorViewImpl.LIZJ(15));
        C975510bNq c975510bNq = DotLineIndicatorViewImpl.LJIIJ;
        float f6 = dotLineIndicatorViewImpl.LIZLLL;
        c975510bNq.getClass();
        float fLIZJ = C975510bNq.LIZJ(f6);
        for (int i4 = 0; i4 < iCoerceAtMost; i4++) {
            if (i4 == 0) {
                int iLJ = dotLineIndicatorViewImpl.LJ();
                int iLIZJ = (dotLineIndicatorViewImpl.LIZJ(7) / i) + iLJ;
                DotLineIndicatorViewImpl.LJIIJ.getClass();
                f = (int) ((iLJ * (1 - fLIZJ)) + (iLIZJ * fLIZJ));
                if (!dotLineIndicatorViewImpl.LIZLLL()) {
                    sizeType2 = DotLineIndicatorViewImpl.SizeType.MID;
                } else {
                    sizeType2 = DotLineIndicatorViewImpl.SizeType.SMALL;
                }
                int iLJIILL = dotLineIndicatorViewImpl.LJIILL(sizeType2);
                int iLJIILIIL = dotLineIndicatorViewImpl.LJIILIIL(sizeType2);
                int iLJIILJJIL = dotLineIndicatorViewImpl.LJIILJJIL(sizeType2);
                int iLJIIL2 = dotLineIndicatorViewImpl.LJIIL(sizeType2);
                DotLineIndicatorViewImpl.SizeType sizeType3 = DotLineIndicatorViewImpl.SizeType.BIG;
                int iLJIILL2 = dotLineIndicatorViewImpl.LJIILL(sizeType3);
                int iLJIILIIL2 = dotLineIndicatorViewImpl.LJIILIIL(sizeType3);
                int iLJIILJJIL2 = dotLineIndicatorViewImpl.LJIILJJIL(sizeType3);
                int iLJIIL3 = dotLineIndicatorViewImpl.LJIIL(sizeType3);
                fLJIILL = C975510bNq.LIZIZ(iLJIILL, iLJIILL2, fLIZJ);
                fLJIILIIL = C975510bNq.LIZIZ(iLJIILIIL, iLJIILIIL2, fLIZJ);
                fLJIILJJIL = C975510bNq.LIZIZ(iLJIILJJIL, iLJIILJJIL2, fLIZJ);
                iLJIIL = C975510bNq.LIZ(fLIZJ, iLJIIL2, iLJIIL3);
            } else if (i4 == iCoerceAtMost - 1) {
                int iLJ2 = dotLineIndicatorViewImpl.LJ() + (dotLineIndicatorViewImpl.LJFF() * i4) + (dotLineIndicatorViewImpl.LIZJ(7) / i);
                int iLIZJ2 = (dotLineIndicatorViewImpl.LIZJ(7) / i) + iLJ2;
                DotLineIndicatorViewImpl.LJIIJ.getClass();
                f = (int) ((iLJ2 * (1 - fLIZJ)) + (iLIZJ2 * fLIZJ));
                DotLineIndicatorViewImpl.SizeType sizeType4 = DotLineIndicatorViewImpl.SizeType.BIG;
                int iLJIILL3 = dotLineIndicatorViewImpl.LJIILL(sizeType4);
                int iLJIILIIL3 = dotLineIndicatorViewImpl.LJIILIIL(sizeType4);
                int iLJIILJJIL3 = dotLineIndicatorViewImpl.LJIILJJIL(sizeType4);
                int iLJIIL4 = dotLineIndicatorViewImpl.LJIIL(sizeType4);
                if (!dotLineIndicatorViewImpl.LIZLLL()) {
                    sizeType = DotLineIndicatorViewImpl.SizeType.MID;
                } else {
                    sizeType = DotLineIndicatorViewImpl.SizeType.SMALL;
                }
                int iLJIILL4 = dotLineIndicatorViewImpl.LJIILL(sizeType);
                int iLJIILIIL4 = dotLineIndicatorViewImpl.LJIILIIL(sizeType);
                int iLJIILJJIL4 = dotLineIndicatorViewImpl.LJIILJJIL(sizeType);
                int iLJIIL5 = dotLineIndicatorViewImpl.LJIIL(sizeType);
                fLJIILL = C975510bNq.LIZIZ(iLJIILL3, iLJIILL4, fLIZJ);
                fLJIILIIL = C975510bNq.LIZIZ(iLJIILIIL3, iLJIILIIL4, fLIZJ);
                fLJIILJJIL = C975510bNq.LIZIZ(iLJIILJJIL3, iLJIILJJIL4, fLIZJ);
                iLJIIL = C975510bNq.LIZ(fLIZJ, iLJIIL4, iLJIIL5);
            } else {
                int iLJ3 = dotLineIndicatorViewImpl.LJ() + (dotLineIndicatorViewImpl.LJFF() * i4);
                int iLIZJ3 = dotLineIndicatorViewImpl.LIZJ(7) + iLJ3;
                DotLineIndicatorViewImpl.LJIIJ.getClass();
                f = (int) ((iLJ3 * (1 - fLIZJ)) + (iLIZJ3 * fLIZJ));
                DotLineIndicatorViewImpl.SizeType sizeType5 = DotLineIndicatorViewImpl.SizeType.MID;
                fLJIILL = dotLineIndicatorViewImpl.LJIILL(sizeType5);
                fLJIILIIL = dotLineIndicatorViewImpl.LJIILIIL(sizeType5);
                fLJIILJJIL = dotLineIndicatorViewImpl.LJIILJJIL(sizeType5);
                iLJIIL = dotLineIndicatorViewImpl.LJIIL(sizeType5);
            }
            i = 2;
            float f7 = 2;
            float f8 = fLJIILL / f7;
            float f9 = fLJIILIIL / f7;
            dotLineIndicatorViewImpl.LIZ(f - f8, (dotLineIndicatorViewImpl.LJIIJ() / f7) - f9, f8 + f, f9 + (dotLineIndicatorViewImpl.LJIIJ() / f7), fLJIILJJIL, iLJIIL, canvas);
        }
    }

    /* renamed from: com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorView$onMeasure$2, reason: invalid class name */
    /* loaded from: classes24.dex */
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
        public AnonymousClass2(DotLineIndicatorView dotLineIndicatorView) {
            super(2, dotLineIndicatorView, DotLineIndicatorView.class, "setMeasuredDimension", "setMeasuredDimension(II)V", 0);
        }

        public final void invoke(int i, int i2) {
            ((DotLineIndicatorView) this.receiver).setMeasuredDimension(i, i2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    public DotLineIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = new DotLineIndicatorViewImpl(this, attributeSet);
        this.a = dotLineIndicatorViewImpl;
        dotLineIndicatorViewImpl.LJIIZILJ(0, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = this.a;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        dotLineIndicatorViewImpl.getClass();
        anonymousClass2.invoke(Integer.valueOf(View.resolveSizeAndState((RangesKt___RangesKt.coerceAtLeast(Math.min(dotLineIndicatorViewImpl.LIZJ(15), dotLineIndicatorViewImpl.LIZIZ) - 1, 0) * dotLineIndicatorViewImpl.LJFF()) + dotLineIndicatorViewImpl.LIZJ(7) + (dotLineIndicatorViewImpl.LJ() * 2), i, 0)), Integer.valueOf(View.resolveSizeAndState(dotLineIndicatorViewImpl.LJIIJ(), i2, 0)));
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        DotLineIndicatorViewImpl dotLineIndicatorViewImpl = this.a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = dotLineIndicatorViewImpl.LIZ.animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "owner.animate()");
        viewPropertyAnimatorAnimate.cancel();
        dotLineIndicatorViewImpl.LIZJ = i;
        dotLineIndicatorViewImpl.LIZ.invalidate();
        dotLineIndicatorViewImpl.LIZLLL = f;
        dotLineIndicatorViewImpl.LIZ.invalidate();
    }
}
