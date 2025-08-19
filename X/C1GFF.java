package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFF implements C1GFL {
    public boolean LIZ;
    public final /* synthetic */ View LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ float LIZLLL;
    public final /* synthetic */ Function0<Unit> LJ;
    public final /* synthetic */ Function0<Unit> LJFF;

    @Override // X.C1GFL
    public final void onCanceled() {
        onAnimEnd();
    }

    @Override // X.C1GFL
    public final void LIZ() {
        if (!this.LIZ) {
            this.LIZ = true;
            this.LJFF.invoke();
        }
    }

    @Override // X.C1GFL
    public final void onAnimEnd() {
        View view = this.LIZIZ;
        int i = this.LIZJ;
        float f = this.LIZLLL;
        final Function0<Unit> function0 = this.LJ;
        view.setAlpha(0.05f);
        view.setScaleX(0.05f);
        view.setScaleY(0.05f);
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(i * f);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        viewPropertyAnimatorScaleY.setDuration(160L);
        viewPropertyAnimatorScaleY.setInterpolator(new C1GFH());
        viewPropertyAnimatorScaleY.setListener(new AnimatorListenerAdapter() { // from class: X.1GFG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1GFF c1gff = this.a;
                if (!c1gff.LIZ) {
                    c1gff.LIZ = true;
                    c1gff.LJFF.invoke();
                }
            }
        }).start();
    }

    public C1GFF(View view, int i, float f, Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZIZ = view;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = function0;
        this.LJFF = function02;
    }
}
