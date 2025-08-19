package X;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358330lLI {
    public final List<InterfaceC421280GXb<?>> LIZ = new ArrayList();
    public Interpolator LIZIZ = new AccelerateDecelerateInterpolator();
    public long LIZJ = 300;
    public final List<Animator.AnimatorListener> LIZLLL = new ArrayList();

    public final void LIZIZ(final Object obj, final Object obj2, final TypeEvaluator evaluator, final Function1 updateAction) {
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        ((ArrayList) this.LIZ).add(new InterfaceC421280GXb<T>(obj, obj2, evaluator, updateAction) { // from class: X.0lLJ
            public final T LIZ;
            public final T LIZIZ;
            public final TypeEvaluator<T> LIZJ;
            public final Function1<T, Unit> LIZLLL;

            @Override // X.InterfaceC421280GXb
            public final void update(float f) {
                this.LIZLLL.invoke(this.LIZJ.evaluate(f, this.LIZ, this.LIZIZ));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(evaluator, "evaluator");
                Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                this.LIZ = obj;
                this.LIZIZ = obj2;
                this.LIZJ = evaluator;
                this.LIZLLL = updateAction;
            }
        });
    }

    public static void LIZ(C1358330lLI c1358330lLI, final Function1 onEnd, final Function1 onStart, final Function1 onCancel, int i) {
        final AFLambdaS387S0000000_29 onRepeat;
        if ((i & 1) != 0) {
            onEnd = AFLambdaS387S0000000_29.get$arr$(450);
        }
        if ((i & 2) != 0) {
            onStart = AFLambdaS387S0000000_29.get$arr$(451);
        }
        if ((i & 4) != 0) {
            onCancel = AFLambdaS387S0000000_29.get$arr$(452);
        }
        if ((i & 8) != 0) {
            onRepeat = AFLambdaS387S0000000_29.get$arr$(453);
        } else {
            onRepeat = null;
        }
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onRepeat, "onRepeat");
        ((ArrayList) c1358330lLI.LIZLLL).add(new Animator.AnimatorListener() { // from class: X.03cX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onCancel.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onEnd.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onRepeat.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                onStart.invoke(animator);
            }
        });
    }
}
