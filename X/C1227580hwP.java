package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import t.TimonTransmit;

/* renamed from: X.0hwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227580hwP implements InterfaceC1228050hxA {
    public static final InterpolatorC1227610hwS LJJIIJ = new Interpolator() { // from class: X.0hwS
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int LIZ;
    public final int LIZIZ;
    public float[] LIZLLL;
    public float[] LJ;
    public float[] LJFF;
    public float[] LJI;
    public int[] LJII;
    public int[] LJIIIIZZ;
    public int[] LJIIIZ;
    public int LJIIJ;
    public VelocityTracker LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public int LJIILJJIL;
    public final OverScroller LJIILL;
    public final ViewDragHelper.Callback LJIILLIIL;
    public View LJIIZILJ;
    public View LJIJ;
    public boolean LJIJI;
    public final ViewGroup LJIJJ;
    public Activity LJIL;
    public InterfaceC1227600hwR LJJ;
    public int LIZJ = -1;
    public final C1228010hx6 LJIJJLI = new C1228010hx6();
    public boolean LJJI = false;
    public boolean LJJIFFI = false;
    public final RunnableC1227590hwQ LJJII = new Runnable() { // from class: X.0hwQ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIIJJI(0);
        }
    };
    public String LJJIII = "default_helper";

    public final void LIZLLL() {
        this.LIZJ = -1;
        float[] fArr = this.LIZLLL;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.LJ, 0.0f);
            Arrays.fill(this.LJFF, 0.0f);
            Arrays.fill(this.LJI, 0.0f);
            Arrays.fill(this.LJII, 0);
            Arrays.fill(this.LJIIIIZZ, 0);
            Arrays.fill(this.LJIIIZ, 0);
            this.LJIIJ = 0;
        }
        VelocityTracker velocityTracker = this.LJIIJJI;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.LJIIJJI = null;
        }
    }

    @Override // X.InterfaceC1228050hxA
    public final void LIZ() {
        if (this.LIZJ == -1 || this.LJJIFFI) {
            if (this.LIZ == 0) {
                LJIIJJI(1);
            }
            View viewLJI = LJI(100, 100);
            if (viewLJI != null) {
                int width = viewLJI.getWidth() + 10;
                this.LJIIZILJ = viewLJI;
                this.LIZJ = -1;
                if (!LJII(width, 0, 0) && this.LIZ == 0 && this.LJIIZILJ != null) {
                    this.LJIIZILJ = null;
                }
                this.LJIJJ.invalidate();
                return;
            }
            throw new IllegalArgumentException("onPageTranslucent: findTopChildUnder return view may not be null");
        }
    }

    public final void LJIIJJI(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.LJIJJ, this.LJJII);
        if (this.LIZ != i) {
            this.LIZ = i;
            this.LJIILLIIL.onViewDragStateChanged(i);
            if (this.LIZ == 0) {
                this.LJIIZILJ = null;
            }
        }
    }

    public final void LJIIJ(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if ((this.LJIIJ & (1 << pointerId)) != 0) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.LJFF[pointerId] = x;
                this.LJI[pointerId] = y;
            }
        }
    }

    public final void LJIIIIZZ(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        motionEvent.getActionIndex();
        if (actionMasked == 0) {
            LIZLLL();
        }
        if (this.LJIIJJI == null) {
            this.LJIIJJI = VelocityTracker.obtain();
        }
        this.LJIIJJI.addMovement(motionEvent);
        if (actionMasked != 0) {
            float f = 0.0f;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        if (this.LIZ == 1 && this.LJIJJLI.LIZIZ) {
                            this.LJIJI = true;
                            this.LJIILLIIL.onViewReleased(this.LJIIZILJ, 0.0f, 0.0f);
                            this.LJIJI = false;
                            if (this.LIZ == 1) {
                                LJIIJJI(0);
                            }
                        }
                        LIZLLL();
                        return;
                    }
                    return;
                }
                if (this.LIZ != 1) {
                    return;
                }
                int i = this.LIZJ;
                if ((this.LJIIJ & (1 << i)) == 0) {
                    return;
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.LJFF;
                int i2 = this.LIZJ;
                int i3 = (int) (x - fArr[i2]);
                int i4 = (int) (y - this.LJI[i2]);
                if (this.LJIJJLI.LIZIZ) {
                    int left = this.LJIIZILJ.getLeft() + i3;
                    int top = this.LJIIZILJ.getTop() + i4;
                    int left2 = this.LJIIZILJ.getLeft();
                    int top2 = this.LJIIZILJ.getTop();
                    if (i3 != 0) {
                        left = this.LJIILLIIL.clampViewPositionHorizontal(this.LJIIZILJ, left, i3);
                        ViewCompat.offsetLeftAndRight(this.LJIIZILJ, left - left2);
                    }
                    if (i4 != 0) {
                        top = this.LJIILLIIL.clampViewPositionVertical(this.LJIIZILJ, top, i4);
                        ViewCompat.offsetTopAndBottom(this.LJIIZILJ, top - top2);
                    }
                    if (i3 != 0 || i4 != 0) {
                        this.LJIILLIIL.onViewPositionChanged(this.LJIIZILJ, left, top, left - left2, top - top2);
                    }
                }
                LJIIJ(motionEvent);
                return;
            }
            if (this.LIZ == 1 && this.LJIJJLI.LIZIZ) {
                this.LJIIJJI.computeCurrentVelocity(1000, this.LJIIL);
                float xVelocity = this.LJIIJJI.getXVelocity(this.LIZJ);
                float f2 = this.LJIILIIL;
                float f3 = this.LJIIL;
                float fAbs = Math.abs(xVelocity);
                if (fAbs < f2) {
                    xVelocity = 0.0f;
                } else if (fAbs > f3) {
                    if (xVelocity > 0.0f) {
                        xVelocity = f3;
                    } else {
                        xVelocity = -f3;
                    }
                }
                float yVelocity = this.LJIIJJI.getYVelocity(this.LIZJ);
                float f4 = this.LJIILIIL;
                float f5 = this.LJIIL;
                float fAbs2 = Math.abs(yVelocity);
                if (fAbs2 >= f4) {
                    if (fAbs2 > f5) {
                        if (yVelocity > 0.0f) {
                            f = f5;
                        } else {
                            yVelocity = -f5;
                            f = yVelocity;
                        }
                    } else {
                        f = yVelocity;
                    }
                }
                this.LJIJI = true;
                this.LJIILLIIL.onViewReleased(this.LJIIZILJ, xVelocity, f);
                this.LJIJI = false;
                if (this.LIZ == 1) {
                    LJIIJJI(0);
                }
            }
            LIZLLL();
            return;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        int pointerId = motionEvent.getPointerId(0);
        View viewLJI = LJI((int) x2, (int) y2);
        LJIIIZ(x2, y2, pointerId);
        if (!this.LJJI) {
            return;
        }
        LJIILIIL(viewLJI, pointerId);
        int i5 = this.LJII[pointerId] & this.LJIILJJIL;
        if (i5 == 0) {
            return;
        }
        this.LJIILLIIL.onEdgeTouched(i5, pointerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c5 A[ADDED_TO_REGION, EDGE_INSN: B:98:0x00c5->B:50:0x00c5 BREAK  A[LOOP:0: B:26:0x0042->B:81:0x0137], REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v38, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1227580hwP.LJIIL(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC1228050hxA
    public final void LIZIZ(String str, boolean z) {
        if (this.LJJIFFI) {
            if (this.LIZ == 0) {
                LJIIJJI(1);
            }
            View viewLJI = LJI(100, 100);
            if (viewLJI != null) {
                int width = viewLJI.getWidth() + 10;
                this.LJIIZILJ = viewLJI;
                this.LIZJ = -1;
                if (!LJII(width, 0, 0) && this.LIZ == 0 && this.LJIIZILJ != null) {
                    this.LJIIZILJ = null;
                }
                this.LJIJJ.invalidate();
                return;
            }
            throw new IllegalArgumentException("onPageTranslucentError: findTopChildUnder return view may not be null");
        }
    }

    public final View LJI(int i, int i2) {
        View view = this.LJIJ;
        if (view != null) {
            return view;
        }
        for (int childCount = this.LJIJJ.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.LJIJJ;
            this.LJIILLIIL.getOrderedChildIndex(childCount);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (i >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && i2 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i2 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    public final boolean LJIILIIL(View view, int i) {
        if (view == this.LJIIZILJ && this.LIZJ == i) {
            return true;
        }
        if (view != null && this.LJIILLIIL.tryCaptureView(view, i)) {
            InterfaceC1227600hwR interfaceC1227600hwR = this.LJJ;
            if (interfaceC1227600hwR != null) {
                interfaceC1227600hwR.LIZ();
            }
            this.LJIJJLI.LIZ(this.LJIL, this.LJJIII, this);
            this.LIZJ = i;
            if (view.getParent() == this.LJIJJ) {
                this.LJIIZILJ = view;
                this.LIZJ = i;
                this.LJIILLIIL.onViewCaptured(view, i);
                LJIIJJI(1);
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sb.append(this.LJIJJ);
            sb.append(")");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hwQ] */
    public C1227580hwP(Context context, ViewGroup viewGroup, C1227620hwT c1227620hwT) {
        if (viewGroup != null) {
            this.LJIJJ = viewGroup;
            this.LJIILLIIL = c1227620hwT;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            context.getResources().getDisplayMetrics();
            this.LIZIZ = viewConfiguration.getScaledTouchSlop();
            this.LJIIL = viewConfiguration.getScaledMaximumFlingVelocity();
            this.LJIILIIL = viewConfiguration.getScaledMinimumFlingVelocity();
            this.LJIILL = new OverScroller(context, LJJIIJ);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final int LJFF(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.LJIJJ.getWidth();
        float fMin = Math.min(1.0f, Math.abs(i) / width);
        float f = width / 2;
        float fSin = f + (((float) Math.sin((fMin - 0.5f) * 0.47123894f)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    public final void LJIIIZ(float f, float f2, int i) {
        float[] fArr = this.LIZLLL;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.LJ;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.LJFF;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.LJI;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.LJII;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.LJIIIIZZ;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.LJIIIZ;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.LIZLLL = fArr2;
            this.LJ = fArr3;
            this.LJFF = fArr4;
            this.LJI = fArr5;
            this.LJII = iArr;
            this.LJIIIIZZ = iArr2;
            this.LJIIIZ = iArr3;
        }
        float[] fArr9 = this.LIZLLL;
        this.LJFF[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.LJ;
        this.LJI[i] = f2;
        fArr10[i] = f2;
        this.LJII[i] = 1;
        this.LJIIJ |= 1 << i;
    }

    public final boolean LJII(int i, int i2, int i3) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.LJIIZILJ.getLeft();
        int top = this.LJIIZILJ.getTop();
        int i4 = i - left;
        int i5 = -top;
        int i6 = 0;
        if (i4 == 0 && i5 == 0) {
            this.LJIILL.abortAnimation();
            LJIIJJI(0);
            return false;
        }
        View view = this.LJIIZILJ;
        int i7 = (int) this.LJIILIIL;
        int i8 = (int) this.LJIIL;
        int iAbs = Math.abs(i2);
        if (iAbs < i7) {
            i2 = 0;
        } else if (iAbs > i8) {
            if (i2 > 0) {
                i2 = i8;
            } else {
                i2 = -i8;
            }
        }
        int i9 = (int) this.LJIILIIL;
        int i10 = (int) this.LJIIL;
        int iAbs2 = Math.abs(i3);
        if (iAbs2 >= i9) {
            if (iAbs2 > i10) {
                if (i3 > 0) {
                    i3 = i10;
                } else {
                    i6 = -i10;
                    i3 = i6;
                }
            }
        } else {
            i3 = i6;
        }
        int iAbs3 = Math.abs(i4);
        int iAbs4 = Math.abs(i5);
        int iAbs5 = Math.abs(i2);
        int iAbs6 = Math.abs(i3);
        int i11 = iAbs5 + iAbs6;
        int i12 = iAbs3 + iAbs4;
        if (i2 != 0) {
            f = iAbs5;
            f2 = i11;
        } else {
            f = iAbs3;
            f2 = i12;
        }
        float f5 = f / f2;
        if (i3 != 0) {
            f3 = iAbs6;
            f4 = i11;
        } else {
            f3 = iAbs4;
            f4 = i12;
        }
        this.LJIILL.startScroll(left, top, i4, i5, (int) ((LJFF(i4, i2, this.LJIILLIIL.getViewHorizontalDragRange(view)) * f5) + (LJFF(i5, i3, this.LJIILLIIL.getViewVerticalDragRange(view)) * (f3 / f4))));
        LJIIJJI(2);
        return true;
    }

    public final boolean LJ(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.LJII[i] & i2) == i2 && (this.LJIILJJIL & i2) != 0 && (this.LJIIIZ[i] & i2) != i2 && (this.LJIIIIZZ[i] & i2) != i2) {
            int i3 = this.LIZIZ;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs < fAbs2 * 0.5f && this.LJIILLIIL.onEdgeLock(i2)) {
                    int[] iArr = this.LJIIIZ;
                    iArr[i] = iArr[i] | i2;
                    return false;
                }
                if ((this.LJIIIIZZ[i] & i2) == 0 && fAbs > this.LIZIZ) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LIZJ(View view, boolean z, float f, float f2, float f3) {
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = f2 + scrollX;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = f3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally((int) (-f))) {
            return true;
        }
        return false;
    }
}
