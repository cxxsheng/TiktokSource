package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03YL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03YL extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ Function0<Unit> b;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.setVisibility(8);
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        animation.cancel();
    }

    public C03YL(View view, Function0<Unit> function0) {
        this.a = view;
        this.b = function0;
    }
}
