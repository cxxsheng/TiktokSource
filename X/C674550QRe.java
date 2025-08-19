package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.aweme.brush.BrushPanelView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674550QRe extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public boolean a;
    public final /* synthetic */ BrushPanelView b;

    public C674550QRe(BrushPanelView brushPanelView) {
        this.b = brushPanelView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!this.a) {
            this.b.setVisibility(4);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.a) {
            this.b.setVisibility(0);
        }
    }
}
