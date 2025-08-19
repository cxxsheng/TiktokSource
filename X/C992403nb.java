package X;

import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C992403nb extends QPresenter {
    public DuxImageView a;
    public DuxImageView b;
    public DuxImageView c;
    public DuxImageView d;
    public DuxImageView e;
    public Animator f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        QLiveData<C1141390fhO> qLiveData;
        QLiveData<String> qLiveData2;
        this.a = (DuxImageView) getQuery().find(R.id.kd2).viewNullable();
        this.b = (DuxImageView) getQuery().find(R.id.kd3).viewNullable();
        this.c = (DuxImageView) getQuery().find(R.id.kd6).viewNullable();
        this.d = (DuxImageView) getQuery().find(R.id.kd7).viewNullable();
        this.e = (DuxImageView) getQuery().find(R.id.kd8).viewNullable();
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null) {
            ShareFissionFeedVM shareFissionFeedVMLIZ = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ != null && (qLiveData2 = shareFissionFeedVMLIZ.c) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 45), false);
            }
            ShareFissionFeedVM shareFissionFeedVMLIZ2 = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ2 != null && (qLiveData = shareFissionFeedVMLIZ2.f) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(c992003nX, 46), true);
            }
        }
    }

    public static Animator T(final DuxImageView duxImageView, final PointF pointF, PointF pointF2, TimeInterpolator timeInterpolator, TimeInterpolator timeInterpolator2, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.TRANSLATION_X, pointF.x, pointF2.x);
        objectAnimatorOfFloat.setDuration(430L);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.TRANSLATION_Y, pointF.y, pointF2.y);
        objectAnimatorOfFloat2.setDuration(430L);
        objectAnimatorOfFloat2.setInterpolator(timeInterpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.SCALE_X, 1.0f, 0.5f);
        objectAnimatorOfFloat3.setDuration(430L);
        objectAnimatorOfFloat3.setInterpolator(timeInterpolator2);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(duxImageView, (Property<DuxImageView, Float>) View.SCALE_Y, 1.0f, 0.5f);
        objectAnimatorOfFloat4.setDuration(430L);
        objectAnimatorOfFloat4.setInterpolator(timeInterpolator2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setStartDelay(j);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03nc
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ float c = 1.0f;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                duxImageView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                duxImageView.setTranslationX(pointF.x);
                duxImageView.setTranslationY(pointF.y);
                duxImageView.setScaleX(this.c);
                duxImageView.setScaleY(this.c);
                duxImageView.setVisibility(0);
            }
        });
        return animatorSet;
    }
}
