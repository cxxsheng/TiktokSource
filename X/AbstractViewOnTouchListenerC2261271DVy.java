package X;

import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.1DVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractViewOnTouchListenerC2261271DVy implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();
    public final C1DW0 a;
    public final Interpolator b;
    public final View c;
    public RunnableC2261281DVz d;
    public final float[] e;
    public final float[] f;
    public int g;
    public int h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4705m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    public static float LIZLLL(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    public abstract boolean LIZ(int i);

    public abstract boolean LIZIZ(int i);

    public abstract void LJI(int i, int i2);

    public final void LJFF() {
        int i = 0;
        if (this.f4705m) {
            this.o = false;
            return;
        }
        C1DW0 c1dw0 = this.a;
        c1dw0.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - c1dw0.LJ);
        int i3 = c1dw0.LIZIZ;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c1dw0.LJIIIIZZ = i;
        c1dw0.LJII = c1dw0.LIZ(jCurrentAnimationTimeMillis);
        c1dw0.LJI = jCurrentAnimationTimeMillis;
    }

    public final boolean LJII() {
        C1DW0 c1dw0 = this.a;
        float f = c1dw0.LIZLLL;
        int iAbs = (int) (f / Math.abs(f));
        float f2 = c1dw0.LIZJ;
        int iAbs2 = (int) (f2 / Math.abs(f2));
        if (iAbs == 0 || !LIZIZ(iAbs)) {
            if (iAbs2 != 0 && LIZ(iAbs2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public AbstractViewOnTouchListenerC2261271DVy(View view) {
        C1DW0 c1dw0 = new C1DW0();
        this.a = c1dw0;
        this.b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr5;
        this.c = view;
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = r;
        c1dw0.LIZ = LivePhotoEditExperiments.DEFAULT;
        c1dw0.LIZIZ = LivePhotoEditExperiments.DEFAULT;
    }

    public final float LJ(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.g;
        if (i != 0 && i != 1) {
            if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        } else if (f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.o && i == 1) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x001f  */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DVz] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            boolean r0 = r6.p
            r5 = 0
            if (r0 != 0) goto L6
            return r5
        L6:
            int r1 = r8.getActionMasked()
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 3
            if (r1 == r0) goto L1f
        L15:
            boolean r0 = r6.q
            if (r0 == 0) goto L1e
            boolean r0 = r6.o
            if (r0 == 0) goto L1e
            r5 = 1
        L1e:
            return r5
        L1f:
            r6.LJFF()
            goto L15
        L23:
            r6.n = r4
            r6.l = r5
        L27:
            float r2 = r8.getX()
            int r0 = r7.getWidth()
            float r1 = (float) r0
            android.view.View r0 = r6.c
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r3 = r6.LIZJ(r2, r1, r0, r5)
            float r2 = r8.getY()
            int r0 = r7.getHeight()
            float r1 = (float) r0
            android.view.View r0 = r6.c
            int r0 = r0.getHeight()
            float r0 = (float) r0
            float r1 = r6.LIZJ(r2, r1, r0, r4)
            X.1DW0 r0 = r6.a
            r0.LIZJ = r3
            r0.LIZLLL = r1
            boolean r0 = r6.o
            if (r0 != 0) goto L15
            boolean r0 = r6.LJII()
            if (r0 == 0) goto L15
            X.1DVz r0 = r6.d
            if (r0 != 0) goto L6a
            X.1DVz r0 = new X.1DVz
            r0.<init>()
            r6.d = r0
        L6a:
            r6.o = r4
            r6.f4705m = r4
            boolean r0 = r6.l
            if (r0 != 0) goto L81
            int r0 = r6.h
            if (r0 <= 0) goto L81
            android.view.View r3 = r6.c
            X.1DVz r2 = r6.d
            long r0 = (long) r0
            androidx.core.view.ViewCompat.postOnAnimationDelayed(r3, r2, r0)
        L7e:
            r6.l = r4
            goto L15
        L81:
            X.1DVz r0 = r6.d
            r0.run()
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnTouchListenerC2261271DVy.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final float LIZJ(float f, float f2, float f3, int i) {
        float interpolation;
        float fLIZLLL = LIZLLL(this.e[i] * f2, 0.0f, this.f[i]);
        float fLJ = LJ(f2 - f, fLIZLLL) - LJ(f, fLIZLLL);
        if (fLJ < 0.0f) {
            interpolation = -((AccelerateInterpolator) this.b).getInterpolation(-fLJ);
        } else {
            if (fLJ > 0.0f) {
                interpolation = ((AccelerateInterpolator) this.b).getInterpolation(fLJ);
            }
            return 0.0f;
        }
        float fLIZLLL2 = LIZLLL(interpolation, -1.0f, 1.0f);
        if (fLIZLLL2 != 0.0f) {
            float f4 = this.i[i];
            float f5 = this.j[i];
            float f6 = this.k[i];
            float f7 = f4 * f3;
            if (fLIZLLL2 > 0.0f) {
                return LIZLLL(fLIZLLL2 * f7, f5, f6);
            }
            return -LIZLLL((-fLIZLLL2) * f7, f5, f6);
        }
        return 0.0f;
    }
}
