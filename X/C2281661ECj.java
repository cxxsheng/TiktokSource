package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.Arrays;
import t.TimonTransmit;

/* renamed from: X.1ECj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281661ECj {
    public static float LJIJJLI = 1.0f;
    public static final InterpolatorC2281731ECq LJIL = new Interpolator() { // from class: X.1ECq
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
    public final int LJIILJJIL;
    public final OverScroller LJIILL;
    public final AbstractC2281721ECp LJIILLIIL;
    public View LJIIZILJ;
    public boolean LJIJ;
    public final ViewGroup LJIJI;
    public int LIZJ = -1;
    public final RunnableC2281711ECo LJIJJ = new Runnable() { // from class: X.1ECo
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIILJJIL(0);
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
        }
        VelocityTracker velocityTracker = this.LJIIJJI;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.LJIIJJI = null;
        }
    }

    public final void LJIIJ() {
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
        LJI(xVelocity, f3);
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

    public final void LJIILIIL(MotionEvent motionEvent) {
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

    public final void LJIILJJIL(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.LJIJI, this.LJIJJ);
        if (this.LIZ != i) {
            this.LIZ = i;
            C2281691ECm c2281691ECm = (C2281691ECm) this.LJIILLIIL;
            if (i == 1) {
                c2281691ECm.LIZ.setStateInternal(1);
            } else {
                c2281691ECm.getClass();
            }
            if (this.LIZ == 0) {
                this.LJIIZILJ = null;
            }
        }
    }

    public final void LIZIZ(View view, int i) {
        if (view.getParent() == this.LJIJI) {
            this.LJIIZILJ = view;
            this.LIZJ = i;
            this.LJIILLIIL.getClass();
            LJIILJJIL(1);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("captureChildView: parameter must be a descendant of the AdPopUpWebViewDragHelper's tracked parent view (");
        sb.append(this.LJIJI);
        sb.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final View LJIIIIZZ(int i, int i2) {
        for (int childCount = this.LJIJI.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.LJIJI;
            this.LJIILLIIL.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (i >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && i2 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i2 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    public final boolean LJIILL(View view, int i) {
        C2281691ECm c2281691ECm;
        AdPopUpWebBottomSheetBehavior adPopUpWebBottomSheetBehavior;
        int i2;
        Reference reference;
        View view2;
        if (view == this.LJIIZILJ && this.LIZJ == i) {
            return true;
        }
        if (view == null || (i2 = (adPopUpWebBottomSheetBehavior = (c2281691ECm = (C2281691ECm) this.LJIILLIIL).LIZ).i) == 1 || adPopUpWebBottomSheetBehavior.u || ((i2 == 3 && adPopUpWebBottomSheetBehavior.s == i && (view2 = adPopUpWebBottomSheetBehavior.p.get()) != null && view2.canScrollVertically(-1)) || (reference = c2281691ECm.LIZ.o) == null || reference.get() != view)) {
            return false;
        }
        this.LIZJ = i;
        LIZIZ(view, i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(float r12, float r13) {
        /*
            r11 = this;
            r5 = 1
            r11.LJIJ = r5
            X.1ECp r4 = r11.LJIILLIIL
            android.view.View r3 = r11.LJIIZILJ
            X.1ECm r4 = (X.C2281691ECm) r4
            r7 = 0
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            r6 = 3
            r2 = 2
            if (r0 >= 0) goto L5f
            r4.getClass()
            int r0 = X.C1555890qTw.LIZJ
            if (r0 != r2) goto L5f
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r10 = r0.e
        L1b:
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            X.1ECj r9 = r0.j
            int r8 = r3.getLeft()
            boolean r0 = r9.LJIJ
            if (r0 == 0) goto L9f
            android.view.VelocityTracker r1 = r9.LJIIJJI
            int r0 = r9.LIZJ
            float r0 = r1.getXVelocity(r0)
            int r7 = (int) r0
            android.view.VelocityTracker r1 = r9.LJIIJJI
            int r0 = r9.LIZJ
            float r0 = r1.getYVelocity(r0)
            int r0 = (int) r0
            boolean r0 = r9.LJIIIZ(r8, r10, r7, r0)
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            r0.setStateInternal(r2)
            X.1ECk r1 = new X.1ECk
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            r1.<init>(r0, r3, r6)
            androidx.core.view.ViewCompat.postOnAnimation(r3, r1)
        L4e:
            r1 = 0
            r11.LJIJ = r1
            int r0 = r11.LIZ
            if (r0 != r5) goto L58
            r11.LJIILJJIL(r1)
        L58:
            return
        L59:
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            r0.setStateInternal(r6)
            goto L4e
        L5f:
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r1 = r4.LIZ
            boolean r0 = r1.g
            if (r0 == 0) goto L71
            boolean r0 = r1.LJFF(r13, r12, r3)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r10 = r0.n
            r6 = 5
            goto L1b
        L71:
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r0 != 0) goto L93
            int r7 = r3.getTop()
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r0 = r0.e
            int r0 = r7 - r0
            int r1 = java.lang.Math.abs(r0)
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r0 = r0.f
            int r7 = r7 - r0
            int r0 = java.lang.Math.abs(r7)
            if (r1 >= r0) goto L98
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r10 = r0.e
            goto L1b
        L93:
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r10 = r0.f
            goto L9c
        L98:
            com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior r0 = r4.LIZ
            int r10 = r0.f
        L9c:
            r6 = 4
            goto L1b
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2281661ECj.LJI(float, float):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void LJIIJJI(float f, float f2, int i) {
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

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ECo] */
    public C2281661ECj(Context context, ViewGroup viewGroup, C2281691ECm c2281691ECm) {
        if (viewGroup != null) {
            if (c2281691ECm != null) {
                this.LJIJI = viewGroup;
                this.LJIILLIIL = c2281691ECm;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.LJIILJJIL = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.LIZIZ = viewConfiguration.getScaledTouchSlop();
                this.LJIIL = viewConfiguration.getScaledMaximumFlingVelocity();
                this.LJIILIIL = viewConfiguration.getScaledMinimumFlingVelocity();
                this.LJIILL = new OverScroller(context, LJIL);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final boolean LIZLLL(View view, float f, float f2) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (this.LJIILLIIL.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJIILLIIL.LIZIZ() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                float f3 = (f * f) + (f2 * f2);
                int i = this.LIZIZ;
                if (f3 <= i * i) {
                    return false;
                }
                return true;
            }
            if (Math.abs(f) <= this.LIZIZ) {
                return false;
            }
            return true;
        }
        if (!z2 || Math.abs(f2) <= this.LIZIZ) {
            return false;
        }
        return true;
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
        return Math.min(iAbs, 600);
    }

    public final void LJIIL(float f, float f2, int i) {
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

    public final void LJII(int i, int i2, int i3, int i4) {
        int i5;
        int left = this.LJIIZILJ.getLeft();
        int top = this.LJIIZILJ.getTop();
        if (i3 != 0) {
            AbstractC2281721ECp abstractC2281721ECp = this.LJIILLIIL;
            View view = this.LJIIZILJ;
            abstractC2281721ECp.getClass();
            ViewCompat.offsetLeftAndRight(this.LJIIZILJ, view.getLeft() - left);
        }
        if (i4 != 0) {
            AdPopUpWebBottomSheetBehavior adPopUpWebBottomSheetBehavior = ((C2281691ECm) this.LJIILLIIL).LIZ;
            int i6 = adPopUpWebBottomSheetBehavior.e;
            if (adPopUpWebBottomSheetBehavior.g) {
                i5 = adPopUpWebBottomSheetBehavior.n;
            } else {
                i5 = adPopUpWebBottomSheetBehavior.f;
            }
            i2 = MathUtils.clamp(i2, i6, i5);
            ViewCompat.offsetTopAndBottom(this.LJIIZILJ, i2 - top);
        }
        if (i3 != 0 || i4 != 0) {
            ((C2281691ECm) this.LJIILLIIL).LIZ.dispatchOnSlide(i2);
        }
    }

    public final boolean LJIIIZ(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.LJIIZILJ.getLeft();
        int top = this.LJIIZILJ.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        int i7 = 0;
        if (i5 == 0 && i6 == 0 && !C1555890qTw.LJ) {
            this.LJIILL.abortAnimation();
            LJIILJJIL(0);
            return false;
        }
        int i8 = (int) this.LJIILIIL;
        int i9 = (int) this.LJIIL;
        int iAbs = Math.abs(i3);
        if (iAbs < i8) {
            i3 = 0;
        } else if (iAbs > i9) {
            if (i3 > 0) {
                i3 = i9;
            } else {
                i3 = -i9;
            }
        }
        int i10 = (int) this.LJIILIIL;
        int i11 = (int) this.LJIIL;
        int iAbs2 = Math.abs(i4);
        if (iAbs2 >= i10) {
            if (iAbs2 > i11) {
                if (i4 > 0) {
                    i4 = i11;
                } else {
                    i7 = -i11;
                    i4 = i7;
                }
            }
        } else {
            i4 = i7;
        }
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i12 = iAbs5 + iAbs6;
        int i13 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i12;
        } else {
            f = iAbs3;
            f2 = i13;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i12;
        } else {
            f3 = iAbs4;
            f4 = i13;
        }
        this.LJIILL.startScroll(left, top, i5, i6, (int) (((LJFF(i5, i3, this.LJIILLIIL.LIZ()) * f5) + (LJFF(i6, i4, this.LJIILLIIL.LIZIZ()) * (f3 / f4))) * LJIJJLI));
        LJIILJJIL(2);
        return true;
    }
}
