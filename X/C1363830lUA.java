package X;

import Y.AObserverS259S0100000_29;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363830lUA extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final View f3270m;
    public InterfaceC1657860t8P n;
    public IPinchViewModel o;
    public C1401720mTH p;
    public Float r;
    public final int q = 3;
    public boolean s = true;

    @Override // X.C818380Vwn
    public final void unBind() {
    }

    public final View getVideoView() {
        BaseFeedPlayerView baseFeedPlayerView;
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null) {
            return baseFeedPlayerView.getVideoView();
        }
        return null;
    }

    public C1363830lUA(View view) {
        this.f3270m = view;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<String> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.k) != null) {
            qLiveData3.observe(fragment, new AObserverS259S0100000_29(this, 130));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.Q) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 131));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.b) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 132));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2;
        final C1363840lUB c1363840lUBOC0;
        Float f;
        FeedItemFragmentVM feedItemFragmentVM;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        String aid;
        Float fValueOf;
        ViewTreeObserver viewTreeObserver;
        QLiveData<Boolean> qLiveData;
        FragmentActivity activity;
        if (videoItemParams != null && videoItemParams.LJJJLIIL()) {
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                this.n = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.h);
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                this.o = feedPinchService.getPinchViewModel(activity, this.h);
                feedPinchService.getPinchItemViewModel(videoItemParams.feedItemFragment);
                C1401720mTH.e.getClass();
                this.p = C1297210jki.LIZ(fragment);
            }
            IPinchViewModel iPinchViewModel3 = this.o;
            if (iPinchViewModel3 != null && iPinchViewModel3.Zj() && C1658430t9K.LIZ(this.a, this.j) && (iPinchViewModel = this.o) != null && iPinchViewModel.Zj() && !C21629519e6.LJJJIL(this.j)) {
                InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
                if ((interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(this.j)) || (iPinchViewModel2 = this.o) == null || (c1363840lUBOC0 = iPinchViewModel2.OC0()) == null || !c1363840lUBOC0.LIZJ || (f = c1363840lUBOC0.LIZIZ) == null || f.floatValue() <= 0.0f) {
                    return;
                }
                if (this.s && (((feedItemFragmentVM = this.e) == null || (qLiveData = feedItemFragmentVM.b) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE)) && (videoItemParams2 = this.d) != null && (aweme = videoItemParams2.getAweme()) != null && (aid = aweme.getAid()) != null && aid.equals(c1363840lUBOC0.LIZ))) {
                    View videoView = getVideoView();
                    if (videoView != null) {
                        fValueOf = Float.valueOf(videoView.getTranslationY());
                    } else {
                        fValueOf = null;
                    }
                    this.r = fValueOf;
                    final View videoView2 = getVideoView();
                    if (videoView2 != null && (viewTreeObserver = videoView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0lU9
                            public int a;
                            public int b;

                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                Object objCreateFailure;
                                View view = videoView2;
                                C1363840lUB c1363840lUB = c1363840lUBOC0;
                                try {
                                    if (view.getHeight() > 0) {
                                        int[] iArr = new int[2];
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                                        float f2 = iArr[1];
                                        Float f3 = c1363840lUB.LIZIZ;
                                        if (f3 != null) {
                                            view.setY(view.getY() + (f3.floatValue() - f2));
                                        }
                                        this.b++;
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.ind6.q.pre.FeedPinchPositionPresenter$adjustVideoPosition$1$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                                }
                                int i = this.a;
                                C1363830lUA c1363830lUA = this.c;
                                if (i > c1363830lUA.q || this.b > 0) {
                                    C1401720mTH c1401720mTH = c1363830lUA.p;
                                    if (c1401720mTH != null) {
                                        c1401720mTH.c.postValue(Boolean.TRUE);
                                    }
                                    ViewTreeObserver viewTreeObserver2 = videoView2.getViewTreeObserver();
                                    if (viewTreeObserver2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                    }
                                }
                                this.a++;
                            }
                        });
                    }
                }
                this.s = false;
            }
        }
    }
}
