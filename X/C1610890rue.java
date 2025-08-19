package X;

import Y.ARunnableS368S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0rue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610890rue extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1610850rua a;

    public C1610890rue(C1610850rua c1610850rua) {
        this.a = c1610850rua;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1610840ruZ c1610840ruZ = this.a.a;
        View view = c1610840ruZ.contentView;
        ARunnableS368S0100000_32 aRunnableS368S0100000_32 = new ARunnableS368S0100000_32(this, 12);
        long j = c1610840ruZ.l;
        long j2 = 500;
        if (j > 2000) {
            j2 = 500 + (j - 2000);
        }
        TimonTransmit.android_view_View_postDelayed(view, aRunnableS368S0100000_32, j2);
    }
}
