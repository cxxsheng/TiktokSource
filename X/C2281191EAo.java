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
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.view.swipeback.SwipeBackLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import t.TimonTransmit;

/* renamed from: X.1EAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281191EAo {
    public static final InterpolatorC2281241EAt LJJ = new Interpolator() { // from class: X.1EAt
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
    public int LJIILL;
    public final OverScroller LJIILLIIL;
    public final AbstractC2281221EAr LJIIZILJ;
    public View LJIJ;
    public boolean LJIJI;
    public final ViewGroup LJIJJ;
    public boolean LJIJJLI;
    public int LIZJ = -1;
    public final RunnableC2281231EAs LJIL = new Runnable() { // from class: X.1EAs
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIILIIL(0);
        }
    };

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
            this.LJIJJLI = false;
        }
        VelocityTracker velocityTracker = this.LJIIJJI;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.LJIIJJI = null;
        }
    }

    public final void LJIIIZ() {
        this.LJIIJJI.computeCurrentVelocity(1000, this.LJIIL);
        float xVelocity = this.LJIIJJI.getXVelocity(this.LIZJ);
        float f = this.LJIILIIL;
        float f2 = this.LJIIL;
        float fAbs = Math.abs(xVelocity);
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
        int i = (Math.abs(yVelocity) > this.LJIILIIL ? 1 : (Math.abs(yVelocity) == this.LJIILIIL ? 0 : -1));
        LJFF(xVelocity);
    }

    public final void LJIILIIL(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.LJIJJ, this.LJIL);
        if (this.LIZ != i) {
            this.LIZ = i;
            ((C2281201EAp) this.LJIIZILJ).LIZ.getClass();
            if (this.LIZ == 0) {
                this.LJIJ = null;
            }
        }
    }

    public final void LIZLLL(int i) {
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

    public final void LJIIL(MotionEvent motionEvent) {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(float r18) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2281191EAo.LJFF(float):void");
    }

    public final void LJIIIIZZ(MotionEvent motionEvent) {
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
                                            View viewLJI = LJI((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                                            View view = this.LJIJ;
                                            if (viewLJI == view && LJIILJJIL(view, pointerId2)) {
                                                if (this.LIZJ == -1) {
                                                    break;
                                                }
                                            }
                                        }
                                        i++;
                                    }
                                    LJIIIZ();
                                }
                                LIZLLL(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x = motionEvent.getX(actionIndex);
                        float y = motionEvent.getY(actionIndex);
                        LJIIJJI(x, y, pointerId3);
                        if (this.LIZ == 0) {
                            LJIILJJIL(LJI((int) x, (int) y), pointerId3);
                            int i2 = this.LJII[pointerId3] & this.LJIILL;
                            if (i2 == 0) {
                                return;
                            }
                            SwipeBackLayout swipeBackLayout = ((C2281201EAp) this.LJIIZILJ).LIZ;
                            if ((swipeBackLayout.j & i2) == 0) {
                                return;
                            }
                            swipeBackLayout.l = i2;
                            return;
                        }
                        int i3 = (int) x;
                        int i4 = (int) y;
                        View view2 = this.LJIJ;
                        if (view2 == null || i3 < view2.getLeft() || i3 >= view2.getRight() || i4 < view2.getTop() || i4 >= view2.getBottom()) {
                            return;
                        }
                        LJIILJJIL(this.LJIJ, pointerId3);
                        return;
                    }
                    if (this.LIZ == 1) {
                        LJFF(0.0f);
                    }
                    LIZ();
                    return;
                }
                if (this.LIZ == 1) {
                    int i5 = this.LIZJ;
                    if ((this.LJIIJ & (1 << i5)) == 0) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.LJFF;
                    int i6 = this.LIZJ;
                    int i7 = (int) (x2 - fArr[i6]);
                    int i8 = (int) (y2 - this.LJI[i6]);
                    int left = this.LJIJ.getLeft() + i7;
                    this.LJIJ.getTop();
                    int left2 = this.LJIJ.getLeft();
                    int top = this.LJIJ.getTop();
                    if (i7 != 0) {
                        left = this.LJIIZILJ.LIZ(this.LJIJ, left);
                        ViewCompat.offsetLeftAndRight(this.LJIJ, left - left2);
                    }
                    if (i8 != 0) {
                        this.LJIIZILJ.getClass();
                        ViewCompat.offsetTopAndBottom(this.LJIJ, 0 - top);
                    }
                    if (i7 != 0 || i8 != 0) {
                        this.LJIIZILJ.LIZJ(left);
                    }
                    LJIIL(motionEvent);
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i9 = 0; i9 < pointerCount2; i9++) {
                    int pointerId4 = motionEvent.getPointerId(i9);
                    if ((this.LJIIJ & (1 << pointerId4)) != 0) {
                        float x3 = motionEvent.getX(i9);
                        float y3 = motionEvent.getY(i9);
                        float f = x3 - this.LIZLLL[pointerId4];
                        LJIIJ(f, y3 - this.LJ[pointerId4], pointerId4);
                        if (this.LIZ == 1) {
                            break;
                        }
                        View viewLJI2 = LJI((int) x3, (int) y3);
                        if (LIZJ(viewLJI2, f) && LJIILJJIL(viewLJI2, pointerId4)) {
                            break;
                        }
                    }
                }
                LJIIL(motionEvent);
                return;
            }
            if (this.LIZ == 1) {
                LJIIIZ();
            }
            LIZ();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewLJI3 = LJI((int) x4, (int) y4);
        LJIIJJI(x4, y4, pointerId5);
        LJIILJJIL(viewLJI3, pointerId5);
        int i10 = this.LJII[pointerId5] & this.LJIILL;
        if (i10 == 0) {
            return;
        }
        SwipeBackLayout swipeBackLayout2 = ((C2281201EAp) this.LJIIZILJ).LIZ;
        if ((swipeBackLayout2.j & i10) == 0) {
            return;
        }
        swipeBackLayout2.l = i10;
    }

    public final boolean LJII(int i, int i2) {
        if ((this.LJIIJ & (1 << i2)) != 0 && (i & this.LJII[i2]) != 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(View view, float f) {
        boolean z;
        if (view == null) {
            return false;
        }
        if (this.LJIIZILJ.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIZILJ.getClass();
        if (!z || Math.abs(f) <= this.LIZIZ) {
            return false;
        }
        return true;
    }

    public final View LJI(int i, int i2) {
        for (int childCount = this.LJIJJ.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.LJIJJ;
            this.LJIIZILJ.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (i >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && i2 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i2 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    public final boolean LJIILJJIL(View view, int i) {
        if (view == this.LJIJ && this.LIZJ == i) {
            return true;
        }
        if (view != null) {
            C2281201EAp c2281201EAp = (C2281201EAp) this.LJIIZILJ;
            SwipeBackLayout swipeBackLayout = c2281201EAp.LIZ;
            if (swipeBackLayout.b.LJII(swipeBackLayout.j, i)) {
                if (c2281201EAp.LIZ.b.LJII(1, i)) {
                    c2281201EAp.LIZ.l = 1;
                } else if (c2281201EAp.LIZ.b.LJII(2, i)) {
                    c2281201EAp.LIZ.l = 2;
                }
                c2281201EAp.LIZ.getClass();
                c2281201EAp.LIZ.getClass();
                this.LIZJ = i;
                if (view.getParent() == this.LJIJJ) {
                    this.LJIJ = view;
                    this.LIZJ = i;
                    this.LJIIZILJ.getClass();
                    LJIILIIL(1);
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
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void LJIIJ(float f, float f2, int i) {
        boolean zLIZIZ = LIZIZ(f, f2, i, 1);
        boolean z = zLIZIZ;
        if (LIZIZ(f2, f, i, 4)) {
            z = (zLIZIZ ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (LIZIZ(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r2 = z2;
        if (LIZIZ(f2, f, i, 8)) {
            r2 = (z2 ? 1 : 0) | 8;
        }
        if (r2 != 0) {
            int[] iArr = this.LJIIIIZZ;
            iArr[i] = iArr[i] | r2;
            this.LJIIZILJ.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EAs] */
    public C2281191EAo(Context context, ViewGroup viewGroup, C2281201EAp c2281201EAp) {
        if (viewGroup != null) {
            this.LJIJJ = viewGroup;
            this.LJIIZILJ = c2281201EAp;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.LJIILJJIL = (int) ((ResUtils.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.LIZIZ = viewConfiguration.getScaledTouchSlop();
            this.LJIIL = viewConfiguration.getScaledMaximumFlingVelocity();
            this.LJIILIIL = viewConfiguration.getScaledMinimumFlingVelocity();
            this.LJIILLIIL = new OverScroller(context, LJJ);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final int LJ(int i, int i2, int i3) {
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

    public final void LJIIJJI(float f, float f2, int i) {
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
        if (i4 < this.LJIJJ.getLeft() + this.LJIILJJIL) {
            i2 = 1;
        }
        if (i5 < this.LJIJJ.getTop() + this.LJIILJJIL) {
            i2 |= 4;
        }
        if (i4 > this.LJIJJ.getRight() - this.LJIILJJIL) {
            i2 |= 2;
        }
        if (i5 > this.LJIJJ.getBottom() - this.LJIILJJIL) {
            i2 |= 8;
        }
        iArr7[i] = i2;
        this.LJIIJ |= 1 << i;
    }

    public final boolean LIZIZ(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.LJII[i] & i2) == i2 && (this.LJIILL & i2) != 0 && (this.LJIIIZ[i] & i2) != i2 && (this.LJIIIIZZ[i] & i2) != i2) {
            int i3 = this.LIZIZ;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs < fAbs2 * 0.5f) {
                    this.LJIIZILJ.getClass();
                }
                if ((this.LJIIIIZZ[i] & i2) == 0 && fAbs > this.LIZIZ) {
                    return true;
                }
            }
        }
        return false;
    }
}
