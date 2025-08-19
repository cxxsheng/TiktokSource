package X;

import Y.AObjectS141S0100000_1;
import Y.AObjectS157S0100000_19;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807780Vfh extends C818150VwQ {
    public FeedItemFragmentVM a;
    public long c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final long b = 400;
    public final CountDownTimer i = new CountDownTimer(Long.MAX_VALUE, 40, new CountDownTimer.CountDownTimerListener() { // from class: X.0Vfi
        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onFinish() {
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onStart() {
        }

        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
        public final void onTick(long j) {
            QLiveData<Boolean> qLiveData;
            QLiveData<Boolean> qLiveData2;
            FeedItemFragmentVM feedItemFragmentVM = this.a.a;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                FeedItemFragmentVM feedItemFragmentVM2 = this.a.a;
                if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.n4) != null && Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) {
                    this.a.T(1.0f);
                    ((ImageView) this.a.getQuery().find(R.id._0hl_res_0x7f0aac99).view()).setVisibility(8);
                    return;
                }
                if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() == 0.0f || ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() == 0.0f) {
                    return;
                }
                float currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C807780Vfh c807780Vfh = this.a;
                if (jElapsedRealtime - c807780Vfh.c <= c807780Vfh.b && currentPosition < 0.1f) {
                    return;
                }
                c807780Vfh.T(currentPosition);
                if (currentPosition >= 0.9f) {
                    this.a.c = SystemClock.elapsedRealtime();
                }
            }
        }
    });

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.i.pause();
        getQContext().getUiManager().rootView().setVisibility(8);
    }

    public final void T(float f) {
        boolean z;
        if (f >= 0.0f && f <= 1.0f) {
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ((LottieAnimationView) getQuery().find(R.id._0hl_res_0x7f0aac99).view()).setProgress(0.0f);
                ((LottieAnimationView) getQuery().find(R.id._0hl_res_0x7f0aac99).view()).playAnimation();
            }
            if (f == 1.0f) {
                ((LottieAnimationView) getQuery().find(R.id._0hl_res_0x7f0aac99).view()).cancelAnimation();
                ((LottieAnimationView) getQuery().find(R.id._0hl_res_0x7f0aac99).view()).setProgress(0.0f);
            }
            ((Guideline) getQuery().find(R.id.k6x).view()).setGuidelinePercent(f);
            double d = 1 + (f * 0.5d);
            double d2 = this.g * d;
            double d3 = this.h * d;
            int i = this.e;
            UIUtils.updateLayoutMargin(getQuery().find(R.id._0hl_res_0x7f0aac99).view(), (int) (((i + ((this.d - (i * 2)) * f)) - (d2 / 2)) + this.f), -3, -3, -3);
            UIUtils.updateLayout(getQuery().find(R.id._0hl_res_0x7f0aac99).view(), (int) d2, (int) d3);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.n4.observe(getQContext().lifecycleOwner(), new AObjectS141S0100000_1(this, 79));
        feedItemFragmentVM.h.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 108));
        feedItemFragmentVM.k.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 109));
        feedItemFragmentVM.i.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 110));
        feedItemFragmentVM.p.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 111));
        C792950Uws.LIZIZ(feedItemFragmentVM.b, getQContext().lifecycleOwner(), getComponentContext(), new AObjectS157S0100000_19(this, 112));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        this.d = UIUtils.getScreenWidth(getQContext().context());
        UIUtils.dip2Px(getQContext().context(), 12.0f);
        this.e = (int) UIUtils.dip2Px(getQContext().context(), 10.0f);
        UIUtils.dip2Px(getQContext().context(), 4.0f);
        this.g = (int) UIUtils.dip2Px(getQContext().context(), 32.0f);
        this.h = (int) UIUtils.dip2Px(getQContext().context(), 26.0f);
        this.f = (int) UIUtils.dip2Px(getQContext().context(), 2.0f);
        if (!(qModel instanceof VideoItemParams)) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (videoItemParams.fragment == null || videoItemParams.feedItemFragment == null || videoItemParams.getAweme() == null) {
            return;
        }
        QContext qContext = getQContext();
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNull(c1025120cfr);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        this.a = feedItemFragmentVM;
        if (feedItemFragmentVM == null) {
            return;
        }
        getQContext().getUiManager().rootView().setVisibility(0);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || !aweme.hasViewed()) {
            MeteorVideoPlayStrategyHelper.LIZ.getClass();
            if (MeteorVideoPlayStrategyHelper.LIZIZ(5, aweme)) {
                T(0.0f);
                return;
            }
        }
        T(1.0f);
    }
}
