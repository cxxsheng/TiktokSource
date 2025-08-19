package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.BubbleLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0OAJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ BubbleLayout b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C0OAI d;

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
        if (this.d.LJIILL == null) {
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
        this.d.LJIILL.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(ObjectAnimator.ofFloat(bubbleLayout3, "alpha", fArr3));
        C0OAI c0oai = this.d;
        AnimatorSet animatorSet = c0oai.LJIILL;
        if (this.c) {
            j = c0oai.LJIJ;
        } else {
            j = c0oai.LJIJI;
        }
        animatorSet.setDuration(j);
        this.d.getClass();
        TimonTransmit.android_animation_Animator_addListener(this.d.LJIILL, new AnimatorListenerAdapter() { // from class: X.0OAK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                C0OAJ c0oaj = this.a;
                if (c0oaj.c) {
                    c0oaj.b.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C0OAJ c0oaj = this.a;
                if (!c0oaj.c) {
                    c0oaj.b.setVisibility(8);
                    C0OAI c0oai2 = this.a.d;
                    AnimatorSet animatorSet2 = c0oai2.LJIILL;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        c0oai2.LJIILL.cancel();
                        c0oai2.LJIILL = null;
                    }
                    if (!c0oai2.LIZIZ.isFinishing() && c0oai2.isShowing()) {
                        try {
                            C0OAI.LIZJ(c0oai2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.bub4", "odes", "java/lang/Exception", ProfileManager.VERSION);
                            ECEventService.INSTANCE.monitorALog(e);
                        }
                    }
                }
            }
        });
        this.d.LJIILL.start();
    }

    public C0OAJ(C0OAI c0oai, int i, BubbleLayout bubbleLayout, boolean z) {
        this.d = c0oai;
        this.a = i;
        this.b = bubbleLayout;
        this.c = z;
    }
}
