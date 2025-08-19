package X;

import android.animation.Animator;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215202193t extends AnonymousClass1941 {
    public Animator LIZJ;
    public Animator LIZLLL;

    @Override // X.AnonymousClass1941
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.AnonymousClass1941
    public final void LIZLLL() {
        super.LIZLLL();
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.cancel();
        }
        this.LIZJ = null;
        Animator animator2 = this.LIZLLL;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.LIZLLL = null;
    }

    public final void LJFF() {
        Animatable animatable;
        AnimatedDrawable2 animatedDrawable2;
        AnimatedDrawable2 animatedDrawable22;
        C215201193s c215201193s = this.LIZ;
        if (c215201193s.LJIILLIIL) {
            c215201193s.LJI.setAlpha(0.0f);
            this.LIZ.LJII.setAlpha(1.0f);
            DraweeController controller = this.LIZ.LJI.getController();
            Animatable animatable2 = null;
            if (controller != null) {
                animatable = controller.getAnimatable();
            } else {
                animatable = null;
            }
            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable22 = (AnimatedDrawable2) animatable) != null) {
                animatedDrawable22.stop();
            }
            DraweeController controller2 = this.LIZ.LJII.getController();
            if (controller2 != null) {
                animatable2 = controller2.getAnimatable();
            }
            if ((animatable2 instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable2) != null) {
                animatedDrawable2.stop();
                animatedDrawable2.jumpToFrame(animatedDrawable2.getFrameCount() - 1);
            }
        }
    }

    @Override // X.AnonymousClass1941
    public final void LIZ() {
        PointF pointFLIZ;
        int i;
        this.LIZ.LJI("hanging");
        this.LIZ.LJIIIIZZ.setVisibility(8);
        this.LIZ.LJ.setClickable(false);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1949
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LJ.setAlpha(0.0f);
            }
        });
        C215201193s c215201193s = this.LIZ;
        C193T c193t = c215201193s.LJIIJ;
        if (c193t != null) {
            c193t.LJI(false);
            this.LIZ.LIZ.setVisibility(8);
        } else {
            if (c215201193s.LJIILIIL && ((i = c215201193s.LJIILJJIL) != 0 || c215201193s.LJIILL != null)) {
                pointFLIZ = c215201193s.LJIILL;
                if (pointFLIZ == null) {
                    pointFLIZ = c215201193s.LIZJ(i);
                }
            } else {
                pointFLIZ = c215201193s.LIZ();
            }
            float translationY = this.LIZ.LJFF.getTranslationY();
            float f = pointFLIZ.y;
            if (translationY != f) {
                Animator animatorLIZ = C676860Qa1.LIZ(f, this.LIZ.LJFF);
                this.LIZLLL = animatorLIZ;
                animatorLIZ.start();
            }
            C215201193s c215201193s2 = this.LIZ;
            Point point = new Point((int) this.LIZ.LJFF.getTranslationX(), (int) this.LIZ.LJFF.getTranslationY());
            c215201193s2.getClass();
            AdPlayFunView adPlayFunView = c215201193s2.LIZ;
            adPlayFunView.getClass();
            C21415818kj.LIZLLL(adPlayFunView.j, true, "become_widget", point, null);
        }
        if (this.LIZ.LJFF()) {
            LJFF();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215202193t(C215201193s stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
    }
}
