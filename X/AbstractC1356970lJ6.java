package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1356970lJ6 extends QPresenter implements QIMust, InterfaceC816740Vu9 {
    public FeedItemFragmentVM a;
    public final C816760VuB b = new C816760VuB();
    public VideoItemParams c;
    public boolean d;
    public AnimatorSet e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public void onBindSafe(QModel qModel) {
    }

    @Override // X.InterfaceC816740Vu9
    public final C816760VuB getDelegate() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public void onShow() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.a;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.c6) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        onBindSafe(qModel);
    }

    @Override // X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = (FeedItemFragmentVM) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(FeedItemFragmentVM.class);
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        AnimatorSet.Builder builderPlay2;
        AnimatorSet.Builder builderWith2;
        if (i == getView().getVisibility()) {
            return false;
        }
        if (i == 0) {
            AnimatorSet animatorSet = this.e;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.e = null;
            this.e = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 0.0f, 1.0f);
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(210L);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getView(), "scaleX", 0.8f, 1.0f);
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(420L);
            }
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getView(), "scaleY", 0.8f, 1.0f);
            if (objectAnimatorOfFloat3 != null) {
                objectAnimatorOfFloat3.setDuration(420L);
            }
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0lJ5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.getView().setVisibility(0);
                        this.a.onShow();
                    }
                });
            }
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null && (builderPlay2 = animatorSet4.play(objectAnimatorOfFloat)) != null && (builderWith2 = builderPlay2.with(objectAnimatorOfFloat2)) != null) {
                builderWith2.with(objectAnimatorOfFloat3);
            }
            AnimatorSet animatorSet5 = this.e;
            if (animatorSet5 != null) {
                animatorSet5.start();
                return true;
            }
            return true;
        }
        AnimatorSet animatorSet6 = this.e;
        if (animatorSet6 != null) {
            animatorSet6.removeAllListeners();
        }
        AnimatorSet animatorSet7 = this.e;
        if (animatorSet7 != null) {
            animatorSet7.cancel();
        }
        this.e = null;
        this.e = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, 0.0f);
        if (objectAnimatorOfFloat4 != null) {
            objectAnimatorOfFloat4.setDuration(120L);
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getView(), "scaleX", 1.0f, 0.8f);
        if (objectAnimatorOfFloat5 != null) {
            objectAnimatorOfFloat5.setDuration(120L);
        }
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getView(), "scaleY", 1.0f, 0.8f);
        if (objectAnimatorOfFloat6 != null) {
            objectAnimatorOfFloat6.setDuration(120L);
        }
        AnimatorSet animatorSet8 = this.e;
        if (animatorSet8 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet8, new AnimatorListenerAdapter() { // from class: X.0lJ4
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    QLiveData<Boolean> qLiveData;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getView().setVisibility(8);
                    FeedItemFragmentVM feedItemFragmentVM = this.a.a;
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.c6) != null) {
                        qLiveData.setValue(Boolean.FALSE);
                    }
                }
            });
        }
        AnimatorSet animatorSet9 = this.e;
        if (animatorSet9 != null && (builderPlay = animatorSet9.play(objectAnimatorOfFloat4)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat5)) != null) {
            builderWith.with(objectAnimatorOfFloat6);
        }
        AnimatorSet animatorSet10 = this.e;
        if (animatorSet10 == null) {
            return true;
        }
        animatorSet10.start();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            this.c = videoItemParams;
            if (((FeedLittleBellPresenter) this).shouldShow(videoItemParams) && !this.d) {
                C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                observeVM(feedItemFragment);
                this.d = true;
            }
        }
    }
}
