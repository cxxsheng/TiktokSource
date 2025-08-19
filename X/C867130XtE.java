package X;

import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel.StaggerPlayerStatus;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0XtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C867130XtE extends SearchBaseVideoStaggerViewHolder {

    /* renamed from: X, reason: collision with root package name */
    public static final C866910Xss f2478X = new InterfaceC866970Xsy() { // from class: X.0Xss
        @Override // X.InterfaceC866970Xsy
        @JvmStatic
        public final RecyclerView.ViewHolder LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (C866890Xsq.LIZ) {
                int i = C866900Xsr.A;
                return C866920Xst.LIZ(view, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
            }
            return new C867130XtE(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType) { // from class: X.0Xsi

                /* renamed from: Y, reason: collision with root package name */
                public final boolean f2475Y;

                @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
                public final boolean p2() {
                    return this.f2475Y;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    ViewOnAttachStateChangeListenerC866770Xse viewOnAttachStateChangeListenerC866770Xse = new ViewOnAttachStateChangeListenerC866770Xse(view, new InterfaceC866780Xsf() { // from class: X.0Xt4
                        @Override // X.InterfaceC866780Xsf
                        public final Aweme getAweme() {
                            return this.LIZ.z;
                        }

                        @Override // X.InterfaceC866780Xsf
                        public final void setAweme(Aweme aweme) {
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_MIX);
                            C877420YNl.LIZ(aweme).setSearchResultId(aweme.getAid());
                            SearchVideoView searchVideoView = this.LIZ.q;
                            if (searchVideoView != null) {
                                searchVideoView.bind(aweme);
                            }
                            C866810Xsi c866810Xsi = this.LIZ;
                            c866810Xsi.z = aweme;
                            StaggerVideoItemActionHelper staggerVideoItemActionHelper = c866810Xsi.E;
                            if (staggerVideoItemActionHelper != null) {
                                staggerVideoItemActionHelper.i = aweme;
                            }
                            StaggerVideoBottomBlock staggerVideoBottomBlock = c866810Xsi.D;
                            if (staggerVideoBottomBlock != null) {
                                staggerVideoBottomBlock.LIZJ = aweme;
                            }
                        }
                    });
                    this.f2475Y = true;
                    viewOnAttachStateChangeListenerC866770Xse.a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC866770Xse);
                }
            };
        }
    };
    public final MutableLiveData<MusicProgressParams> V;
    public final boolean W;

    public void G2() {
    }

    public void LJIIIZ() {
    }

    public void LJJLIIIJLJLI() {
    }

    public void onPlayCompleted(String str) {
    }

    public void onPlayProgressChange(String str, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public boolean p2() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public StaggerVideoBottomBlock o2() {
        return new C866490XsC(this.i);
    }

    public final String A2() {
        if (C1168140gOX.LJIJ(this.itemView.getContext())) {
            return LJJJIL().LJII;
        }
        String str = LJJJIL().LJII;
        if (str != null) {
            return str;
        }
        return "general_search";
    }

    public void F2() {
        if (C881600YbT.LIZJ.LIZ() == 1) {
            SmartImageView smartImageView = this.r;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            w2(false);
        }
    }

    public final int getRank() {
        if (C1168140gOX.LJIJ(this.itemView.getContext())) {
            return LJJJIL().LJIIZILJ;
        }
        return h2();
    }

    public void D2() {
        final ItemMobParam itemMobParamLJJJIL = LJJJIL();
        final Aweme aweme = this.z;
        final String adExtraData = SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ(this.z));
        final String strA2 = A2();
        final int rank = getRank();
        Aweme aweme2 = this.z;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final Map mapLIZ = SearchCardMobHelper.LIZ(itemView, aweme2);
        if (C860170Xi0.LIZ) {
            C1169910gRO.LIZIZ(new Runnable() { // from class: X.0Xm1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C862650Xm0.LIZ(itemMobParamLJJJIL, aweme, strA2, Integer.valueOf(rank), adExtraData, mapLIZ);
                }
            });
        } else {
            C862650Xm0.LIZ(itemMobParamLJJJIL, aweme, strA2, Integer.valueOf(rank), adExtraData, mapLIZ);
        }
    }

    public void H2() {
        QLiveData<StaggerPlayerStatus> qLiveData;
        SmartImageView smartImageView = this.r;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        w2(false);
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C862590Xlu c862590Xlu = this.Q;
            if (c862590Xlu != null && (qLiveData = c862590Xlu.b) != null) {
                qLiveData.postValue(StaggerPlayerStatus.STATE_RESUME);
            }
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.C;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJIILJJIL();
            }
        }
        I2();
    }

    public void J2() {
        String aid;
        if (this.z != null && !GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) && !VideoSearchColumnAutoPlayCardWhitelist.LIZ()) {
            VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
            ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
            Aweme aweme = this.z;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            videoPlayFinishMobEvent.LJJJJIZL = iSearchAdDataServiceLJI.getAdExtraData(aid);
            videoPlayFinishMobEvent.LIZJ = this.o;
            videoPlayFinishMobEvent.LJJJJJ(this.z);
            videoPlayFinishMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.z);
            videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
            videoPlayFinishMobEvent.LJLJL = LJJJIL().LJFF;
            videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(this.z, "video_play_finish", this.o));
            videoPlayFinishMobEvent.getClass();
            videoPlayFinishMobEvent.LJ("is_aladdin", "0", InterfaceC1992507kW.LIZ);
            Aweme aweme2 = this.z;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            videoPlayFinishMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme2));
            videoPlayFinishMobEvent.post();
        }
    }

    public void I2() {
        SearchVideoDataProvider dataProvider;
        p pVarLIZJ;
        String aid;
        String str;
        User author;
        SearchVideoView searchVideoView = this.q;
        if (searchVideoView != null && (dataProvider = searchVideoView.getDataProvider()) != null && (pVarLIZJ = dataProvider.LIZJ()) != null && !pVarLIZJ.LJ) {
            pVarLIZJ.LJ = true;
            if (this.z == null) {
                return;
            }
            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
            VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(LJJJIL());
            ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
            Aweme aweme = this.z;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            videoPlayMobEvent.LJJJJIZL = iSearchAdDataServiceLJI.getAdExtraData(aid);
            videoPlayMobEvent.LIZJ = "general_search";
            videoPlayMobEvent.LJJLIIIJJIZ = null;
            videoPlayMobEvent.LJJJJJ(this.z);
            videoPlayMobEvent.LJJLIIIJLLLLLLLZ = LJJJIL().LJFF;
            videoPlayMobEvent.LJIJJLI = null;
            if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(this.z)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            videoPlayMobEvent.LJJJJLI = str;
            videoPlayMobEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(this.z, TokenCert.Companion.with("bpea-nearby_search_mix_video_vh_auto_video_play_get_mob_distance_from_cache"));
            videoPlayMobEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
            videoPlayMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.z);
            videoPlayMobEvent.LJJLJLI = null;
            int followStatus = 0;
            videoPlayMobEvent.LJJLIIJ = 0;
            videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL(this.z, "video_play", this.o));
            Aweme aweme2 = this.z;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                followStatus = author.getFollowStatus();
            }
            String strValueOf = String.valueOf(followStatus);
            videoPlayMobEvent.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayMobEvent.LJ("relation_tag", strValueOf, c8398039t);
            videoPlayMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(this.z), c8398039t);
            videoPlayMobEvent.LJ("is_aladdin", "0", c8398039t);
            Aweme aweme3 = this.z;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            videoPlayMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
            videoPlayMobEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public void z2() {
        SearchVideoDataProvider dataProvider;
        p pVarLIZJ;
        User author;
        C405220Fnx.LIZLLL(this.z);
        SearchVideoView searchVideoView = this.q;
        String requestId = null;
        if (searchVideoView != null && (dataProvider = searchVideoView.getDataProvider()) != null && (pVarLIZJ = dataProvider.LIZJ()) != null) {
            pVarLIZJ.LJ();
            if (pVarLIZJ.LIZLLL != -1) {
                long jCurrentTimeMillis = System.currentTimeMillis() - pVarLIZJ.LIZLLL;
                pVarLIZJ.LIZLLL = -1L;
                if (this.z != null && jCurrentTimeMillis >= 0) {
                    VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(LJJJIL());
                    videoPlayTimeMobEvent.LIZJ = this.o;
                    videoPlayTimeMobEvent.LJJLIIJ = null;
                    videoPlayTimeMobEvent.LJJJJL(this.z);
                    videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                    videoPlayTimeMobEvent.LJJLIIIJJI = null;
                    videoPlayTimeMobEvent.LJIJJLI = null;
                    videoPlayTimeMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.z);
                    int followStatus = 0;
                    videoPlayTimeMobEvent.LJJL = 0;
                    Aweme aweme = this.z;
                    if (aweme != null) {
                        requestId = aweme.getRequestId();
                    }
                    videoPlayTimeMobEvent.LJJLIIIJ = requestId;
                    videoPlayTimeMobEvent.LJLL = LJJJIL().LJFF;
                    videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(this.z, "play_time", this.o));
                    Aweme aweme2 = this.z;
                    if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                        followStatus = author.getFollowStatus();
                    }
                    String strValueOf = String.valueOf(followStatus);
                    videoPlayTimeMobEvent.getClass();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    videoPlayTimeMobEvent.LJ("relation_tag", strValueOf, c8398039t);
                    videoPlayTimeMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(this.z), c8398039t);
                    videoPlayTimeMobEvent.LJ("is_aladdin", "0", c8398039t);
                    videoPlayTimeMobEvent.LJ("postseek_duration", C405220Fnx.LIZ(this.z), c8398039t);
                    Aweme aweme3 = this.z;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    videoPlayTimeMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
                    videoPlayTimeMobEvent.post();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void l2(Aweme aweme) {
        List<VideoTag> videoTags;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (MixMultiColumnExperiment.LIZIZ) {
            return;
        }
        C865800Xr5 c865800Xr5 = this.F;
        if (c865800Xr5 == null) {
            View view = this.w;
            if ((view instanceof ConstraintLayout) && (viewGroup = (ViewGroup) view) != null) {
                c865800Xr5 = new C865800Xr5(viewGroup, new WeakReference(this.h), LJJJIL().LJII, LJJJIL().LJIIL);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.startToStart = 0;
                layoutParams.topToTop = 0;
                c865800Xr5.LJ = layoutParams;
                this.F = c865800Xr5;
            } else {
                return;
            }
        }
        Video video = aweme.getVideo();
        if (video != null) {
            videoTags = video.getVideoTags();
        } else {
            videoTags = null;
        }
        c865800Xr5.LIZIZ(videoTags, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(com.ss.android.ugc.aweme.feed.model.Aweme r11, com.bytedance.lighten.loader.SmartImageView r12) {
        /*
            r10 = this;
            java.lang.String r0 = "item"
            r7 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = r12
            if (r6 != 0) goto La
            return
        La:
            r4 = r10
            boolean r0 = r4.m2(r7)
            if (r0 == 0) goto L12
            return
        L12:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getIntelligentCover()
            if (r5 != 0) goto L6b
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getResetCover()
            if (r5 != 0) goto L6b
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getCover()
            if (r5 != 0) goto L6b
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getOriginCover()
            if (r5 != 0) goto L6b
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getOriginCover()
            if (r5 != 0) goto L64
        L3c:
            java.util.List r0 = r7.getImageInfos()
            if (r0 == 0) goto L6a
            java.util.List r0 = r7.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L6a
            java.util.List r1 = r7.getImageInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getLabelThumb()
            if (r5 == 0) goto L6a
        L64:
            r8 = 1
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r9 = r4.A
            r4.C2(r5, r6, r7, r8, r9)
        L6a:
            return
        L6b:
            boolean r3 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r3 == 0) goto L8e
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
            boolean r0 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto La0
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r2 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r2
            if (r2 == 0) goto La0
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r0 = r4.A
            java.lang.String r1 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi.LJI(r7, r0)
            java.lang.String r0 = r2.dimensionRatio
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8e
            r2.dimensionRatio = r1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r2)
        L8e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment.LIZ
            if (r3 == 0) goto L99
            r8 = 0
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r9 = r4.A
            r4.C2(r5, r6, r7, r8, r9)
            return
        L99:
            r8 = 1
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r9 = r4.A
            r4.C2(r5, r6, r7, r8, r9)
            return
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C867130XtE.k2(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.lighten.loader.SmartImageView):void");
    }

    public final void C2(UrlModel urlModel, final SmartImageView smartImageView, final Aweme aweme, boolean z, SearchMixFeed searchMixFeed) {
        if (smartImageView == null) {
            return;
        }
        Integer numValueOf = null;
        if (z) {
            C870570Xym.LIZ(smartImageView, urlModel, "SearchVideoStaggerViewHolder", null).display();
            return;
        }
        Lazy lazy = DualColumnCoverStyleExperiment.LIZ;
        if (!MixMultiColumnExperiment.LIZJ) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZ = C870570Xym.LIZ(smartImageView, urlModel, "SearchVideoStaggerViewHolder", null);
        ScaleType scaleType = ScaleType.FIT_CENTER;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!SearchIterationCodeSettings.LIZIZ("ft_stagger_dual_column")) {
            if (searchMixFeed != null) {
                numValueOf = Integer.valueOf(searchMixFeed.getDoubleColumnLayoutType());
            }
            C0YYD.LIZ(searchMixFeed);
            boolean z2 = smartImageView.getLayoutParams() instanceof ConstraintLayout.LayoutParams;
            if (numValueOf != null && numValueOf.intValue() == 3) {
                scaleType = ScaleType.CENTER_CROP;
                booleanRef.element = true;
            }
        }
        smartImageView.setActualImageScaleType(scaleType);
        lightenImageRequestBuilderLIZ.display(new DummyImageDisplayListener() { // from class: X.05k2
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                String desc;
                String desc2;
                if (booleanRef.element) {
                    return;
                }
                String strReplace$default = null;
                if (imageInfo != null) {
                    Integer numValueOf2 = Integer.valueOf(imageInfo.getWidth());
                    Integer numValueOf3 = Integer.valueOf(imageInfo.getHeight());
                    if (numValueOf3 != null && numValueOf3.intValue() != 0 && C0G0D.LJI(numValueOf2) / C0G0D.LJI(numValueOf3) > 0.75f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[isBlackBorders] 上下黑边 ");
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && (desc2 = aweme2.getDesc()) != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(desc2, "\n", "␤", false, 4, (Object) null);
                        }
                        sb.append(strReplace$default);
                        StringBuilderCache.release(sb);
                        SmartImageView smartImageView2 = smartImageView;
                        if (smartImageView2 != null) {
                            smartImageView2.setActualImageScaleType(ScaleType.FIT_CENTER);
                            return;
                        }
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isBlackBorders] 裁切填满 ");
                Aweme aweme3 = aweme;
                if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(desc, "\n", "␤", false, 4, (Object) null);
                }
                sb2.append(strReplace$default);
                StringBuilderCache.release(sb2);
                SmartImageView smartImageView3 = smartImageView;
                if (smartImageView3 == null) {
                    return;
                }
                smartImageView3.setActualImageScaleType(ScaleType.CENTER_CROP);
            }
        });
        smartImageView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C867130XtE(View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, InterfaceC872790Y5q interfaceC872790Y5q, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        SearchPlayerCore searchPlayerCore;
        SearchVideoDataProvider dataProvider;
        SearchVideoDataProvider dataProvider2;
        super(itemView, fragment, searchRecomWordModel, interfaceC872790Y5q, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.V = new MutableLiveData<>();
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0Xun
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.C0Y3F
            public final void LJJLJLI(int i) {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.C0Y3F
            public final boolean S3() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str, long j) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onDecoderBuffering(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str, int i) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayProgressChange(float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str) {
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
                this.a.LJIIIZ();
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
                this.a.LJJLIIIJLJLI();
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                this.a.w2(true);
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
                SearchVideoDataProvider dataProvider3;
                p pVarLIZJ;
                SearchVideoView searchVideoView = this.a.q;
                if (searchVideoView == null || (dataProvider3 = searchVideoView.getDataProvider()) == null || (pVarLIZJ = dataProvider3.LIZJ()) == null || pVarLIZJ.LJI == null) {
                    this.a.w2(true);
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                this.a.onPlayCompleted(str);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                this.a.J2();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
                this.a.G2();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                this.a.H2();
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                C867130XtE c867130XtE = this.a;
                SmartImageView smartImageView = c867130XtE.r;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                c867130XtE.w2(true);
                this.a.F2();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.I2();
                this.a.w2(false);
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                this.a.V.setValue(new MusicProgressParams(str, j, j2));
                this.a.onPlayProgressChange(str, j, j2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        SearchVideoView searchVideoView = this.q;
        if (searchVideoView != null && (dataProvider2 = searchVideoView.getDataProvider()) != null) {
            dataProvider2.p = this.E;
        }
        SearchVideoView searchVideoView2 = this.q;
        if (searchVideoView2 != null && (dataProvider = searchVideoView2.getDataProvider()) != null) {
            dataProvider.LIZ(c0y3f);
        }
        SmartImageView smartImageView = this.r;
        if (smartImageView != null) {
            C870570Xym.LIZIZ(smartImageView);
        }
        SearchVideoView searchVideoView3 = this.q;
        InterfaceC872040Y2t core = searchVideoView3 != null ? searchVideoView3.getCore() : null;
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        SearchVideoView searchVideoView4 = this.q;
        if (searchVideoView4 != null) {
            searchVideoView4.setMCoverView(this.r);
        }
        w2(true);
        this.W = true;
    }
}
