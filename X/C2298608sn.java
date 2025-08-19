package X;

import android.animation.Animator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2298608sn extends AbstractC2295308sG {
    public final AnimationImageView o;
    public final ConstraintLayout p;
    public boolean q;

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public final void LJFF() {
        if (!this.q) {
            this.o.setVisibility(0);
            this.o.setProgress(0.0f);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                this.o.setImageResource(R.drawable.__res_0x7f084453);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        this.o.setVisibility(8);
    }

    @Override // X.AbstractC2295308sG
    public final void LIZLLL(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        LJFF();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // X.AbstractC2295308sG
    public final void LJ(int i) {
        if (!this.q && (i == 1 || i == 2)) {
            this.q = true;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                this.o.setAnimation("anim_follow_people_style_new.json");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            this.o.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.08so
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    C2298608sn c2298608sn = this.a;
                    if (!c2298608sn.q) {
                        c2298608sn.LJFF();
                        return;
                    }
                    if (c2298608sn.p == null) {
                        return;
                    }
                    c2298608sn.o.setVisibility(8);
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(this.a.p);
                    constraintSet.LJIIZILJ(this.a.o.getId(), 8);
                    ChangeBounds changeBounds = new ChangeBounds();
                    changeBounds.setInterpolator(new AccelerateDecelerateInterpolator());
                    changeBounds.setDuration(150L);
                    final C2298608sn c2298608sn2 = this.a;
                    changeBounds.addListener(new Transition.TransitionListener() { // from class: X.08sp
                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionCancel(Transition transition) {
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionPause(Transition transition) {
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionResume(Transition transition) {
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionStart(Transition transition) {
                        }

                        @Override // android.transition.Transition.TransitionListener
                        public final void onTransitionEnd(Transition transition) {
                            c2298608sn2.LJFF();
                        }
                    });
                    TransitionManager.beginDelayedTransition(this.a.p, changeBounds);
                    constraintSet.applyTo(this.a.p);
                }
            });
            this.o.playAnimation();
            return;
        }
        if (i != 0) {
            return;
        }
        this.q = false;
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2298608sn(Context mContext, AnimationImageView followView, ConstraintLayout constraintLayout, String mEventType, String mEnterMethod, Integer num, Function0 onFollow, int i, int i2, String fromPage) {
        super(mContext, mEventType, mEnterMethod, followView, num, onFollow, i, i2, fromPage);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(followView, "followView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        Intrinsics.checkNotNullParameter(onFollow, "onFollow");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.o = followView;
        this.p = constraintLayout;
    }
}
