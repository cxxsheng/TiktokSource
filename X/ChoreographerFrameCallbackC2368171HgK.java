package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import com.bytedance.lottie.LottieComposition;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1HgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class ChoreographerFrameCallbackC2368171HgK extends AbstractC2362451HTc implements Choreographer.FrameCallback {
    public boolean d;
    public long e;
    public float f;
    public int g;
    public LottieComposition j;
    public boolean k;
    public float c = 1.0f;
    public float h = -2.14748365E9f;
    public float i = 2.14748365E9f;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.k;
    }

    public final void LIZIZ() {
        LJIIIIZZ(true);
        LIZ(LJII());
    }

    public final boolean LJII() {
        if (this.c < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.LIZIZ();
    }

    public final float LIZJ() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.i;
        if (f == 2.14748365E9f) {
            return lottieComposition.LJIIJ;
        }
        return f;
    }

    public final float LJFF() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.h;
        if (f == -2.14748365E9f) {
            return lottieComposition.LJIIIZ;
        }
        return f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        LJIIIIZZ(true);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        float f;
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            f = 0.0f;
        } else {
            float f2 = this.f;
            float f3 = lottieComposition.LJIIIZ;
            f = (f2 - f3) / (lottieComposition.LJIIJ - f3);
        }
        return Float.valueOf(f);
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fLJFF;
        float fLIZJ;
        float fLJFF2;
        if (this.j == null) {
            return 0.0f;
        }
        if (LJII()) {
            fLJFF = LIZJ() - this.f;
            fLIZJ = LIZJ();
            fLJFF2 = LJFF();
        } else {
            fLJFF = this.f - LJFF();
            fLIZJ = LIZJ();
            fLJFF2 = LJFF();
        }
        return fLJFF / (fLIZJ - fLJFF2);
    }

    public final void LJIIIIZZ(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.d) {
            this.d = false;
            this.c = -this.c;
        }
    }

    public final void LJIIIZ(int i) {
        float f = i;
        if (this.f == f) {
            return;
        }
        this.f = C2366531Hdg.LIZIZ(f, LJFF(), LIZJ());
        this.e = System.nanoTime();
        Iterator it = ((CopyOnWriteArraySet) this.a).iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        float fAbs;
        float fLJFF;
        boolean z = false;
        if (this.k) {
            LJIIIIZZ(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        if (this.j != null && this.k) {
            long jNanoTime = System.nanoTime();
            long j2 = jNanoTime - this.e;
            LottieComposition lottieComposition = this.j;
            if (lottieComposition == null) {
                fAbs = Float.MAX_VALUE;
            } else {
                fAbs = (1.0E9f / lottieComposition.LJIIJJI) / Math.abs(this.c);
            }
            float f = j2 / fAbs;
            float f2 = this.f;
            if (LJII()) {
                f = -f;
            }
            float f3 = f2 + f;
            this.f = f3;
            float fLJFF2 = LJFF();
            float fLIZJ = LIZJ();
            if (f3 >= fLJFF2 && f3 <= fLIZJ) {
                z = true;
            }
            boolean z2 = !z;
            this.f = C2366531Hdg.LIZIZ(this.f, LJFF(), LIZJ());
            this.e = jNanoTime;
            Iterator it = ((CopyOnWriteArraySet) this.a).iterator();
            while (it.hasNext()) {
                ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
            }
            if (z2) {
                if (getRepeatCount() != -1 && this.g >= getRepeatCount()) {
                    this.f = LIZJ();
                    LJIIIIZZ(true);
                    LIZ(LJII());
                    return;
                }
                Iterator it2 = ((CopyOnWriteArraySet) this.b).iterator();
                while (it2.hasNext()) {
                    ((Animator.AnimatorListener) it2.next()).onAnimationRepeat(this);
                }
                this.g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    this.c = -this.c;
                } else {
                    if (LJII()) {
                        fLJFF = LIZJ();
                    } else {
                        fLJFF = LJFF();
                    }
                    this.f = fLJFF;
                }
                this.e = jNanoTime;
            }
        }
    }

    public final void LJIIJJI(int i, int i2) {
        float f;
        float f2;
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            f = -3.4028235E38f;
            f2 = Float.MAX_VALUE;
        } else {
            f = lottieComposition.LJIIIZ;
            f2 = lottieComposition.LJIIJ;
        }
        float f3 = i;
        this.h = C2366531Hdg.LIZIZ(f3, f, f2);
        float f4 = i2;
        this.i = C2366531Hdg.LIZIZ(f4, f, f2);
        LJIIIZ((int) C2366531Hdg.LIZIZ(this.f, f3, f4));
    }
}
