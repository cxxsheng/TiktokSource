package X;

import Y.ARunnableS368S0100000_32;
import Y.ARunnableS41S0101000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0rua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610850rua extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1610840ruZ a;

    public C1610850rua(C1610840ruZ c1610840ruZ) {
        this.a = c1610840ruZ;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.a.setVisibility(0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int compoundPaddingRight;
        if (this.a.isViewValid()) {
            C1610840ruZ c1610840ruZ = this.a;
            if (c1610840ruZ.e != null) {
                c1610840ruZ.i.start();
                boolean z = false;
                if (this.a.c.getLayout() != null) {
                    int lineWidth = (int) this.a.c.getLayout().getLineWidth(0);
                    int width = this.a.c.getWidth();
                    if (width == 0) {
                        width = this.a.c.getMeasuredWidth();
                    }
                    compoundPaddingRight = lineWidth - ((width - this.a.c.getCompoundPaddingRight()) - this.a.c.getCompoundPaddingLeft());
                    if (compoundPaddingRight > 0) {
                        z = true;
                    }
                } else {
                    compoundPaddingRight = 0;
                }
                C1610840ruZ c1610840ruZ2 = this.a;
                long j = c1610840ruZ2.l - 1700;
                c1610840ruZ2.l = j;
                if (!z) {
                    View view = c1610840ruZ2.contentView;
                    ARunnableS368S0100000_32 aRunnableS368S0100000_32 = new ARunnableS368S0100000_32(this, 11);
                    if (j <= 0) {
                        j = 2000;
                    }
                    TimonTransmit.android_view_View_postDelayed(view, aRunnableS368S0100000_32, j);
                    return;
                }
                TimonTransmit.android_view_View_postDelayed(c1610840ruZ2.contentView, new ARunnableS41S0101000_32(this, compoundPaddingRight, 0), 500L);
            }
        }
    }
}
