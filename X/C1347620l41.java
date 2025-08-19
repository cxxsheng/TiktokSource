package X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import com.bytedance.animator.typeannotation.RenderProperty;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0l41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347620l41 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final Object LIZ;
    public long LIZIZ;
    public View LIZJ;
    public float LIZLLL;
    public float LJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;

    public final void LIZLLL() {
        Object obj = this.LIZ;
        if (obj instanceof ValueAnimator) {
            ((ValueAnimator) obj).removeAllUpdateListeners();
        }
    }

    public C1347620l41(Object origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
        this.LJIIIIZZ = origin instanceof C2231971CHg;
    }

    public final void LIZIZ(String by) {
        Intrinsics.checkNotNullParameter(by, "by");
        Object obj = this.LIZ;
        if (obj instanceof Animator) {
            ((Animator) obj).end();
        } else {
            if (!(obj instanceof C2231971CHg)) {
                return;
            }
            LIZ(Intrinsics.stringPlus(by, "_end"));
        }
    }

    public final void LIZJ(String by) {
        Intrinsics.checkNotNullParameter(by, "by");
        Object obj = this.LIZ;
        if (obj instanceof Animator) {
            ((Animator) obj).pause();
        } else {
            if (!(obj instanceof C2231971CHg)) {
                return;
            }
            LIZ(Intrinsics.stringPlus(by, "_pause"));
        }
    }

    public final void LIZ(String by) {
        Intrinsics.checkNotNullParameter(by, "by");
        Object obj = this.LIZ;
        if (obj instanceof Animator) {
            ((Animator) obj).cancel();
            return;
        }
        if (obj instanceof Animation) {
            ((Animation) obj).cancel();
        } else {
            if (!(obj instanceof C2231971CHg)) {
                return;
            }
            Animator animator = ((C2231971CHg) obj).LIZ;
            if (animator != null) {
                animator.cancel();
            }
            LJ(false);
        }
    }

    public final void LJFF(String by) {
        Intrinsics.checkNotNullParameter(by, "by");
        Object obj = this.LIZ;
        if (obj instanceof Animator) {
            ((Animator) obj).start();
            return;
        }
        if (obj instanceof Animation) {
            ((Animation) obj).start();
        } else {
            if (!(obj instanceof C2231971CHg)) {
                return;
            }
            ((C2231971CHg) obj).LIZLLL();
            LJ(true);
        }
    }

    public final void LJ(boolean z) {
        C2231971CHg c2231971CHg;
        Animator animator;
        Animator animator2;
        TimeInterpolator interpolator;
        this.LJI = z;
        if (z) {
            if (this.LJII) {
                this.LIZIZ = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (!this.LJII) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        View view = this.LIZJ;
        if (view == null) {
            return;
        }
        Object obj = this.LIZ;
        if (!(obj instanceof C2231971CHg) || (c2231971CHg = (C2231971CHg) obj) == null || (animator = c2231971CHg.LIZ) == null) {
            return;
        }
        long duration = animator.getDuration();
        if (duration <= 0) {
            return;
        }
        Object obj2 = this.LIZ;
        if (obj2 instanceof Animator) {
            interpolator = ((Animator) obj2).getInterpolator();
        } else if (obj2 instanceof Animation) {
            interpolator = ((Animation) obj2).getInterpolator();
        } else {
            if ((obj2 instanceof C2231971CHg) && (animator2 = ((C2231971CHg) obj2).LIZ) != null) {
                interpolator = animator2.getInterpolator();
            }
            interpolator = new LinearInterpolator();
            RenderProperty.VIEW_PROPERTY[this.LJFF].set(view, Float.valueOf(interpolator.getInterpolation(RangesKt___RangesKt.coerceAtMost(jCurrentTimeMillis / duration, 1.0f)) * (this.LJ - this.LIZLLL)));
        }
        if (interpolator == null) {
            interpolator = new LinearInterpolator();
        }
        RenderProperty.VIEW_PROPERTY[this.LJFF].set(view, Float.valueOf(interpolator.getInterpolation(RangesKt___RangesKt.coerceAtMost(jCurrentTimeMillis / duration, 1.0f)) * (this.LJ - this.LIZLLL)));
    }
}
