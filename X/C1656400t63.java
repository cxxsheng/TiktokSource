package X;

import Y.AObjectS156S0300000_29;
import Y.AObjectS157S0300000_33;
import Y.AObjectS2S1101100_26;
import Y.AObjectS338S0200000_33;
import Y.AObjectS487S0100000_4;
import Y.AObjectS499S0100000_19;
import Y.AObjectS520S0100000_42;
import Y.AObserverS397S0200000_33;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.feed.experiment.AVFeedShareCoPlaySpeedFix;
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
import com.ss.android.ugc.aweme.feed.play.FeedPlayCommonPresenter_ViewBinding;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import t.TimonTransmit;

/* renamed from: X.0t63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656400t63 extends AbstractC1656950t6w {
    public static final ConcurrentHashMap<WeakReference<Fragment>, C780150UcE> q = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<WeakReference<Fragment>, Boolean> r = new ConcurrentHashMap<>();
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1670610tSy f3560m;
    public final IPlayerManager n;
    public C2055107uc o;
    public final C1675430tak p;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 2310015L;
    }

    @Override // X.AbstractC1656950t6w
    public final void onPause() {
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
        IXrtcProxyService iXrtcProxyServiceLJJIJ;
        new FeedPlayCommonPresenter_ViewBinding(this, this.view);
        super.d0();
        final VideoItemParams videoItemParams = this.videoItemParams;
        if (((Boolean) AVFeedShareCoPlaySpeedFix.LIZ.getValue()).booleanValue()) {
            iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
        } else {
            iXrtcProxyServiceLJJIJ = null;
        }
        ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.observe(AnonymousClass0857.LIZIZ(this.qContext.activity(), this.videoItemParams), new AObserverS397S0200000_33(this, iXrtcProxyServiceLJJIJ, 12));
        QArchLiveData<FeedFirstFrameParam> qArchLiveData = this.e.d;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        final VideoItemParams videoItemParams2 = this.videoItemParams;
        qArchLiveData.observe(c1025120cfr, new AbstractC1654680t3H<FeedFirstFrameParam>(videoItemParams2) { // from class: X.0t66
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
        QArchLiveData<FeedPlayPrepareParam> qArchLiveData2 = this.e.k;
        C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
        final VideoItemParams videoItemParams3 = this.videoItemParams;
        qArchLiveData2.observe(c1025120cfr2, new AbstractC1654680t3H<FeedPlayPrepareParam>(videoItemParams3) { // from class: X.0t3Q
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

    public C1656400t63(Fragment fragment) {
        super(fragment);
        this.n = C1690670tzK.LJII();
        this.p = C1656440t67.LIZ;
    }

    public final void D0(float f) {
        ActivityResultCaller activityResultCaller;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            activityResultCaller = videoItemParams.fragment;
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC202564147r) {
            ((InterfaceC202564147r) activityResultCaller).t8(Float.valueOf(f));
        } else {
            this.n.setSpeed(f);
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void f0(VideoItemParams videoItemParams) {
        if (videoItemParams != null && videoItemParams.LJI() == 2) {
            this.g.getHideCover().postValue("onFirstFrameFromResume 1");
        }
    }

    public final void F0(VideoItemParams videoItemParams) {
        if (videoItemParams != null && videoItemParams.getAweme() != null && !videoItemParams.getAweme().isLive()) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 18);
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

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        this.l = false;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        String eventType = videoItemParams.getEventType();
        if ("homepage_hot".equals(eventType) || "homepage_mediumvideo".equals(eventType) || "theater_detaillist".equals(eventType)) {
            this.f3560m = new C1670610tSy();
            if (videoItemParams.LJJ() != null && "theater_detaillist".equals(eventType)) {
                HashMap<String, String> map = new HashMap<>();
                map.put("theater_detaillist_enter_method", videoItemParams.LJJ().getEnterMethodValue());
                this.f3560m.LIZLLL = map;
            }
        }
        if (videoItemParams.getAweme() != null) {
            this.o = new C2055107uc(videoItemParams.getEventType(), videoItemParams.getAweme());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void n0(VideoItemParams videoItemParams, FeedPlayFailedParam feedPlayFailedParam) {
        C1670170tSG.LJIIIZ(videoItemParams.mDataCenter, this.g, 3);
    }

    @Override // X.AbstractC1656950t6w
    public final void s0(VideoItemParams videoItemParams, FeedPlayingParam feedPlayingParam) {
        this.g.j.postValue(feedPlayingParam.getId());
    }

    public final boolean C0(VideoItemParams videoItemParams, Triple<String, String, Float> triple) {
        boolean z;
        String second;
        String eventType = videoItemParams.getEventType();
        C781220Udx c781220UdxLIZLLL = VideoSpeedService.LJIIL().LIZLLL();
        if (c781220UdxLIZLLL.LIZ == null && System.currentTimeMillis() - c781220UdxLIZLLL.LIZIZ < 2000) {
            z = true;
        } else {
            z = false;
        }
        if (triple != null) {
            second = triple.getSecond();
        } else {
            second = c781220UdxLIZLLL.LIZ;
        }
        if (eventType == null || !eventType.equals(second)) {
            return false;
        }
        if (!eventType.equals(c781220UdxLIZLLL.LIZ) && !z) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        if (!feedPlayCompletedParam.LJIIIZ()) {
            if (!videoItemParams.LJJJLIIL() || !AggregatedPlayerRefactorExperiment.LJFF()) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                AObjectS157S0300000_33 aObjectS157S0300000_33 = new AObjectS157S0300000_33(this, feedPlayCompletedParam, videoItemParams, 2);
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
    public final void r0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
        this.g.x2.postValue(new Pair<>(Long.valueOf(feedPlayProgressParam.LIZLLL()), feedPlayProgressParam.LIZJ()));
        this.g.v2.postValue(new Pair<>(Float.valueOf(feedPlayProgressParam.LJFF()), feedPlayProgressParam.LIZJ()));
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
        E0(videoItemParams, true);
    }

    @Override // X.AbstractC1656950t6w
    public final void i0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
        C1670170tSG.LJIIIZ(videoItemParams.mDataCenter, this.g, 2);
        videoItemParams.mDataCenter.bl1(feedPausePlayParam.getId(), "video_on_pause_play");
        this.g.i.postValue(feedPausePlayParam.getId());
        if (!TextUtils.isEmpty(feedPausePlayParam.getId())) {
            B0(feedPausePlayParam.LIZLLL(), feedPausePlayParam.LIZJ().longValue(), 1, videoItemParams);
        }
        C1670610tSy c1670610tSy = this.f3560m;
        if (c1670610tSy != null) {
            c1670610tSy.LIZ(videoItemParams.getAweme());
        }
        C2055107uc c2055107uc = this.o;
        if (c2055107uc != null) {
            c2055107uc.LIZ();
            c2055107uc.LIZLLL = -1L;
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
            AObjectS156S0300000_29 aObjectS156S0300000_29 = new AObjectS156S0300000_29(feedPlayReadyParam, videoItemParams, feedItemFragmentVM, 1);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS156S0300000_29);
            if (C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
                if (videoItemParams.getAweme() != null && videoItemParams.getAweme().isVr() && C773760UGt.LIZ) {
                    C773760UGt.LIZ = false;
                    C978530bSi.LIZJ(new AObjectS487S0100000_4(videoItemParams, 10));
                }
                F0(videoItemParams);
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
                AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayProgressParam, videoItemParams, 20);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS338S0200000_33);
            }
            Aweme aweme = videoItemParams.getAweme();
            if (this.p.LIZJ() == null) {
                fLIZJ = Float.valueOf(100.0f);
            } else {
                fLIZJ = this.p.LIZJ();
            }
            if (feedPlayProgressParam.LJFF() > fLIZJ.floatValue() * 100.0f || (aweme.isMultiImage() && (list = aweme.images) != null && aweme.photosCurPos >= Math.floor(list.size() * fLIZJ.floatValue()))) {
                C1670170tSG.LJFF(videoItemParams.getAweme(), videoItemParams.getEventType());
            }
            C1670170tSG.LJIILIIL(feedPlayProgressParam);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1656950t6w
    public final void w0(final VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedResumePlayParam, videoItemParams, 15);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS338S0200000_33);
        if (C1670170tSG.LIZJ(this.qContext.activity(), feedResumePlayParam.getId(), C1654720t3L.LIZ((Boolean) this.e.u.getValue())) && videoItemParams.getAweme() != null) {
            C978530bSi.LIZJ(new AObjectS338S0200000_33(feedResumePlayParam, videoItemParams, 17));
        }
        B0(feedResumePlayParam.LIZLLL(), feedResumePlayParam.LIZJ().longValue(), 0, videoItemParams);
        if (videoItemParams.getAweme() != null) {
            this.g.v5.postValue(Boolean.valueOf(this.l));
            videoItemParams.mDataCenter.bl1(feedResumePlayParam.getId(), "video_on_resume_play");
            this.g.h.postValue(feedResumePlayParam.getId());
            E0(videoItemParams, true);
            if (!videoItemParams.getAweme().isLive()) {
                TimonTransmit.android_view_View_postDelayed(this.view, new Runnable() { // from class: X.0t68
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.b.isViewValid()) {
                            return;
                        }
                        this.b.F0(videoItemParams);
                    }
                }, 400L);
            }
        }
        C1670610tSy c1670610tSy = this.f3560m;
        if (c1670610tSy != null) {
            c1670610tSy.LIZJ(videoItemParams.getAweme(), videoItemParams.getEventType());
        }
        C2055107uc c2055107uc = this.o;
        if (c2055107uc != null) {
            c2055107uc.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        String previousPage;
        String from;
        String tabName;
        float fFloatValue;
        VideoUrlModel playAddr;
        super.u0(videoItemParams, feedFirstFrameParam);
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedFirstFrameParam, videoItemParams, 21);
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
            C1670610tSy c1670610tSy = this.f3560m;
            if (c1670610tSy != null) {
                c1670610tSy.LIZIZ(videoItemParams.getAweme(), videoItemParams.getEventType());
            }
            C978530bSi.LIZJ(new AObjectS520S0100000_42(videoItemParams, 3));
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getFromAweme() != null && (TextUtils.equals(videoItemParams.getEventType(), "homepage_hot") || TextUtils.equals(videoItemParams.getEventType(), "homepage_fresh") || TextUtils.equals(videoItemParams.getEventType(), "homepage_follow") || TextUtils.equals(videoItemParams.getEventType(), "homepage_playlet_stream") || TextUtils.equals(videoItemParams.getEventType(), "playlet_center_page_stream") || TextUtils.equals(videoItemParams.getEventType(), "homepage_familiar"))) {
                if (videoItemParams.LJJ() != null) {
                    previousPage = videoItemParams.LJJ().getPreviousPage();
                    from = videoItemParams.LJJ().getFrom();
                    tabName = videoItemParams.LJJ().getTabName();
                } else {
                    previousPage = "";
                    from = "";
                    tabName = "";
                }
                Triple<String, String, Float> value = ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.getValue();
                if (value != null) {
                    fFloatValue = value.getThird().floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                if (VideoSpeedService.LJIIL().LJII(videoItemParams.getAweme())) {
                    D0(fFloatValue);
                } else {
                    D0(1.0f);
                }
                if (videoItemParams.LJJ() != null) {
                    VideoSpeedService.LJIIL().LIZIZ(this.qContext.activity(), videoItemParams.getAweme(), videoItemParams.getEventType(), previousPage, from, tabName, fFloatValue);
                }
                if (fFloatValue == 1.0f) {
                    ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.postValue(null);
                }
            } else {
                E0(videoItemParams, false);
            }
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
        this.videoItemParams.LJJJ().LIZ(new AObjectS338S0200000_33(feedFirstFrameParam, this, 14));
        C1670170tSG.LJII(videoItemParams.LJIJ(), this.d, videoItemParams.getEventType());
        Aweme aweme2 = videoItemParams.getAweme();
        if (TextUtils.equals("homepage_hot", videoItemParams.getEventType()) && aweme2 != null && !aweme2.isAd()) {
            AObjectS499S0100000_19 aObjectS499S0100000_19 = new AObjectS499S0100000_19(aweme2, 16);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS499S0100000_19);
        }
        C1670170tSG.LJIIJJI(videoItemParams.getAweme(), videoItemParams.LJJ());
        C2055107uc c2055107uc = this.o;
        if (c2055107uc != null) {
            c2055107uc.LIZLLL = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E0(com.ss.android.ugc.aweme.feed.model.VideoItemParams r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1656400t63.E0(com.ss.android.ugc.aweme.feed.model.VideoItemParams, boolean):void");
    }

    public static /* synthetic */ void z0(C1656400t63 c1656400t63, FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1656400t63.view, R.id.jm);
        if (viewGroup != null) {
            C1670170tSG.LJIJJLI(feedPlayCompletedParam.LJII(), videoItemParams, viewGroup, c1656400t63.g, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1656400t63.query.view(), R.id.bh4), c1656400t63.qContext.context());
        }
    }

    public static void B0(String str, long j, int i, VideoItemParams videoItemParams) {
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && !TextUtils.isEmpty(str)) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS2S1101100_26 aObjectS2S1101100_26 = new AObjectS2S1101100_26(str, i, j, aweme, 1);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS2S1101100_26);
        }
    }
}
