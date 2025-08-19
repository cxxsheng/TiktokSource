package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SYT, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYT implements C0SYR {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final C0SYV LIZLLL;
    public AnimatorSet LJ;
    public int LJFF;
    public int LJI;
    public ObjectAnimator LJII;
    public ObjectAnimator LJIIIIZZ;

    @Override // X.C0SYR
    public final void onDestroy() {
        AnimatorSet animatorSet = this.LJ;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJ = null;
    }

    public final void LIZJ(int i, FixBubbleLayout fixBubbleLayout) {
        AnimatorSet animatorSet = this.LJ;
        if (animatorSet == null) {
            this.LJ = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            AnimatorSet animatorSet2 = this.LJ;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
        }
        if (fixBubbleLayout instanceof FixBubbleLayout) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 48) {
                        if (i == 80) {
                            this.LJFF = (int) (fixBubbleLayout.getX() + fixBubbleLayout.getBubbleOffset());
                            this.LJI = (int) fixBubbleLayout.getY();
                        }
                    } else {
                        this.LJFF = (int) (fixBubbleLayout.getX() + fixBubbleLayout.getBubbleOffset());
                        this.LJI = (int) (fixBubbleLayout.getY() + fixBubbleLayout.getMeasuredHeight());
                    }
                } else {
                    this.LJFF = (int) fixBubbleLayout.getX();
                    this.LJI = (int) (fixBubbleLayout.getY() + fixBubbleLayout.getBubbleOffset());
                }
            } else {
                this.LJFF = (int) (fixBubbleLayout.getX() + fixBubbleLayout.getMeasuredWidth());
                this.LJI = (int) (fixBubbleLayout.getY() + fixBubbleLayout.getBubbleOffset());
            }
            fixBubbleLayout.setPivotY(this.LJI);
            fixBubbleLayout.setPivotX(this.LJFF);
        }
    }

    @Override // X.C0SYR
    public final void LIZ(View view, int i, C0SYO c0syo) {
        Intrinsics.checkNotNullParameter(view, "view");
        FixBubbleLayout fixBubbleLayout = (FixBubbleLayout) view;
        LIZJ(i, fixBubbleLayout);
        LIZLLL(fixBubbleLayout, true, null);
    }

    @Override // X.C0SYR
    public final void LIZIZ(FixBubbleLayout view, int i, C0SYQ c0syq) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZJ(i, view);
        LIZLLL(view, false, c0syq);
    }

    public final void LIZLLL(final FixBubbleLayout fixBubbleLayout, final boolean z, final C0SYQ c0syq) {
        float f;
        float f2;
        float f3;
        AnimatorSet animatorSet;
        long j;
        AnimatorSet.Builder builderPlay;
        float[] fArr = new float[2];
        float f4 = 0.0f;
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
        this.LJII = ObjectAnimator.ofFloat(fixBubbleLayout, "scaleX", fArr);
        float[] fArr2 = new float[2];
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (z) {
            f4 = 1.0f;
        }
        fArr2[1] = f4;
        this.LJIIIIZZ = ObjectAnimator.ofFloat(fixBubbleLayout, "scaleY", fArr2);
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null && (builderPlay = animatorSet2.play(this.LJII)) != null) {
            builderPlay.with(this.LJIIIIZZ);
        }
        AnimatorSet animatorSet3 = this.LJ;
        if (animatorSet3 != null) {
            if (z) {
                j = this.LIZIZ;
            } else {
                j = this.LIZJ;
            }
            animatorSet3.setDuration(j);
        }
        if (this.LIZ && (animatorSet = this.LJ) != null) {
            animatorSet.setInterpolator(new OvershootInterpolator(1.0f));
        }
        AnimatorSet animatorSet4 = this.LJ;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0SYP
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z) {
                        fixBubbleLayout.setVisibility(8);
                        this.LIZLLL.dismiss();
                    }
                    C0SYO c0syo = c0syq;
                    if (c0syo != null) {
                        c0syo.onAnimEnd();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (z) {
                        fixBubbleLayout.setVisibility(0);
                    }
                    C0SYO c0syo = c0syq;
                    if (c0syo != null) {
                        c0syo.onAnimStart();
                    }
                }
            });
        }
        AnimatorSet animatorSet5 = this.LJ;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    public C0SYT(boolean z, long j, long j2, C0SYV popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = popupWindow;
    }
}
