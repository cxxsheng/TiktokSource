package X;

import Y.AObserverS235S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C969503ju extends QPresenter {
    public DuxImageView a;
    public LottieAnimationView b;
    public LottieAnimationView c;
    public final C969603jv d = new AnimatorListenerAdapter() { // from class: X.03jv
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            DuxImageView duxImageView = this.a.a;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = this.a.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            DuxImageView duxImageView = this.a.a;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView = this.a.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
        }
    };
    public final Map<Integer, Integer> e = MapsKt__MapsKt.mapOf(TuplesKt.to(600, Integer.valueOf(R.drawable.__res_0x7f082384)), TuplesKt.to(800, Integer.valueOf(R.drawable.__res_0x7f082385)), TuplesKt.to(1200, Integer.valueOf(R.drawable.__res_0x7f082381)), TuplesKt.to(1800, Integer.valueOf(R.drawable.__res_0x7f082382)), TuplesKt.to(2800, Integer.valueOf(R.drawable.__res_0x7f082383)));
    public final int f = R.drawable.__res_0x7f082384;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        QLiveData<PendantAwardData> qLiveData;
        QLiveData<String> qLiveData2;
        this.a = (DuxImageView) getQuery().find(R.id.s_h_res_0x7f0a7e98).viewNullable();
        this.b = (LottieAnimationView) getQuery().find(R.id.s_g_res_0x7f0a7e97).viewNullable();
        this.c = (LottieAnimationView) getQuery().find(R.id.s_e_res_0x7f0a7e95).viewNullable();
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(this.d);
        }
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null) {
            ShareFissionFeedVM shareFissionFeedVMLIZ = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ != null && (qLiveData2 = shareFissionFeedVMLIZ.c) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 47), false);
            }
            ShareFissionFeedVM shareFissionFeedVMLIZ2 = c992003nX.LIZ();
            if (shareFissionFeedVMLIZ2 != null && (qLiveData = shareFissionFeedVMLIZ2.e) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 48), false);
            }
        }
    }
}
