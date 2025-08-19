package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.bytedance.android.ui.ec.widget.popup.BubbleLayout;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0O9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC619060O9t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ BubbleLayout b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BubblePopupWindow d;

    @Override // java.lang.Runnable
    public final void run() {
        int measuredWidth;
        int bubbleOffset;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        long j;
        if (this.d.LJIILJJIL == null) {
            return;
        }
        int i = this.a;
        if (i != 3) {
            if (i != 5) {
                if (i != 48) {
                    if (i != 80) {
                        measuredWidth = 0;
                        bubbleOffset = 0;
                    } else {
                        measuredWidth = (int) this.b.getBubbleOffset();
                        bubbleOffset = 0;
                    }
                } else {
                    measuredWidth = (int) this.b.getBubbleOffset();
                    bubbleOffset = this.b.getMeasuredHeight();
                }
            } else {
                bubbleOffset = (int) this.b.getBubbleOffset();
                measuredWidth = 0;
            }
        } else {
            measuredWidth = this.b.getMeasuredWidth();
            bubbleOffset = (int) this.b.getBubbleOffset();
        }
        this.b.setPivotY(bubbleOffset);
        this.b.setPivotX(measuredWidth);
        BubbleLayout bubbleLayout = this.b;
        float[] fArr = new float[2];
        boolean z = this.c;
        float f6 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bubbleLayout, "scaleX", fArr);
        BubbleLayout bubbleLayout2 = this.b;
        float[] fArr2 = new float[2];
        boolean z2 = this.c;
        if (z2) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (z2) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        fArr2[1] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bubbleLayout2, "scaleY", fArr2);
        BubbleLayout bubbleLayout3 = this.b;
        float[] fArr3 = new float[2];
        boolean z3 = this.c;
        if (z3) {
            f5 = 0.0f;
        } else {
            f5 = 1.0f;
        }
        fArr3[0] = f5;
        if (z3) {
            f6 = 1.0f;
        }
        fArr3[1] = f6;
        this.d.LJIILJJIL.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(ObjectAnimator.ofFloat(bubbleLayout3, "alpha", fArr3));
        BubblePopupWindow bubblePopupWindow = this.d;
        AnimatorSet animatorSet = bubblePopupWindow.LJIILJJIL;
        if (this.c) {
            j = bubblePopupWindow.LJIILLIIL;
        } else {
            j = bubblePopupWindow.LJIIZILJ;
        }
        animatorSet.setDuration(j);
        this.d.getClass();
        TimonTransmit.android_animation_Animator_addListener(this.d.LJIILJJIL, new AnimatorListenerAdapter() { // from class: X.0O9u
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                RunnableC619060O9t runnableC619060O9t = this.a;
                if (runnableC619060O9t.c) {
                    runnableC619060O9t.b.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RunnableC619060O9t runnableC619060O9t = this.a;
                if (!runnableC619060O9t.c) {
                    runnableC619060O9t.b.setVisibility(8);
                    this.a.d.onDestroy();
                }
            }
        });
        this.d.LJIILJJIL.start();
    }

    public RunnableC619060O9t(BubblePopupWindow bubblePopupWindow, int i, BubbleLayout bubbleLayout, boolean z) {
        this.d = bubblePopupWindow;
        this.a = i;
        this.b = bubbleLayout;
        this.c = z;
    }
}
