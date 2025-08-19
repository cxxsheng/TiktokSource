package X;

import O.O;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.bubble.FixBubbleLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FX4, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FX4 implements C1FX5 {
    public final Context LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final C1FXA LIZLLL;
    public AnimatorSet LJ;
    public ObjectAnimator LJFF;
    public ObjectAnimator LJI;

    @Override // X.C1FX5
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

    public C1FX4(Context context, C1FXG c1fxg) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 200L;
        this.LIZJ = 200L;
        this.LIZLLL = c1fxg;
        UIUtils.dip2Px(context, 15.0f);
    }

    @Override // X.C1FX5
    public final void LIZ(FixBubbleLayout view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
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
        LIZJ(view, i, true, null);
    }

    @Override // X.C1FX5
    public final void LIZIZ(FixBubbleLayout view, int i, C1FX6 c1fx6) {
        Intrinsics.checkNotNullParameter(view, "view");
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
        LIZJ(view, i, false, c1fx6);
    }

    public final void LIZJ(final FixBubbleLayout fixBubbleLayout, int i, final boolean z, final C1FX6 c1fx6) {
        float f;
        float fDip2Px;
        float f2;
        long j;
        AnimatorSet.Builder builderPlay;
        float[] fArr = new float[2];
        float f3 = 1.0f;
        float f4 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (!z) {
            f3 = 0.0f;
        }
        fArr[1] = f3;
        this.LJFF = ObjectAnimator.ofFloat(fixBubbleLayout, "alpha", fArr);
        if (i == 80) {
            fDip2Px = -UIUtils.dip2Px(this.LIZ, 15.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(this.LIZ, 15.0f);
        }
        float[] fArr2 = new float[2];
        if (z) {
            f2 = fDip2Px;
        } else {
            f2 = 0.0f;
        }
        fArr2[0] = f2;
        if (!z) {
            f4 = fDip2Px;
        }
        fArr2[1] = f4;
        this.LJI = ObjectAnimator.ofFloat(fixBubbleLayout, "translationY", fArr2);
        AnimatorSet animatorSet = this.LJ;
        if (animatorSet != null && (builderPlay = animatorSet.play(this.LJFF)) != null) {
            builderPlay.with(this.LJI);
        }
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null) {
            if (z) {
                j = this.LIZIZ;
            } else {
                j = this.LIZJ;
            }
            animatorSet2.setDuration(j);
        }
        AnimatorSet animatorSet3 = this.LJ;
        if (animatorSet3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.1FX3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (z) {
                        fixBubbleLayout.setVisibility(0);
                    }
                    C1FX2 c1fx2 = c1fx6;
                    if (c1fx2 != null) {
                        c1fx2.onAnimStart();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    C1FXA c1fxa;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z) {
                        fixBubbleLayout.setVisibility(8);
                        try {
                            C1FX4 c1fx4 = this;
                            Context context = c1fx4.LIZ;
                            if (context instanceof FragmentActivity) {
                                if (!((FragmentActivity) context).isFinishing() && (c1fxa = this.LIZLLL) != null) {
                                    c1fxa.dismiss();
                                }
                            } else {
                                C1FXA c1fxa2 = c1fx4.LIZLLL;
                                if (c1fxa2 != null) {
                                    c1fxa2.dismiss();
                                }
                            }
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.bub.AlphaPopAnimManager$playAnimImpl$1", "onAnimationEnd", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            C0T1D c0t1dLIZIZ = C728670SbO.LIZIZ();
                            if (c0t1dLIZIZ != null) {
                                c0t1dLIZIZ.d(O.C("AlphaPopAnimManager: dismiss pop failed :", e.getMessage()));
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.bub.AlphaPopAnimManager$playAnimImpl$1", "onAnimationEnd", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C1FX2 c1fx2 = c1fx6;
                    if (c1fx2 != null) {
                        c1fx2.onAnimEnd();
                    }
                }
            });
        }
        AnimatorSet animatorSet4 = this.LJ;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }
}
