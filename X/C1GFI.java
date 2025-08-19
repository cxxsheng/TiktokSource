package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFI implements C1GFL {
    public boolean LIZ;
    public final /* synthetic */ View LIZIZ;
    public final /* synthetic */ C0OV6 LIZJ;
    public final /* synthetic */ int LIZLLL;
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
        float width;
        View view = this.LIZIZ;
        C0OV6 c0ov6 = this.LIZJ;
        int i = this.LIZLLL;
        final Function0<Unit> function0 = this.LJ;
        view.setAlpha(0.05f);
        view.setScaleX(0.5f);
        view.setScaleY(0.5f);
        if (c0ov6.LJIL()) {
            width = view.getWidth();
        } else {
            width = 0.0f;
        }
        view.setPivotX(width);
        view.setPivotY(i);
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        viewPropertyAnimatorScaleY.setDuration(160L);
        viewPropertyAnimatorScaleY.setInterpolator(new C1GFH());
        viewPropertyAnimatorScaleY.setListener(new AnimatorListenerAdapter() { // from class: X.1GFJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1GFI c1gfi = this.a;
                if (!c1gfi.LIZ) {
                    c1gfi.LIZ = true;
                    c1gfi.LJFF.invoke();
                }
            }
        }).start();
    }

    public C1GFI(View view, C0OV6 c0ov6, int i, Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZIZ = view;
        this.LIZJ = c0ov6;
        this.LIZLLL = i;
        this.LJ = function0;
        this.LJFF = function02;
    }
}
