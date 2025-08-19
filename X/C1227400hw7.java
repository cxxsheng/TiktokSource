package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import t.TimonTransmit;

/* renamed from: X.0hw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227400hw7 {
    public static final InterpolatorC1227440hwB LJJ = new Interpolator() { // from class: X.0hwB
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
    public float LJIILIIL;
    public final int LJIILJJIL;
    public OverScroller LJIILL;
    public final AbstractC1227330hw0 LJIILLIIL;
    public View LJIIZILJ;
    public boolean LJIJ;
    public final ViewGroup LJIJI;
    public int LIZJ = -1;
    public int LJIJJ = 600;
    public final RunnableC1227430hwA LJIJJLI = new Runnable() { // from class: X.0hwA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIILL(0);
        }
    };
    public float LJIL = 1.0f;

    public final void LIZ() {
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

    public final boolean LJII() {
        if (this.LIZ == 2) {
            boolean zComputeScrollOffset = this.LJIILL.computeScrollOffset();
            int currX = this.LJIILL.getCurrX();
            int currY = this.LJIILL.getCurrY();
            int left = currX - this.LJIIZILJ.getLeft();
            int top = currY - this.LJIIZILJ.getTop();
            if (left != 0) {
                ViewCompat.offsetLeftAndRight(this.LJIIZILJ, left);
            }
            if (top != 0) {
                ViewCompat.offsetTopAndBottom(this.LJIIZILJ, top);
            }
            if (left != 0 || top != 0) {
                this.LJIILLIIL.LJ(this.LJIIZILJ, currX, currY, left, top);
            }
            if (zComputeScrollOffset) {
                if (currX == this.LJIILL.getFinalX() && currY == this.LJIILL.getFinalY()) {
                    this.LJIILL.abortAnimation();
                    TimonTransmit.android_view_View_post(this.LJIJI, this.LJIJJLI);
                }
            } else {
                TimonTransmit.android_view_View_post(this.LJIJI, this.LJIJJLI);
            }
        }
        if (this.LIZ != 2) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        this.LJIIJJI.computeCurrentVelocity(1000, this.LJIIL);
        float xVelocity = this.LJIIJJI.getXVelocity(this.LIZJ);
        float f = this.LJIILIIL;
        float f2 = this.LJIIL;
        float fAbs = Math.abs(xVelocity);
        float f3 = 0.0f;
        if (fAbs < f) {
            xVelocity = 0.0f;
        } else if (fAbs > f2) {
            if (xVelocity > 0.0f) {
                xVelocity = f2;
            } else {
                xVelocity = -f2;
            }
        }
        float yVelocity = this.LJIIJJI.getYVelocity(this.LIZJ);
        float f4 = this.LJIILIIL;
        float f5 = this.LJIIL;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f4) {
            if (fAbs2 > f5) {
                if (yVelocity > 0.0f) {
                    f3 = f5;
                } else {
                    yVelocity = -f5;
                    f3 = yVelocity;
                }
            } else {
                f3 = yVelocity;
            }
        }
        this.LJIJ = true;
        this.LJIILLIIL.LJFF(this.LJIIZILJ, xVelocity, f3);
        this.LJIJ = false;
        if (this.LIZ == 1) {
            LJIILL(0);
        }
    }

    public final void LJIILL(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.LJIJI, this.LJIJJLI);
        if (this.LIZ != i) {
            this.LIZ = i;
            this.LJIILLIIL.LIZLLL(i);
            if (this.LIZ == 0) {
                this.LJIIZILJ = null;
            }
        }
    }

    public final void LJ(int i) {
        float[] fArr = this.LIZLLL;
        if (fArr != null) {
            int i2 = this.LJIIJ;
            int i3 = 1 << i;
            if ((i3 & i2) != 0) {
                fArr[i] = 0.0f;
                this.LJ[i] = 0.0f;
                this.LJFF[i] = 0.0f;
                this.LJI[i] = 0.0f;
                this.LJII[i] = 0;
                this.LJIIIIZZ[i] = 0;
                this.LJIIIZ[i] = 0;
                this.LJIIJ = (~i3) & i2;
            }
        }
    }

    public final void LJIILJJIL(MotionEvent motionEvent) {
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

    public final void LJIIJ(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            LIZ();
        }
        if (this.LJIIJJI == null) {
            this.LJIIJJI = VelocityTracker.obtain();
        }
        this.LJIIJJI.addMovement(motionEvent);
        int i = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.LIZ == 1 && pointerId == this.LIZJ) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i >= pointerCount) {
                                            break;
                                        }
                                        int pointerId2 = motionEvent.getPointerId(i);
                                        if (pointerId2 != this.LIZJ) {
                                            View viewLJIIIIZZ = LJIIIIZZ((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                                            View view = this.LJIIZILJ;
                                            if (viewLJIIIIZZ == view && LJIJI(view, pointerId2)) {
                                                if (this.LIZJ == -1) {
                                                    break;
                                                }
                                            }
                                        }
                                        i++;
                                    }
                                    LJIIJJI();
                                }
                                LJ(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x = motionEvent.getX(actionIndex);
                        float y = motionEvent.getY(actionIndex);
                        LJIILIIL(x, y, pointerId3);
                        if (this.LIZ == 0) {
                            LJIJI(LJIIIIZZ((int) x, (int) y), pointerId3);
                            if (0 == 0) {
                                return;
                            }
                            this.LJIILLIIL.getClass();
                            return;
                        }
                        int i2 = (int) x;
                        int i3 = (int) y;
                        View view2 = this.LJIIZILJ;
                        if (view2 == null || i2 < view2.getLeft() || i2 >= view2.getRight() || i3 < view2.getTop() || i3 >= view2.getBottom()) {
                            return;
                        }
                        LJIJI(this.LJIIZILJ, pointerId3);
                        return;
                    }
                    if (this.LIZ == 1) {
                        this.LJIJ = true;
                        this.LJIILLIIL.LJFF(this.LJIIZILJ, 0.0f, 0.0f);
                        this.LJIJ = false;
                        if (this.LIZ == 1) {
                            LJIILL(0);
                        }
                    }
                    LIZ();
                    return;
                }
                if (this.LIZ == 1) {
                    int i4 = this.LIZJ;
                    if ((this.LJIIJ & (1 << i4)) == 0) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i4);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.LJFF;
                    int i5 = this.LIZJ;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.LJI[i5]);
                    int left = this.LJIIZILJ.getLeft() + i6;
                    int top = this.LJIIZILJ.getTop() + i7;
                    int left2 = this.LJIIZILJ.getLeft();
                    int top2 = this.LJIIZILJ.getTop();
                    if (i6 != 0) {
                        left = this.LJIILLIIL.LIZ(this.LJIIZILJ, left, i6);
                        ViewCompat.offsetLeftAndRight(this.LJIIZILJ, left - left2);
                    }
                    if (i7 != 0) {
                        top = this.LJIILLIIL.LIZIZ(this.LJIIZILJ, top, i7);
                        ViewCompat.offsetTopAndBottom(this.LJIIZILJ, top - top2);
                    }
                    if (i6 != 0 || i7 != 0) {
                        this.LJIILLIIL.LJ(this.LJIIZILJ, left, top, left - left2, top - top2);
                    }
                    LJIILJJIL(motionEvent);
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i8 = 0; i8 < pointerCount2; i8++) {
                    int pointerId4 = motionEvent.getPointerId(i8);
                    if ((this.LJIIJ & (1 << pointerId4)) != 0) {
                        float x3 = motionEvent.getX(i8);
                        float y3 = motionEvent.getY(i8);
                        float f = x3 - this.LIZLLL[pointerId4];
                        float f2 = y3 - this.LJ[pointerId4];
                        LJIIL(f, f2, pointerId4);
                        if (this.LIZ == 1) {
                            break;
                        }
                        View viewLJIIIIZZ2 = LJIIIIZZ((int) x3, (int) y3);
                        if (LIZLLL(viewLJIIIIZZ2, f2) && LJIJI(viewLJIIIIZZ2, pointerId4)) {
                            break;
                        }
                    }
                }
                LJIILJJIL(motionEvent);
                return;
            }
            if (this.LIZ == 1) {
                LJIIJJI();
            }
            LIZ();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewLJIIIIZZ3 = LJIIIIZZ((int) x4, (int) y4);
        LJIILIIL(x4, y4, pointerId5);
        LJIJI(viewLJIIIIZZ3, pointerId5);
        if (0 == 0) {
            return;
        }
        this.LJIILLIIL.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1227400hw7.LJIIZILJ(android.view.MotionEvent):boolean");
    }

    public final boolean LIZLLL(View view, float f) {
        if (view == null) {
            return false;
        }
        this.LJIILLIIL.getClass();
        if (this.LJIILLIIL.LIZJ(view) <= 0 || Math.abs(f) <= this.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJIJI(View view, int i) {
        if (view == this.LJIIZILJ && this.LIZJ == i) {
            return true;
        }
        if (view != null && this.LJIILLIIL.LJI(view, i)) {
            this.LIZJ = i;
            LIZIZ(view, i);
            return true;
        }
        return false;
    }

    public final void LIZIZ(View view, int i) {
        if (view.getParent() == this.LJIJI) {
            this.LJIIZILJ = view;
            this.LIZJ = i;
            this.LJIILLIIL.getClass();
            LJIILL(1);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        sb.append(this.LJIJI);
        sb.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final View LJIIIIZZ(int i, int i2) {
        for (int childCount = this.LJIJI.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.LJIJI;
            this.LJIILLIIL.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean LJIILLIIL(int i, int i2) {
        if (this.LJIJ) {
            return LJIIIZ(i, i2, (int) this.LJIIJJI.getXVelocity(this.LIZJ), (int) this.LJIIJJI.getYVelocity(this.LIZJ));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public final boolean LJIJ(View view, int i, int i2) {
        this.LJIIZILJ = view;
        this.LIZJ = -1;
        boolean zLJIIIZ = LJIIIZ(i, i2, 0, 0);
        if (!zLJIIIZ && this.LIZ == 0 && this.LJIIZILJ != null) {
            this.LJIIZILJ = null;
        }
        return zLJIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void LJIIL(float f, float f2, int i) {
        boolean zLIZJ = LIZJ(f, f2, i, 1);
        boolean z = zLIZJ;
        if (LIZJ(f2, f, i, 4)) {
            z = (zLIZJ ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (LIZJ(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r2 = z2;
        if (LIZJ(f2, f, i, 8)) {
            r2 = (z2 ? 1 : 0) | 8;
        }
        if (r2 != 0) {
            int[] iArr = this.LJIIIIZZ;
            iArr[i] = iArr[i] | r2;
            this.LJIILLIIL.getClass();
        }
    }

    public final int LJFF(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.LJIJI.getWidth();
        float fMin = Math.min(1.0f, Math.abs(i) / width);
        float f = width / 2;
        float fSin = f + (((float) Math.sin((fMin - 0.5f) * 0.47123894f)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, this.LJIJJ);
    }

    public final void LJIILIIL(float f, float f2, int i) {
        float[] fArr = this.LIZLLL;
        int i2 = 0;
        if (fArr == null || fArr.length <= i) {
            int i3 = i + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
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
        int[] iArr7 = this.LJII;
        int i4 = (int) f;
        int i5 = (int) f2;
        if (i4 < this.LJIJI.getLeft() + this.LJIILJJIL) {
            i2 = 1;
        }
        if (i5 < this.LJIJI.getTop() + this.LJIILJJIL) {
            i2 |= 4;
        }
        if (i4 > this.LJIJI.getRight() - this.LJIILJJIL) {
            i2 |= 2;
        }
        if (i5 > this.LJIJI.getBottom() - this.LJIILJJIL) {
            i2 |= 8;
        }
        iArr7[i] = i2;
        this.LJIIJ |= 1 << i;
    }

    public final boolean LIZJ(float f, float f2, int i, int i2) {
        Math.abs(f);
        Math.abs(f2);
        int i3 = this.LJII[i] & i2;
        return false;
    }

    public final boolean LJIIIZ(int i, int i2, int i3, int i4) {
        int left = this.LJIIZILJ.getLeft();
        int top = this.LJIIZILJ.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.LJIILL.abortAnimation();
            LJIILL(0);
            return false;
        }
        this.LJIILL.startScroll(left, top, i5, i6, LJI(this.LJIIZILJ, i5, i6, i3, i4));
        LJIILL(2);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hwA] */
    public C1227400hw7(Context context, ViewGroup viewGroup, AbstractC1227330hw0 abstractC1227330hw0, Interpolator interpolator) {
        if (viewGroup != null) {
            if (abstractC1227330hw0 != null) {
                this.LJIJI = viewGroup;
                this.LJIILLIIL = abstractC1227330hw0;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.LJIILJJIL = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.LIZIZ = viewConfiguration.getScaledTouchSlop();
                this.LJIIL = viewConfiguration.getScaledMaximumFlingVelocity();
                this.LJIILIIL = viewConfiguration.getScaledMinimumFlingVelocity();
                this.LJIILL = new OverScroller(context, interpolator);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final int LJI(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int i5 = (int) this.LJIILIIL;
        int i6 = (int) this.LJIIL;
        int iAbs = Math.abs(i3);
        if (iAbs < i5) {
            i3 = 0;
        } else if (iAbs > i6) {
            if (i3 > 0) {
                i3 = i6;
            } else {
                i3 = -i6;
            }
        }
        int i7 = (int) this.LJIILIIL;
        int i8 = (int) this.LJIIL;
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i7) {
            i4 = 0;
        } else if (iAbs2 > i8) {
            if (i4 > 0) {
                i4 = i8;
            } else {
                i4 = -i8;
            }
        }
        int iAbs3 = Math.abs(i);
        int iAbs4 = Math.abs(i2);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i9 = iAbs5 + iAbs6;
        int i10 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i9;
        } else {
            f = iAbs3;
            f2 = i10;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i9;
        } else {
            f3 = iAbs4;
            f4 = i10;
        }
        float f6 = f3 / f4;
        this.LJIILLIIL.getClass();
        return (int) ((LJFF(i, i3, 0) * f5) + (LJFF(i2, i4, this.LJIILLIIL.LIZJ(view)) * f6));
    }
}
