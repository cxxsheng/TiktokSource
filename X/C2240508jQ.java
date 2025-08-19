package X;

import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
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
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08jQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2240508jQ extends AbsLVFeedPresenter {
    public boolean b;
    public DialogFragment c;
    public final C1397420mML d = new FeedPlayContextObserver() { // from class: X.0mML
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.E0 | FeedPlayContextObserver.C0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
            this.a.b = false;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam param, final String str) {
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
            final C2240508jQ c2240508jQ = this.a;
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.08jZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    DashVideoInfo dashVideoInfo;
                    String aid2;
                    List listEmptyList;
                    Aweme aweme;
                    Video video;
                    FeedPlayerContext feedPlayerContext;
                    IFeedViewHolder iFeedViewHolderLJIIL;
                    C09DR c09drLJ;
                    IResolution[] iResolutionArrLIZ;
                    List listSortedWith;
                    Aweme aweme2;
                    Aweme aweme3;
                    Video video2;
                    Aweme aweme4;
                    C2240508jQ c2240508jQ2 = c2240508jQ;
                    String str2 = str;
                    c2240508jQ2.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resolvedResolutions=");
                    sb.append(c2240508jQ2.b);
                    sb.append(", sourceId=");
                    sb.append(str2);
                    sb.append(", ");
                    VideoItemParams videoItemParams = c2240508jQ2.videoItemParams;
                    C1025120cfr c1025120cfr = null;
                    if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(", dashVideoInfo=");
                    VideoItemParams videoItemParams2 = c2240508jQ2.videoItemParams;
                    if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null && (video2 = aweme3.getVideo()) != null) {
                        dashVideoInfo = video2.getDashVideoInfo();
                    } else {
                        dashVideoInfo = null;
                    }
                    sb.append(dashVideoInfo);
                    ALog.i("LongVideoResolutionVM", StringBuilderCache.release(sb));
                    if (!c2240508jQ2.b && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        VideoItemParams videoItemParams3 = c2240508jQ2.videoItemParams;
                        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(str2, aid2)) {
                            VideoItemParams videoItemParams4 = c2240508jQ2.videoItemParams;
                            if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null && (video = aweme.getVideo()) != null && video.hasValidDash()) {
                                InterfaceC1659530tB6 interfaceC1659530tB6 = c2240508jQ2.videoItemParams.mFeedContext;
                                if (interfaceC1659530tB6 == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) feedPlayerContext.LIZIZ.mPlayerController).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null || (iResolutionArrLIZ = c09drLJ.LIZ()) == null || (listSortedWith = ArraysKt___ArraysKt.sortedWith(iResolutionArrLIZ, C20186113rs.LIZLLL)) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(listSortedWith)) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                if (!listEmptyList.isEmpty()) {
                                    c2240508jQ2.b = true;
                                }
                            } else {
                                c2240508jQ2.b = true;
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listEmptyList.iterator();
                            while (it.hasNext()) {
                                String str3 = C20186113rs.LIZJ.get(it.next());
                                if (str3 != null) {
                                    arrayList.add(str3);
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("supportedResolutions=");
                            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                            ALog.i("LongVideoResolutionVM", StringBuilderCache.release(sb2));
                            VideoItemParams videoItemParams5 = c2240508jQ2.videoItemParams;
                            if (videoItemParams5 != null) {
                                c1025120cfr = videoItemParams5.feedItemFragment;
                            }
                            C2240608jR.LIZ(c1025120cfr).a.setValue(arrayList);
                        }
                    }
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };
    public final AObjectS144S0100000_4 e = new AObjectS144S0100000_4(this, 193);
    public final AObjectS144S0100000_4 f = new AObjectS144S0100000_4(this, 194);

    /* JADX WARN: Type inference failed for: r0v10, types: [X.08dc, androidx.fragment.app.DialogFragment] */
    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<Pair<String, Boolean>> currentResolution;
        FeedPlayerContext feedPlayerContext;
        super.onUnBind();
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.d);
        }
        InterfaceC23475091q interfaceC23475091qLIZ = C2202108dE.LIZ(getQContext().activity(), this.videoItemParams.getEventType());
        if (interfaceC23475091qLIZ != null && (currentResolution = interfaceC23475091qLIZ.getCurrentResolution()) != null) {
            currentResolution.removeObserver(this.e);
        }
        C2240608jR.LIZ(this.videoItemParams.feedItemFragment).a.removeObserver(this.f);
        ?? r0 = this.c;
        if (r0 != 0) {
            r0.dismissSafe();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        getQuery().gone();
        getQuery().clickListener(new ACListenerS18S0200000_4(this, videoItemParams, 236));
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Pair<String, Boolean>> currentResolution;
        FeedPlayerContext feedPlayerContext;
        super.observeVM(fragment);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.d);
        }
        InterfaceC23475091q interfaceC23475091qLIZ = C2202108dE.LIZ(getQContext().activity(), this.videoItemParams.getEventType());
        if (interfaceC23475091qLIZ != null && (currentResolution = interfaceC23475091qLIZ.getCurrentResolution()) != null) {
            currentResolution.observe(getQContext().lifecycleOwner(), this.e);
        }
        C2240608jR.LIZ(this.videoItemParams.feedItemFragment).a.observe(getQContext().lifecycleOwner(), this.f);
    }

    public final void V(String str, String str2) {
        Aweme aweme = this.videoItemParams.getAweme();
        String eventType = this.videoItemParams.getEventType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", this.videoItemParams.isFeedLongVideoCardInLandscape ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme));
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_clarity", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideo.presenter.ResolutionIconPresenter", "com.ss.android.ugc.aweme.longvideo.presenter.ResolutionIconPresenter", "mobChangeResolution", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
