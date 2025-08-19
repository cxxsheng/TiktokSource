package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1HgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class ChoreographerFrameCallbackC2368281HgV extends AbstractC2362461HTd implements Choreographer.FrameCallback {

    /* renamed from: m, reason: collision with root package name */
    public static InterfaceC2335011GLo f4994m = new InterfaceC2335011GLo() { // from class: X.1GLn
        @Override // X.InterfaceC2335011GLo
        public final void LIZ(Choreographer.FrameCallback frameCallback) {
            Choreographer.getInstance().postFrameCallback(frameCallback);
        }

        @Override // X.InterfaceC2335011GLo
        public final void LIZIZ(Choreographer.FrameCallback frameCallback) {
            Choreographer.getInstance().removeFrameCallback(frameCallback);
        }
    };
    public boolean d;
    public long e;
    public float f;
    public int g;
    public LottieComposition j;
    public boolean k;
    public C2368531Hgu l;
    public float c = 1.0f;
    public float h = -2.14748365E9f;
    public float i = 2.14748365E9f;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.k;
    }

    public final void LIZJ() {
        LJIIJJI(true);
        LIZ(LJIIIZ());
    }

    public final boolean LJIIIZ() {
        if (this.c < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(LJFF());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.getDuration();
    }

    public final float LJFF() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.f - lottieComposition.getStartFrame()) / (this.j.getEndFrame() - this.j.getStartFrame());
    }

    public final float LJII() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.i;
        if (f == 2.14748365E9f) {
            return lottieComposition.getEndFrame();
        }
        return f;
    }

    public final float LJIIIIZZ() {
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.h;
        if (f == -2.14748365E9f) {
            return lottieComposition.getStartFrame();
        }
        return f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        LJIIJJI(true);
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fLJIIIIZZ;
        float fLJII;
        float fLJIIIIZZ2;
        if (this.j == null) {
            return 0.0f;
        }
        if (LJIIIZ()) {
            fLJIIIIZZ = LJII() - this.f;
            fLJII = LJII();
            fLJIIIIZZ2 = LJIIIIZZ();
        } else {
            fLJIIIIZZ = this.f - LJIIIIZZ();
            fLJII = LJII();
            fLJIIIIZZ2 = LJIIIIZZ();
        }
        return fLJIIIIZZ / (fLJII - fLJIIIIZZ2);
    }

    public final void LJIIJJI(boolean z) {
        f4994m.LIZIZ(this);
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

    public final void LJIILIIL(int i) {
        float f = i;
        if (this.f == f) {
            return;
        }
        this.f = C2366561Hdj.LIZIZ(f, LJIIIIZZ(), LJII());
        if (C2368421Hgj.LIZJ.LIZ) {
            this.e = 0L;
        } else {
            this.e = System.nanoTime();
        }
        Iterator it = ((CopyOnWriteArraySet) this.a).iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (C662402bT.LIZ.booleanValue()) {
            if (C662102bQ.LIZJ) {
                LIZIZ(j);
                return;
            } else {
                Choreographer.getInstance().removeFrameCallback(this);
                Choreographer.getInstance().postFrameCallback(this);
                return;
            }
        }
        LIZIZ(j);
    }

    public final void LIZIZ(long j) {
        long j2;
        float frameRate;
        boolean z;
        float fLJIIIIZZ;
        float fLJII;
        if (this.k) {
            LJIIJJI(false);
            f4994m.LIZ(this);
        }
        if (this.j != null && this.k) {
            C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
            if (c2368311HgY.LIZ) {
                long j3 = this.e;
                if (j3 == 0) {
                    j2 = 0;
                } else {
                    j2 = j - j3;
                }
                if (c2368311HgY.LIZJ) {
                    if (this.l == null) {
                        this.l = new C2368531Hgu();
                    }
                    C2368531Hgu c2368531Hgu = this.l;
                    if (c2368531Hgu != null) {
                        float frameRate2 = this.j.getFrameRate();
                        if (c2368531Hgu.LIZ != frameRate2) {
                            c2368531Hgu.LIZ = frameRate2;
                            if (frameRate2 >= 24.0f) {
                                if (C2367691HfY.LIZ) {
                                    c2368531Hgu.LIZJ = 32000000L;
                                } else {
                                    c2368531Hgu.LIZJ = 16000000L;
                                }
                            } else if (C2367691HfY.LIZ) {
                                c2368531Hgu.LIZJ = 48000000L;
                            } else {
                                c2368531Hgu.LIZJ = 32000000L;
                            }
                        }
                        long j4 = c2368531Hgu.LIZIZ;
                        if (j4 > 0 && j - j4 < c2368531Hgu.LIZJ) {
                            return;
                        } else {
                            c2368531Hgu.LIZIZ = j;
                        }
                    }
                }
            } else {
                j = System.nanoTime();
                j2 = j - this.e;
            }
            LottieComposition lottieComposition = this.j;
            if (lottieComposition == null) {
                frameRate = Float.MAX_VALUE;
            } else {
                frameRate = (1.0E9f / lottieComposition.getFrameRate()) / Math.abs(this.c);
            }
            float f = j2 / frameRate;
            float f2 = this.f;
            if (LJIIIZ()) {
                f = -f;
            }
            float f3 = f2 + f;
            this.f = f3;
            float fLJIIIIZZ2 = LJIIIIZZ();
            float fLJII2 = LJII();
            if (f3 >= fLJIIIIZZ2 && f3 <= fLJII2) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            this.f = C2366561Hdj.LIZIZ(this.f, LJIIIIZZ(), LJII());
            this.e = j;
            Iterator it = ((CopyOnWriteArraySet) this.a).iterator();
            while (it.hasNext()) {
                ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
            }
            if (z2) {
                if (getRepeatCount() != -1 && this.g >= getRepeatCount()) {
                    if (c2368311HgY.LIZ) {
                        if (this.c < 0.0f) {
                            fLJII = LJIIIIZZ();
                        } else {
                            fLJII = LJII();
                        }
                        this.f = fLJII;
                    } else {
                        this.f = LJII();
                    }
                    LJIIJJI(true);
                    LIZ(LJIIIZ());
                } else {
                    Iterator it2 = ((CopyOnWriteArraySet) this.b).iterator();
                    while (it2.hasNext()) {
                        ((Animator.AnimatorListener) it2.next()).onAnimationRepeat(this);
                    }
                    this.g++;
                    if (getRepeatMode() == 2) {
                        this.d = !this.d;
                        this.c = -this.c;
                    } else {
                        if (LJIIIZ()) {
                            fLJIIIIZZ = LJII();
                        } else {
                            fLJIIIIZZ = LJIIIIZZ();
                        }
                        this.f = fLJIIIIZZ;
                    }
                    this.e = j;
                }
            }
            if (this.j != null) {
                float f4 = this.f;
                if (f4 < this.h || f4 > this.i) {
                    IllegalStateException illegalStateException = new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resId=");
                    sb.append(this.j.errorReportResId);
                    C2368341Hgb.LIZ(illegalStateException, StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void LJIILL(int i, int i2) {
        float startFrame;
        float endFrame;
        LottieComposition lottieComposition = this.j;
        if (lottieComposition == null) {
            startFrame = -3.4028235E38f;
        } else {
            startFrame = lottieComposition.getStartFrame();
        }
        LottieComposition lottieComposition2 = this.j;
        if (lottieComposition2 == null) {
            endFrame = Float.MAX_VALUE;
        } else {
            endFrame = lottieComposition2.getEndFrame();
        }
        float f = i;
        this.h = C2366561Hdj.LIZIZ(f, startFrame, endFrame);
        float f2 = i2;
        this.i = C2366561Hdj.LIZIZ(f2, startFrame, endFrame);
        LJIILIIL((int) C2366561Hdj.LIZIZ(this.f, f, f2));
    }
}
