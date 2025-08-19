package X;

import Y.AObjectS338S0200000_33;
import Y.AObjectS512S0100000_33;
import Y.ARunnableS165S0200000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0t1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653860t1x {
    @JvmStatic
    public static final void LIZ(QGroupPresenter presenter, final Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        presenter.add(new C1666750tMk(fragment));
        presenter.add(new AbstractC1656950t6w(fragment) { // from class: X.0tMn
            @Override // X.AbstractC1656950t6w
            public final long Z() {
                return 19797L;
            }

            @Override // X.AbstractC1656950t6w
            public final void n0(VideoItemParams videoItemParams, FeedPlayFailedParam feedPlayFailedParam) {
            }

            @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // X.AbstractC1656950t6w
            public final void e0(VideoItemParams videoItemParams, FeedPlayBufferingParam feedPlayBufferingParam) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayBufferingParam, videoItemParams, 6);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS338S0200000_33);
            }

            @Override // X.AbstractC1656950t6w
            public final void i0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPausePlayParam, videoItemParams, 5);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS338S0200000_33);
            }

            @Override // X.AbstractC1656950t6w
            public final void s0(VideoItemParams videoItemParams, FeedPlayingParam feedPlayingParam) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS512S0100000_33 aObjectS512S0100000_33 = new AObjectS512S0100000_33(videoItemParams, 12);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS512S0100000_33);
            }

            @Override // X.AbstractC1656950t6w
            public final void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
                InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLJ(feedPlayReadyParam);
                }
                InterfaceC1666790tMo interfaceC1666790tMo = videoItemParams.commonVideoDelegate;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LIZLLL();
                }
            }

            @Override // X.AbstractC1656950t6w
            public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
                InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
                if (interfaceC1668730tPw != null) {
                    feedPlayCompletedParam.getClass();
                    interfaceC1668730tPw.onPlayCompleted();
                    if (!feedPlayCompletedParam.LIZJ()) {
                        videoItemParams.commerceDelegate.onReplay();
                    }
                }
                InterfaceC1666790tMo interfaceC1666790tMo = videoItemParams.commonVideoDelegate;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.onPlayComplete();
                }
            }

            @Override // X.AbstractC1656950t6w
            public final void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
                InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
                if (interfaceC1668730tPw != null) {
                    feedPlayProgressParam.getClass();
                    interfaceC1668730tPw.LLLLILI();
                    interfaceC1668730tPw.LLLLL(feedPlayProgressParam.LJFF(), feedPlayProgressParam.LIZLLL());
                }
            }

            @Override // X.AbstractC1656950t6w
            public final void w0(VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
                InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
                if (interfaceC1668730tPw != null) {
                    feedResumePlayParam.getId();
                    interfaceC1668730tPw.LIZJ();
                }
                InterfaceC1666790tMo interfaceC1666790tMo = videoItemParams.commonVideoDelegate;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LIZJ();
                }
                if (videoItemParams.getAweme() != null && !videoItemParams.getAweme().isLive()) {
                    TimonTransmit.android_view_View_postDelayed(this.view, new ARunnableS165S0200000_33(this, videoItemParams, 8), 400L);
                }
            }
        });
        presenter.add(new AbstractC1656950t6w(fragment) { // from class: X.0t1z
            @Override // X.AbstractC1656950t6w
            public final long Z() {
                return 1L;
            }

            @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // X.AbstractC1656950t6w, X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                super.onBindSafe(qModel);
            }

            @Override // X.AbstractC1656950t6w
            public final void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
                if (!C21621719cq.LJIL(videoItemParams.LJJJIL()) || AggregatedPlayerRefactorExperiment.LIZIZ(videoItemParams.LJJJIL())) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 19);
                    c978530bSi.getClass();
                    C978530bSi.LIZJ(aObjectS338S0200000_33);
                }
            }
        });
        if (z) {
            presenter.add(new C1656410t64(fragment));
            presenter.add(new C1656380t61(fragment));
        } else {
            presenter.add(new C1656400t63(fragment));
            presenter.add(FamiliarFeedService.INSTANCE.getFamiliarFeedPlayPresenter(fragment));
        }
        presenter.add(new C1653870t1y(fragment));
        presenter.add(new C1653420t1F(fragment));
    }
}
