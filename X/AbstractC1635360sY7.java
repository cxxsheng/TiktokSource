package X;

import android.view.Choreographer;
import com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sY7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1635360sY7 {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public ChoreographerFrameCallbackC1635370sY8 LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public volatile boolean LJIILIIL;

    public final void start() {
        LIZJ();
    }

    public final void resume() {
        if (!this.LJIILIIL) {
            return;
        }
        this.LJIILIIL = false;
        LIZJ();
    }

    public final void LIZ() {
        int i;
        if (this.LJI) {
            i = this.LIZIZ;
        } else {
            i = 0;
        }
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = (ValueFrameAnimator.FractionFrameAnimator) this;
        float f = i / this.LIZIZ;
        fractionFrameAnimator.LJIJI = f;
        fractionFrameAnimator.LJIILJJIL.invoke(Float.valueOf(f));
        ChoreographerFrameCallbackC1635370sY8 choreographerFrameCallbackC1635370sY8 = this.LJII;
        if (choreographerFrameCallbackC1635370sY8 != null) {
            Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1635370sY8);
            this.LJII = null;
        }
        fractionFrameAnimator.LJIILLIIL.invoke();
    }

    public final void LIZIZ() {
        int i;
        if (this.LJI) {
            i = this.LJIIIIZZ;
        } else {
            i = (this.LIZIZ - this.LJIIIIZZ) - 1;
        }
        ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = (ValueFrameAnimator.FractionFrameAnimator) this;
        float f = i / this.LIZIZ;
        fractionFrameAnimator.LJIJI = f;
        fractionFrameAnimator.LJIILJJIL.invoke(Float.valueOf(f));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0sY8] */
    public final void LIZJ() {
        long j = 0;
        if (this.LIZJ == 0) {
            this.LJIIIIZZ = this.LIZIZ - 1;
            LIZIZ();
            LIZ();
        } else {
            if (this.LJII != null) {
                return;
            }
            this.LJII = new Choreographer.FrameCallback() { // from class: X.0sY8
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Scheduled ");
                    sb.append(this.a);
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
                @Override // android.view.Choreographer.FrameCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void doFrame(long r10) {
                    /*
                        r9 = this;
                        X.0sY7 r5 = r9.a
                        boolean r1 = r5.LJIIJJI
                        r0 = 0
                        if (r1 == 0) goto L2b
                        r5.LJIIJJI = r0
                        long r2 = java.lang.System.currentTimeMillis()
                        long r0 = r5.LJIIJ
                        long r2 = r2 - r0
                        r5.LJIIIZ = r2
                        r0 = r5
                        com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator$FractionFrameAnimator r0 = (com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator.FractionFrameAnimator) r0
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJIILL
                        r0.invoke()
                        r5.LIZIZ()
                    L1d:
                        X.0sY7 r0 = r9.a
                        X.0sY8 r1 = r0.LJII
                        if (r1 == 0) goto L2a
                        android.view.Choreographer r0 = android.view.Choreographer.getInstance()
                        r0.postFrameCallback(r1)
                    L2a:
                        return
                    L2b:
                        long r2 = java.lang.System.currentTimeMillis()
                        long r0 = r5.LJIIIZ
                        long r2 = r2 - r0
                        double r7 = (double) r2
                        r1 = 0
                        int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                        if (r0 < 0) goto L1d
                        int r6 = r5.LIZIZ
                        double r0 = (double) r6
                        double r7 = r7 * r0
                        long r2 = r5.LIZJ
                        double r0 = (double) r2
                        double r7 = r7 / r0
                        long r3 = (long) r7
                        boolean r0 = r5.LJ
                        if (r0 == 0) goto L75
                        int r0 = r5.LJIIIIZZ
                        long r1 = (long) r0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L71
                        int r0 = r5.LJIIL
                        int r0 = r0 * r6
                        int r6 = r6 + r0
                        long r1 = (long) r6
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L71
                        r0 = r5
                        com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator$FractionFrameAnimator r0 = (com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator.FractionFrameAnimator) r0
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJIIZILJ
                        if (r0 == 0) goto L60
                        r0.invoke()
                    L60:
                        int r2 = r5.LJIIL
                        int r1 = r5.LJFF
                        if (r2 < r1) goto L6d
                        r0 = -1
                        if (r1 == r0) goto L6d
                        r5.LIZ()
                        goto L1d
                    L6d:
                        int r0 = r2 + 1
                        r5.LJIIL = r0
                    L71:
                        int r0 = r5.LIZIZ
                        long r0 = (long) r0
                        long r3 = r3 % r0
                    L75:
                        int r0 = r5.LJIIIIZZ
                        long r1 = (long) r0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L1d
                        boolean r0 = r5.LJ
                        if (r0 != 0) goto L8b
                        int r0 = r5.LIZIZ
                        long r1 = (long) r0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L8b
                        r5.LIZ()
                        goto L1d
                    L8b:
                        int r0 = (int) r3
                        r5.LJIIIIZZ = r0
                        r5.LIZIZ()
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ChoreographerFrameCallbackC1635370sY8.doFrame(long):void");
                }
            };
            if (this.LJIIJJI) {
                j = this.LIZLLL;
            }
            Choreographer.getInstance().postFrameCallbackDelayed(this.LJII, j);
        }
    }

    public final void cancel() {
        boolean z;
        if (this.LJII != null) {
            z = true;
        } else {
            z = false;
        }
        pause();
        this.LJIIIIZZ = 0;
        this.LJIIJ = 0L;
        this.LJIIJJI = true;
        this.LJIILIIL = false;
        this.LJIIL = 0;
        if (z) {
            ValueFrameAnimator.FractionFrameAnimator fractionFrameAnimator = (ValueFrameAnimator.FractionFrameAnimator) this;
            Function0<Unit> function0 = fractionFrameAnimator.LJIJ;
            if (function0 != null) {
                function0.invoke();
            }
            fractionFrameAnimator.LJIILLIIL.invoke();
        }
    }

    public final void pause() {
        if (this.LJII != null) {
            this.LJIIJ = System.currentTimeMillis() - this.LJIIIZ;
            this.LJIIJJI = true;
            this.LJIILIIL = true;
            ChoreographerFrameCallbackC1635370sY8 choreographerFrameCallbackC1635370sY8 = this.LJII;
            if (choreographerFrameCallbackC1635370sY8 != null) {
                Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1635370sY8);
                this.LJII = null;
            }
        }
    }

    public final String toString() {
        String strRelease;
        ChoreographerFrameCallbackC1635370sY8 choreographerFrameCallbackC1635370sY8 = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameAnimator '");
        sb.append(this.LIZ);
        sb.append("' @");
        sb.append(System.identityHashCode(this));
        if (choreographerFrameCallbackC1635370sY8 == null) {
            strRelease = " (stopped)";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" (running ");
            sb2.append(this.LJIIIIZZ);
            sb2.append('/');
            sb2.append(this.LIZIZ);
            sb2.append(" frame)");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public AbstractC1635360sY7(String name, int i, long j, long j2, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = true;
        this.LJIIIIZZ = 0;
        this.LJIIJ = 0L;
        this.LJIIJJI = true;
        this.LJIILIIL = false;
        this.LJIIL = 0;
    }
}
