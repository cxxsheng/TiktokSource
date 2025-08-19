package X;

import Y.AObjectS156S0300000_29;
import Y.AObjectS157S0300000_33;
import Y.AObjectS2S1101100_26;
import Y.AObjectS338S0200000_33;
import Y.AObjectS487S0100000_4;
import Y.AObjectS499S0100000_19;
import Y.AObjectS520S0100000_42;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import t.TimonTransmit;

/* renamed from: X.0t64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656410t64 extends AbstractC1656950t6w {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1670610tSy f3561m;
    public final C1675430tak n;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 81791L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
    }

    @Override // X.AbstractC1656950t6w
    public final void d0() {
        super.d0();
        final VideoItemParams videoItemParams = this.videoItemParams;
        this.e.d.observe(videoItemParams.feedItemFragment, new AbstractC1654680t3H<FeedFirstFrameParam>(videoItemParams) { // from class: X.0t65
            @Override // X.AbstractC1654690t3I
            public final void LIZ(Object obj) {
                Aweme currentAweme;
                FeedFirstFrameParam feedFirstFrameParam = (FeedFirstFrameParam) obj;
                if (feedFirstFrameParam.getListFragmentPanel() != null && (currentAweme = feedFirstFrameParam.getListFragmentPanel().getCurrentAweme()) != null && currentAweme.getAid() != null) {
                    ViewPagerOnPageSelectedOpt viewPagerOnPageSelectedOpt = ViewPagerOnPageSelectedOpt.LIZ;
                    String aid = currentAweme.getAid();
                    viewPagerOnPageSelectedOpt.getClass();
                    if (ViewPagerOnPageSelectedOpt.LIZJ(aid)) {
                        this.c.g.getHideCover().postValue("onRenderFirstFrame4Core");
                    }
                }
            }
        });
        QArchLiveData<FeedPlayPrepareParam> qArchLiveData = this.e.k;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        final VideoItemParams videoItemParams2 = this.videoItemParams;
        qArchLiveData.observe(c1025120cfr, new AbstractC1654680t3H<FeedPlayPrepareParam>(videoItemParams2) { // from class: X.0t3P
            @Override // X.AbstractC1654690t3I
            public final void LIZ(Object obj) {
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && aweme.getAid() != null) {
                    ViewPagerOnPageSelectedOpt viewPagerOnPageSelectedOpt = ViewPagerOnPageSelectedOpt.LIZ;
                    String aid = aweme.getAid();
                    viewPagerOnPageSelectedOpt.getClass();
                    if (ViewPagerOnPageSelectedOpt.LIZJ(aid)) {
                        this.d.g.s5.postValue("onPreparePlay4Core");
                    }
                }
            }
        });
    }

    public C1656410t64(Fragment fragment) {
        super(fragment);
        this.n = C1656440t67.LIZ;
    }

    @Override // X.AbstractC1656950t6w
    public final void f0(VideoItemParams videoItemParams) {
        if (videoItemParams != null && videoItemParams.LJI() == 2) {
            this.g.getHideCover().postValue("onFirstFrameFromResume 1");
        }
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        this.l = false;
        super.onBindSafe(qModel);
        if ("homepage_hot".equals(((VideoItemParams) qModel).getEventType())) {
            this.f3561m = new C1670610tSy();
        }
    }

    public final void C0(VideoItemParams videoItemParams) {
        if (videoItemParams != null && videoItemParams.getAweme() != null && !videoItemParams.getAweme().isLive()) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 11);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS338S0200000_33);
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void p0(VideoItemParams videoItemParams) {
        ViewPagerOnPageSelectedOpt viewPagerOnPageSelectedOpt = ViewPagerOnPageSelectedOpt.LIZ;
        String aid = videoItemParams.getAweme().getAid();
        viewPagerOnPageSelectedOpt.getClass();
        if (!ViewPagerOnPageSelectedOpt.LIZJ(aid)) {
            this.g.s5.postValue("onPreparePlay");
        }
        this.l = false;
    }

    @Override // X.AbstractC1656950t6w
    public final void n0(VideoItemParams videoItemParams, FeedPlayFailedParam feedPlayFailedParam) {
        C1670170tSG.LJIIIZ(videoItemParams.mDataCenter, this.g, 3);
    }

    @Override // X.AbstractC1656950t6w
    public final void s0(VideoItemParams videoItemParams, FeedPlayingParam feedPlayingParam) {
        this.g.j.postValue(feedPlayingParam.getId());
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        if (!feedPlayCompletedParam.LJIIIZ()) {
            if (!videoItemParams.LJJJLIIL() || !AggregatedPlayerRefactorExperiment.LJFF()) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS157S0300000_33 aObjectS157S0300000_33 = new AObjectS157S0300000_33(this, feedPlayCompletedParam, videoItemParams, 3);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS157S0300000_33);
            }
            C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.TRUE, "on_play_completed");
            }
            this.g.p.postValue(feedPlayCompletedParam.getId());
        }
        C1670170tSG.LJIIL(videoItemParams);
    }

    @Override // X.AbstractC1656950t6w
    public final void x0(VideoItemParams videoItemParams, FeedResumeParam feedResumeParam) {
        C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(feedResumeParam.LIZJ(), "video_resume_play");
            this.g.z.postValue(feedResumeParam.LIZJ());
        }
        if (!C01L8.LIZ()) {
            this.g.u5.postValue("resumeFeedPlay");
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void i0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
        C1670170tSG.LJIIIZ(videoItemParams.mDataCenter, this.g, 2);
        videoItemParams.mDataCenter.bl1(feedPausePlayParam.getId(), "video_on_pause_play");
        this.g.i.postValue(feedPausePlayParam.getId());
        if (!TextUtils.isEmpty(feedPausePlayParam.getId())) {
            B0(feedPausePlayParam.LIZLLL(), feedPausePlayParam.LIZJ().longValue(), 1, videoItemParams);
        }
        C1670610tSy c1670610tSy = this.f3561m;
        if (c1670610tSy != null) {
            c1670610tSy.LIZ(videoItemParams.getAweme());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void m0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        Long lLJ = feedPlayCompletedParam.LJ();
        if (lLJ == null) {
            lLJ = 0L;
        }
        B0(feedPlayCompletedParam.LJIIIIZZ(), lLJ.longValue(), 3, videoItemParams);
        C1232400i4B.LIZ.emitEvent(new C1676560tcZ(5, videoItemParams.getAweme(), null));
        FeedItemFragmentVM feedItemFragmentVM = this.g;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.O4.postValue(feedPlayCompletedParam.getId());
        }
        C0I7C.a.LJ(getQContext().context());
        C1670170tSG.LJIIIIZZ(this.d);
    }

    @Override // X.AbstractC1656950t6w
    public final void r0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
        this.g.v2.postValue(new Pair<>(Float.valueOf(feedPlayProgressParam.LJFF()), feedPlayProgressParam.LIZJ()));
        if (videoItemParams.getAweme() != null && TextUtils.equals(videoItemParams.getAweme().getAid(), videoItemParams.forwardOriginAweme.getAid()) && !PhotosService.LIZIZ.LJIJJLI(videoItemParams.getAweme(), videoItemParams.LJJJLL())) {
            this.g.v2.postValue(new Pair<>(Float.valueOf(feedPlayProgressParam.LJFF()), feedPlayProgressParam.LIZJ()));
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
        long jLongValue;
        if (!Y(videoItemParams) && isViewValid()) {
            String strLJII = feedPlayReadyParam.LJII();
            if (feedPlayReadyParam.LIZLLL() != null) {
                jLongValue = feedPlayReadyParam.LIZLLL().longValue();
            } else {
                jLongValue = 0;
            }
            B0(strLJII, jLongValue, 0, videoItemParams);
            FeedItemFragmentVM feedItemFragmentVM = this.g;
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS156S0300000_29 aObjectS156S0300000_29 = new AObjectS156S0300000_29(feedPlayReadyParam, videoItemParams, feedItemFragmentVM, 0);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS156S0300000_29);
            if (C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
                if (videoItemParams.getAweme() != null && videoItemParams.getAweme().isVr() && C773760UGt.LIZ) {
                    C773760UGt.LIZ = false;
                    C978530bSi.LIZJ(new AObjectS487S0100000_4(videoItemParams, 9));
                }
                C0(videoItemParams);
            }
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
        Float fLIZJ;
        List<ImageUrlStruct> list;
        C1318760kJT c1318760kJT;
        FeedItemFragmentVM feedItemFragmentVM;
        if (videoItemParams.getAweme() != null) {
            if (videoItemParams.forwardOriginAweme != null && ((TextUtils.equals(videoItemParams.getAweme().getAid(), videoItemParams.forwardOriginAweme.getAid()) || (videoItemParams.forwardOriginAweme.getForwardItem() != null && TextUtils.equals(videoItemParams.getAweme().getAid(), videoItemParams.forwardOriginAweme.getForwardItem().getAid()))) && (c1318760kJT = videoItemParams.mDataCenter) != null)) {
                c1318760kJT.bl1(Float.valueOf(feedPlayProgressParam.LJFF()), "video_progress");
                if (videoItemParams.getAweme() != null && (feedItemFragmentVM = this.g) != null) {
                    feedItemFragmentVM.u2.postValue(Float.valueOf(feedPlayProgressParam.LJFF()));
                }
            }
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getVideoControl() != null && videoItemParams.getAweme().getVideoControl().showProgressBar != 0) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayProgressParam, videoItemParams, 12);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS338S0200000_33);
            }
            Aweme aweme = videoItemParams.getAweme();
            if (this.n.LIZJ() == null) {
                fLIZJ = Float.valueOf(100.0f);
            } else {
                fLIZJ = this.n.LIZJ();
            }
            if (feedPlayProgressParam.LJFF() > fLIZJ.floatValue() * 100.0f || (aweme.isMultiImage() && (list = aweme.images) != null && aweme.photosCurPos >= Math.floor(list.size() * fLIZJ.floatValue()))) {
                C1670170tSG.LJFF(videoItemParams.getAweme(), videoItemParams.getEventType());
            }
            C1670170tSG.LJIILIIL(feedPlayProgressParam);
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        VideoUrlModel playAddr;
        super.u0(videoItemParams, feedFirstFrameParam);
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedFirstFrameParam, videoItemParams, 8);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS338S0200000_33);
        if (C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
            Aweme aweme = videoItemParams.getAweme();
            feedFirstFrameParam.getListFragmentPanel();
            C1670170tSG.LJIIJ(aweme, videoItemParams.getEventType());
            Video video = videoItemParams.getAweme().getVideo();
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
                C20055213Sh.LJIIJJI(playAddr);
                iVideoPreloadManagerLIZ.LJJL();
            }
            C1670610tSy c1670610tSy = this.f3561m;
            if (c1670610tSy != null) {
                c1670610tSy.LIZIZ(videoItemParams.getAweme(), videoItemParams.getEventType());
            }
            C978530bSi.LIZJ(new AObjectS520S0100000_42(videoItemParams, 4));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.l = true;
        videoItemParams.LJZI(jCurrentTimeMillis);
        if (videoItemParams.getAweme() != null) {
            InterfaceC1293390jeY labService = BusinessComponentServiceUtils.getLabService();
            String aid = videoItemParams.getAweme().getAid();
            labService.getClass();
            ((IHistoryService) LocalTest.get().getInnerLabService(IHistoryService.class)).LIZIZ(aid);
        }
        this.g.getHideCover().postValue("onRenderFirstFrame");
        videoItemParams.mDataCenter.bl1(feedFirstFrameParam.LIZLLL().getId(), "video_on_render_first_frame");
        this.g.k.postValue(feedFirstFrameParam.LIZLLL().getId());
        C1670170tSG.LJII(videoItemParams.LJIJ(), this.d, videoItemParams.getEventType());
        Aweme aweme2 = videoItemParams.getAweme();
        if (TextUtils.equals("homepage_hot", videoItemParams.getEventType()) && aweme2 != null && !aweme2.isAd()) {
            AObjectS499S0100000_19 aObjectS499S0100000_19 = new AObjectS499S0100000_19(aweme2, 16);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS499S0100000_19);
        }
        C1670170tSG.LJIIJJI(videoItemParams.getAweme(), videoItemParams.LJJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1656950t6w
    public final void w0(final VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedResumePlayParam, videoItemParams, 13);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS338S0200000_33);
        if (C1670170tSG.LIZJ(this.qContext.activity(), feedResumePlayParam.getId(), C1654720t3L.LIZ((Boolean) this.e.u.getValue())) && videoItemParams.getAweme() != null) {
            C978530bSi.LIZJ(new AObjectS338S0200000_33(feedResumePlayParam, videoItemParams, 7));
        }
        B0(feedResumePlayParam.LIZLLL(), feedResumePlayParam.LIZJ().longValue(), 0, videoItemParams);
        if (videoItemParams.getAweme() != null) {
            this.g.v5.postValue(Boolean.valueOf(this.l));
            videoItemParams.mDataCenter.bl1(feedResumePlayParam.getId(), "video_on_resume_play");
            this.g.h.postValue(feedResumePlayParam.getId());
            if (!videoItemParams.getAweme().isLive()) {
                TimonTransmit.android_view_View_postDelayed(this.view, new Runnable() { // from class: X.0t69
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.b.isViewValid()) {
                            return;
                        }
                        this.b.C0(videoItemParams);
                    }
                }, 400L);
            }
        }
        C1670610tSy c1670610tSy = this.f3561m;
        if (c1670610tSy != null) {
            c1670610tSy.LIZJ(videoItemParams.getAweme(), videoItemParams.getEventType());
        }
    }

    public static /* synthetic */ void z0(C1656410t64 c1656410t64, FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1656410t64.view, R.id.jm);
        if (viewGroup != null) {
            C1670170tSG.LJIJJLI(feedPlayCompletedParam.LJII(), videoItemParams, viewGroup, c1656410t64.g, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1656410t64.query.view(), R.id.bh4), c1656410t64.qContext.context());
        }
    }

    public static void B0(String str, long j, int i, VideoItemParams videoItemParams) {
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && !TextUtils.isEmpty(str)) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS2S1101100_26 aObjectS2S1101100_26 = new AObjectS2S1101100_26(str, i, j, aweme, 0);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS2S1101100_26);
        }
    }
}
