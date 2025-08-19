package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SYM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYM implements C0SYR {
    public final Context LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final C0SYV LIZLLL;
    public AnimatorSet LJ;
    public ObjectAnimator LJFF;
    public ObjectAnimator LJI;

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

    public C0SYM(Context context, AbstractC735750Smo abstractC735750Smo) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 200L;
        this.LIZJ = 200L;
        this.LIZLLL = abstractC735750Smo;
        UIUtils.dip2Px(context, 15.0f);
    }

    @Override // X.C0SYR
    public final void LIZ(View view, int i, C0SYO c0syo) {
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
        LIZJ(view, i, true, c0syo);
    }

    @Override // X.C0SYR
    public final void LIZIZ(FixBubbleLayout view, int i, C0SYQ c0syq) {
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
        LIZJ(view, i, false, c0syq);
    }

    public final void LIZJ(final View view, int i, final boolean z, final C0SYO c0syo) {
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
        this.LJFF = ObjectAnimator.ofFloat(view, "alpha", fArr);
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
        this.LJI = ObjectAnimator.ofFloat(view, "translationY", fArr2);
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
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0SYN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (z) {
                        view.setVisibility(0);
                    }
                    C0SYO c0syo2 = c0syo;
                    if (c0syo2 != null) {
                        c0syo2.onAnimStart();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    C0SYV c0syv;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z) {
                        view.setVisibility(8);
                        try {
                            C0SYM c0sym = this;
                            Context context = c0sym.LIZ;
                            if (context instanceof FragmentActivity) {
                                if (!((FragmentActivity) context).isFinishing() && (c0syv = this.LIZLLL) != null) {
                                    c0syv.dismiss();
                                }
                            } else {
                                C0SYV c0syv2 = c0sym.LIZLLL;
                                if (c0syv2 != null) {
                                    c0syv2.dismiss();
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.bub.co.AlphaPopAnimManager$playAnimImpl$1", "onAnimationEnd", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C0SYO c0syo2 = c0syo;
                    if (c0syo2 != null) {
                        c0syo2.onAnimEnd();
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
