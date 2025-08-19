package X;

import android.view.animation.Animation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0hDC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class AnimationAnimationListenerC1199550hDC implements Animation.AnimationListener {
    public final /* synthetic */ Function0<Unit> a;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public AnimationAnimationListenerC1199550hDC(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.invoke();
    }
}
