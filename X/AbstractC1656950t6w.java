package X;

import O.O;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import Y.AObserverS263S0100000_33;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.FeedPlayEventOnDemandExp;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV5;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.experiment.FeedPlayerOptimizeDebugLogEnableSetting;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.xiaomi.clientreport.data.Config;
import java.util.Objects;

/* renamed from: X.0t6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1656950t6w<A extends InterfaceC861103Hy, E extends InterfaceC860503Hs> extends IExtendBusinessFeedSyncPresenter<A, E> implements InterfaceC773140UEj, ByteXGenericLifecycleObserver {
    public final Fragment d;
    public QPlayVM e;
    public C1656960t6x f;
    public FeedItemFragmentVM g;
    public C1673740tY1 h;
    public final boolean i;
    public boolean j;
    public AbstractC21647719h2 k;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<A> U() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public Class<E> W() {
        return null;
    }

    public abstract long Z();

    public boolean b0() {
        return this instanceof C1666780tMn;
    }

    public void c0() {
    }

    public void e0(VideoItemParams videoItemParams, FeedPlayBufferingParam feedPlayBufferingParam) {
    }

    public void f0(VideoItemParams videoItemParams) {
    }

    public void i0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
    }

    public void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
    }

    public void m0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
    }

    public void n0(VideoItemParams videoItemParams, FeedPlayFailedParam feedPlayFailedParam) {
    }

    public void o0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
    }

    public void onPause() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public void p0(VideoItemParams videoItemParams) {
    }

    public void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
    }

    public void r0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
    }

    public void s0(VideoItemParams videoItemParams, FeedPlayingParam feedPlayingParam) {
    }

    public void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
    }

    public void w0(VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
    }

    public void x0(VideoItemParams videoItemParams, FeedResumeParam feedResumeParam) {
    }

    public void y0(boolean z) {
    }

    @Override // X.C818150VwQ
    public void unBindSafe() {
        super.unBindSafe();
    }

    public final boolean isViewValid() {
        Fragment fragment = this.d;
        if (fragment != null && fragment.getActivity() != null && !this.d.getActivity().isFinishing()) {
            Fragment fragment2 = this.d;
            if (fragment2 instanceof AbsFragment) {
                return ((AbsFragment) fragment2).isViewValid();
            }
            return true;
        }
        return false;
    }

    public void d0() {
        final VideoItemParams videoItemParams = this.videoItemParams;
        this.e = (QPlayVM) ViewModelProviders.of(this.d).get(QPlayVM.class);
        this.f = (C1656960t6x) ViewModelProviders.of(this.d).get(C1656960t6x.class);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        this.g = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        if (CommonAdDataBaseUtils.LJJJIL(videoItemParams.getAweme()) && C951690alQ.LIZ(videoItemParams.feedItemFragment, null, true) != null) {
            try {
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(videoItemParams.feedItemFragment, null, true);
                Objects.requireNonNull(viewModelProviderLIZ);
                this.h = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla10.fee93", "obsplvm", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.h.g.observe(videoItemParams.feedItemFragment, new AObserverS263S0100000_33(this, 170), false);
        }
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragment = this.d;
        final InterfaceC1657860t8P interfaceC1657860t8PLJIIL = familiarStoryService.LJIIL(fragment, fragment, videoItemParams.getEventType());
        if (a0(1L)) {
            C1680020ti9 c1680020ti9 = this.e.b;
            C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
            final boolean z = this.i;
            c1680020ti9.observe(c1025120cfr2, new AbstractC1654680t3H<FeedPlayReadyParam>(videoItemParams, z) { // from class: X.0t70
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.v0(videoItemParams, (FeedPlayReadyParam) obj);
                }
            });
        }
        try {
            FeedPlayerOptimizeDebugLogEnableSetting.LIZ.getClass();
            if (FeedPlayerOptimizeDebugLogEnableSetting.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FeedPlayBasePresenter onBindSafe mRenderFirstFrame.observe() called; aid: ");
                sb.append(videoItemParams.getAweme().getAid());
                CrashlyticsWrapper.log(3, "playerOptimize", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla10.fee93", "obsplvm", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (a0(2L)) {
            C1680020ti9 c1680020ti92 = this.e.c;
            C1025120cfr c1025120cfr3 = videoItemParams.feedItemFragment;
            final boolean z2 = this.i;
            c1680020ti92.observe(c1025120cfr3, new AbstractC1654680t3H<FeedFirstFrameParam>(videoItemParams, z2) { // from class: X.0t3b
                @Override // X.AbstractC1654680t3H
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.u0(videoItemParams, (FeedFirstFrameParam) obj);
                }
            });
        }
        if (a0(4L)) {
            C1680020ti9 c1680020ti93 = this.e.e;
            C1025120cfr c1025120cfr4 = videoItemParams.feedItemFragment;
            final boolean z3 = this.i;
            c1680020ti93.observe(c1025120cfr4, new AbstractC1654680t3H<FeedResumePlayParam>(videoItemParams, z3) { // from class: X.0t71
                @Override // X.AbstractC1654680t3H
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.w0(videoItemParams, (FeedResumePlayParam) obj);
                }
            });
        }
        if (a0(8L)) {
            C1680020ti9 c1680020ti94 = this.e.h;
            C1025120cfr c1025120cfr5 = videoItemParams.feedItemFragment;
            final boolean z4 = this.i;
            c1680020ti94.observe(c1025120cfr5, new AbstractC1654680t3H<FeedPlayProgressParam>(videoItemParams, z4) { // from class: X.0t3X
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.e.r0(videoItemParams, (FeedPlayProgressParam) obj);
                }

                @Override // X.AbstractC1654680t3H
                public final boolean LIZIZ(VideoItemParams videoItemParams2, String str) {
                    if (C21621719cq.LJIJJLI(videoItemParams2.LJJJIL())) {
                        if (super.LIZIZ(videoItemParams2, str) && videoItemParams2.selectPosition == interfaceC1657860t8PLJIIL.Vq(videoItemParams2.LJJJJI())) {
                            return true;
                        }
                        return false;
                    }
                    return super.LIZIZ(videoItemParams2, str);
                }
            });
        }
        if (a0(16L)) {
            C1680020ti9 c1680020ti95 = this.e.g;
            C1025120cfr c1025120cfr6 = videoItemParams.feedItemFragment;
            final boolean z5 = this.i;
            c1680020ti95.observe(c1025120cfr6, new AbstractC1654680t3H<FeedPlayProgressParam>(videoItemParams, z5) { // from class: X.0t3Y
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.e.q0(videoItemParams, (FeedPlayProgressParam) obj);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1654680t3H
                public final boolean LIZIZ(VideoItemParams videoItemParams2, String str) {
                    if (this.e.e.y.getValue() == 0) {
                        return false;
                    }
                    if (C21621719cq.LJIJJLI(videoItemParams2.LJJJIL())) {
                        if (videoItemParams2.selectPosition != interfaceC1657860t8PLJIIL.Vq(videoItemParams2.LJJJJI())) {
                            return false;
                        }
                        return true;
                    }
                    if (videoItemParams2.selectPosition != ((Integer) this.e.e.y.getValue()).intValue()) {
                        return false;
                    }
                    return true;
                }
            });
        }
        if (a0(32L)) {
            C1680020ti9 c1680020ti96 = this.e.j;
            C1025120cfr c1025120cfr7 = videoItemParams.feedItemFragment;
            final boolean z6 = this.i;
            c1680020ti96.observe(c1025120cfr7, new AbstractC1654680t3H<FeedPlayPrepareParam>(videoItemParams, z6) { // from class: X.0t3U
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.p0(videoItemParams);
                }
            });
        }
        if (a0(128L) || a0(64L)) {
            QArchLiveData<FeedPausePlayParam> qArchLiveData = this.e.mPausePlay;
            C1025120cfr c1025120cfr8 = videoItemParams.feedItemFragment;
            final boolean z7 = this.i;
            qArchLiveData.observe(c1025120cfr8, new AbstractC1654680t3H<FeedPausePlayParam>(videoItemParams, z7) { // from class: X.0t6y
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    FeedPausePlayParam feedPausePlayParam = (FeedPausePlayParam) obj;
                    Boolean boolIsPauseCompleted = feedPausePlayParam.isPauseCompleted();
                    if (boolIsPauseCompleted != null && boolIsPauseCompleted.booleanValue()) {
                        this.d.o0(videoItemParams, feedPausePlayParam);
                    } else {
                        this.d.i0(videoItemParams, feedPausePlayParam);
                    }
                }
            });
        }
        if (a0(256L)) {
            C1680020ti9 c1680020ti97 = this.e.f;
            C1025120cfr c1025120cfr9 = videoItemParams.feedItemFragment;
            final boolean z8 = this.i;
            c1680020ti97.observe(c1025120cfr9, new AbstractC1654680t3H<FeedPlayingParam>(videoItemParams, z8) { // from class: X.0t72
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.s0(videoItemParams, (FeedPlayingParam) obj);
                }
            });
        }
        if (a0(512L)) {
            C1680020ti9 c1680020ti98 = this.e.l;
            C1025120cfr c1025120cfr10 = videoItemParams.feedItemFragment;
            final boolean z9 = this.i;
            c1680020ti98.observe(c1025120cfr10, new AbstractC1654680t3H<FeedPlayCompletedParam>(videoItemParams, z9) { // from class: X.0t3W
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.m0((FeedPlayCompletedParam) obj, videoItemParams);
                }
            });
        }
        if (a0(1024L)) {
            C1680020ti9 c1680020ti99 = this.e.f10002m;
            C1025120cfr c1025120cfr11 = videoItemParams.feedItemFragment;
            final boolean z10 = this.i;
            c1680020ti99.observe(c1025120cfr11, new AbstractC1654680t3H<FeedPlayCompletedParam>(videoItemParams, z10) { // from class: X.0t3S
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.k0((FeedPlayCompletedParam) obj, videoItemParams);
                }

                @Override // X.AbstractC1654680t3H
                public final boolean LIZIZ(VideoItemParams videoItemParams2, String str) {
                    if (C1654720t3L.LIZ(this.d.g.b.getValue()) && super.LIZIZ(videoItemParams2, str)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        if (a0(2048L)) {
            C1680020ti9 c1680020ti910 = this.e.n;
            C1025120cfr c1025120cfr12 = videoItemParams.feedItemFragment;
            final boolean z11 = this.i;
            c1680020ti910.observe(c1025120cfr12, new AbstractC1654680t3H<FeedPlayFailedParam>(videoItemParams, z11) { // from class: X.0t6z
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.n0(videoItemParams, (FeedPlayFailedParam) obj);
                }
            });
        }
        if (a0(8192L)) {
            C1680020ti9 c1680020ti911 = this.e.r;
            C1025120cfr c1025120cfr13 = videoItemParams.feedItemFragment;
            final boolean z12 = this.i;
            c1680020ti911.observe(c1025120cfr13, new AbstractC1654680t3H<FeedFirstFrameFromResumeParam>(videoItemParams, z12) { // from class: X.0t73
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.f0(videoItemParams);
                }
            });
        }
        if (a0(16384L)) {
            C1680020ti9 c1680020ti912 = this.e.q;
            C1025120cfr c1025120cfr14 = videoItemParams.feedItemFragment;
            final boolean z13 = this.i;
            c1680020ti912.observe(c1025120cfr14, new AbstractC1654680t3H<FeedPlayBufferingParam>(videoItemParams, z13) { // from class: X.0t3T
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.e0(videoItemParams, (FeedPlayBufferingParam) obj);
                }

                @Override // X.AbstractC1654680t3H
                public final boolean LIZIZ(VideoItemParams videoItemParams2, String str) {
                    if (C1654720t3L.LIZ(this.d.g.b.getValue()) && TextUtils.equals(videoItemParams2.getAweme().getAid(), str)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        if (a0(32768L)) {
            C1680020ti9 c1680020ti913 = this.e.o;
            C1025120cfr c1025120cfr15 = videoItemParams.feedItemFragment;
            final boolean z14 = this.i;
            c1680020ti913.observe(c1025120cfr15, new AbstractC1654680t3H<FeedPlayBaseParam>(videoItemParams, z14) { // from class: X.0t3R
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.getClass();
                }
            });
        }
        if (a0(65536L)) {
            C1680020ti9 c1680020ti914 = this.e.p;
            C1025120cfr c1025120cfr16 = videoItemParams.feedItemFragment;
            final boolean z15 = this.i;
            c1680020ti914.observe(c1025120cfr16, new AbstractC1654680t3H<FeedResumeParam>(videoItemParams, z15) { // from class: X.0t3V
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Object obj) {
                    this.d.x0(videoItemParams, (FeedResumeParam) obj);
                }

                @Override // X.AbstractC1654680t3H
                public final boolean LIZIZ(VideoItemParams videoItemParams2, String str) {
                    return C1654720t3L.LIZ(this.d.g.b.getValue());
                }
            });
        }
        if (a0(131072L)) {
            QArchLiveData<String> qArchLiveData2 = this.f.a;
            C1025120cfr c1025120cfr17 = videoItemParams.feedItemFragment;
            final boolean z16 = this.i;
            qArchLiveData2.observe(c1025120cfr17, new AbstractC1654690t3I<String>(z16) { // from class: X.0t3K
                @Override // X.AbstractC1654690t3I
                public final void LIZ(String str) {
                    String aid;
                    if ((videoItemParams.getAweme() != null && (aid = videoItemParams.getAweme().getAid()) != null && aid.equals(str)) || C1654720t3L.LIZ(this.g.b.getValue())) {
                        this.getClass();
                    }
                }
            });
        }
        if (a0(262144L)) {
            QArchLiveData<Boolean> qArchLiveData3 = this.f.b;
            C1025120cfr c1025120cfr18 = videoItemParams.feedItemFragment;
            final boolean z17 = this.i;
            qArchLiveData3.observe(c1025120cfr18, new AbstractC1654690t3I<Boolean>(videoItemParams, this, z17) { // from class: X.0t3M
                public final /* synthetic */ AbstractC1656950t6w b;

                @Override // X.AbstractC1654690t3I
                public final void LIZ(Boolean bool) {
                    Boolean bool2 = bool;
                    if (C1654720t3L.LIZ(this.b.g.b.getValue())) {
                        AbstractC1656950t6w abstractC1656950t6w = this.b;
                        C1654720t3L.LIZ(bool2);
                        abstractC1656950t6w.getClass();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(z17);
                    this.b = this;
                }
            });
        }
        if (a0(524288L)) {
            QArchLiveData<String> qArchLiveData4 = this.f.c;
            C1025120cfr c1025120cfr19 = videoItemParams.feedItemFragment;
            final boolean z18 = this.i;
            qArchLiveData4.observe(c1025120cfr19, new AbstractC1654690t3I<String>(z18) { // from class: X.0t3J
                @Override // X.AbstractC1654690t3I
                public final void LIZ(String str) {
                    String aid;
                    if (videoItemParams.getAweme() != null && (aid = videoItemParams.getAweme().getAid()) != null && aid.equals(str)) {
                        this.getClass();
                    }
                }
            });
        }
        if (a0(Config.DEFAULT_MAX_FILE_LENGTH)) {
            QArchLiveData<Boolean> qArchLiveData5 = this.f.d;
            C1025120cfr c1025120cfr20 = videoItemParams.feedItemFragment;
            final boolean z19 = this.i;
            qArchLiveData5.observe(c1025120cfr20, new AbstractC1654690t3I<Boolean>(videoItemParams, this, z19) { // from class: X.0t3N
                public final /* synthetic */ AbstractC1656950t6w b;

                @Override // X.AbstractC1654690t3I
                public final void LIZ(Boolean bool) {
                    Boolean bool2 = bool;
                    if (C1654720t3L.LIZ(this.b.g.b.getValue())) {
                        AbstractC1656950t6w abstractC1656950t6w = this.b;
                        C1654720t3L.LIZ(bool2);
                        abstractC1656950t6w.getClass();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(z19);
                    this.b = this;
                }
            });
        }
        if (a0(2097152L)) {
            QArchLiveData<Boolean> qArchLiveData6 = this.f.e;
            C1025120cfr c1025120cfr21 = videoItemParams.feedItemFragment;
            final boolean z20 = this.i;
            qArchLiveData6.observe(c1025120cfr21, new AbstractC1654690t3I<Boolean>(z20) { // from class: X.0t3O
                @Override // X.AbstractC1654690t3I
                public final void LIZ(Boolean bool) {
                    this.b.onPause();
                }
            });
        }
        if (ViewLeakFixV3.LIZ()) {
            this.g.Yk1().observe(videoItemParams.feedItemFragment, new AObserverS263S0100000_33(this, 171));
        }
    }

    public AbstractC1656950t6w(Fragment fragment) {
        this.i = true;
        this.d = fragment;
        this.i = !b0();
    }

    public final boolean a0(long j) {
        if (!((Boolean) FeedPlayEventOnDemandExp.LIZ.getValue()).booleanValue() || (Z() & j) == j) {
            return true;
        }
        return false;
    }

    @Override // X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        Fragment fragment = this.d;
        if (fragment != null && fragment.getActivity() != null) {
            if (!this.j) {
                this.j = true;
                if (!ViewLeakFixV5.LIZ()) {
                    this.d.getViewLifecycleOwner().getLifecycle().addObserver(this);
                }
                d0();
                c0();
            }
            this.k = AbstractC21647719h2.Ql1(this.d.getActivity());
        }
    }

    public final boolean Y(VideoItemParams videoItemParams) {
        boolean zIsResumed = this.d.isResumed();
        if (!isViewValid()) {
            return true;
        }
        Aweme aweme = videoItemParams.getAweme();
        Fragment fragment = this.d;
        FragmentActivity activity = fragment.getActivity();
        String eventType = videoItemParams.getEventType();
        AbstractC21647719h2 abstractC21647719h2 = this.k;
        if (!fragment.getUserVisibleHint()) {
            return true;
        }
        FreeFlowStrategy.LIZJ().LIZIZ(eventType, CommonAdDataBaseUtils.LJJJ(aweme));
        if (!zIsResumed) {
            CommentService.LIZ.getClass();
            if (!CommentServiceImpl.LLLL().LLILII()) {
                return true;
            }
        }
        if (activity != null && abstractC21647719h2 != null && (!abstractC21647719h2.isCurrentPager("page_feed"))) {
            return true;
        }
        return false;
    }

    public void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        try {
            FeedPlayerOptimizeDebugLogEnableSetting feedPlayerOptimizeDebugLogEnableSetting = FeedPlayerOptimizeDebugLogEnableSetting.LIZ;
            if (FeedPlayerOptimizeDebugLogEnableSetting.LIZ() && videoItemParams.getAweme() != null) {
                CrashlyticsWrapper.log(3, "playerOptimize", O.C("FeedPlayBasePresenter onRenderFirstFrame() called aid: ", videoItemParams.getAweme().getAid()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla10.fee93", "orenfirfra", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
