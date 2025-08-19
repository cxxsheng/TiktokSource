package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.api.MediumApi;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.LongVideoTag;
import com.ss.android.ugc.aweme.discover.model.Movie;
import com.ss.android.ugc.aweme.discover.model.MovieSource;
import com.ss.android.ugc.aweme.discover.model.SearchMovie;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.EnterEntertainmentMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HIH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HIH extends C0Y17 implements InterfaceC887490Yky {
    public static final /* synthetic */ int C3 = 0;
    public final RecyclerView A;
    public final a0 B;
    public ImageView C;
    public ImageView C1;
    public boolean C2;
    public ImageView D;
    public ImageView E;
    public View F;
    public final RotateAnimation G;
    public PthreadTimer G2;
    public final View H;
    public TextView H0;
    public ViewGroup H1;
    public final Lazy H2;
    public final ViewStub I;

    /* renamed from: J, reason: collision with root package name */
    public final ViewStub f4971J;
    public View K;
    public View L;
    public ViewGroup L0;
    public TextView L1;
    public View M;
    public final ViewStub N;

    /* renamed from: O, reason: collision with root package name */
    public final ViewStub f4972O;
    public RecyclerView P;
    public RatingBar P0;
    public C1217500hg9 P1;
    public final Lazy P2;
    public ViewGroup Q;
    public final ViewStub R;
    public ViewGroup S;
    public TextView T;
    public C1217520hgB T1;
    public final Lazy T2;
    public TextView U;
    public SmartImageView V;
    public TextView V0;
    public Movie V1;
    public String V2;
    public TextView W;

    /* renamed from: X, reason: collision with root package name */
    public SmartImageView f4973X;

    /* renamed from: Y, reason: collision with root package name */
    public TextView f4974Y;
    public TextView Z;
    public TextView b1;
    public MovieSource b2;
    public Button g1;
    public MovieSource g2;
    public ItemMobParam o3;
    public View p1;
    public String p2;
    public CheckableImageView u1;
    public String u2;
    public final RemoteImageView v1;
    public int v2;
    public ViewGroup x1;
    public String x2;
    public TextView y1;
    public String y2;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* bridge */ /* synthetic */ OnUIPlayListener getWrapperedListener() {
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

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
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

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // X.C0Y17, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // X.C0Y17, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.C0Y17
    public final String t2() {
        return "aladdin_movie";
    }

    @Override // X.C0Y17
    public final String u2() {
        return "general_search";
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.H);
    }

    @Override // X.C0Y17
    public final void s2() {
        View view = this.F;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS58S0100000_21(this, 52));
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.i;
        if (keepSurfaceTextureView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(keepSurfaceTextureView, new ACListenerS40S0100000_2(this, 1871));
        }
    }

    @Override // X.C0Y17
    public final void D2() {
        p pVarW2 = w2();
        if (pVarW2 != null && !pVarW2.LJ) {
            pVarW2.LJ = true;
            if (this.s == null) {
                return;
            }
            VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(LJJJIL());
            videoPlayMobEvent.LJJJJZI(Integer.valueOf(this.v2));
            videoPlayMobEvent.LIZJ = "general_search";
            videoPlayMobEvent.LJJLIIIJJIZ = "general_search";
            videoPlayMobEvent.LJJJJJ(this.s);
            videoPlayMobEvent.LJJLIIIJLLLLLLLZ = LJJJIL().LJFF;
            videoPlayMobEvent.LJIJJLI = null;
            videoPlayMobEvent.LJJLJLI = "aladdin_movie";
            videoPlayMobEvent.LJJLIIJ = 0;
            videoPlayMobEvent.LJJIJIIJIL = this.s.getAid();
            videoPlayMobEvent.LJJIIZI = this.u2;
            videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL(this.s, "video_play", "general_search"));
            videoPlayMobEvent.post();
        }
    }

    @Override // X.C0Y17
    public final void F2() {
        if (this.s == null) {
            return;
        }
        VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
        Integer numValueOf = Integer.valueOf(this.v2);
        if (numValueOf != null) {
            numValueOf.intValue();
            videoPlayFinishMobEvent.LJIIJJI = String.valueOf(numValueOf);
        }
        videoPlayFinishMobEvent.LIZJ = "general_search";
        videoPlayFinishMobEvent.LJJLIIIIJ = "general_search";
        videoPlayFinishMobEvent.LJJJJJ(this.s);
        videoPlayFinishMobEvent.LJJL = "aladdin_movie";
        videoPlayFinishMobEvent.LJIJJLI = null;
        videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
        videoPlayFinishMobEvent.LJLJL = LJJJIL().LJFF;
        videoPlayFinishMobEvent.LJJIJIIJIL = this.s.getAid();
        videoPlayFinishMobEvent.LJJIIZI = this.u2;
        videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(this.s, "video_play_finish", "general_search"));
        videoPlayFinishMobEvent.post();
    }

    @Override // X.C0Y17
    public final void H2() {
        p pVarW2 = w2();
        if (pVarW2 != null && pVarW2.LIZLLL != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - pVarW2.LIZLLL;
            pVarW2.LIZLLL = -1L;
            if (this.s != null && jCurrentTimeMillis >= 0) {
                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(LJJJIL());
                videoPlayTimeMobEvent.LLIIJLIL(Integer.valueOf(this.v2));
                videoPlayTimeMobEvent.LIZJ = "general_search";
                videoPlayTimeMobEvent.LJJLIIJ = "general_search";
                videoPlayTimeMobEvent.LJJJJL(this.s);
                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                videoPlayTimeMobEvent.LJJLIIIJJI = "aladdin_movie";
                videoPlayTimeMobEvent.LJIJJLI = null;
                videoPlayTimeMobEvent.LJJL = 0;
                videoPlayTimeMobEvent.LJJLIIIJ = LJJJIL().LJIIL;
                videoPlayTimeMobEvent.LJLL = LJJJIL().LJFF;
                videoPlayTimeMobEvent.LJJIJIIJIL = this.s.getAid();
                videoPlayTimeMobEvent.LJJIIZI = this.u2;
                videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(this.s, "play_time", "general_search"));
                videoPlayTimeMobEvent.post();
            }
        }
    }

    @Override // X.C0Y17
    public final Rect getLocation() {
        SearchMovie movieInfo;
        SearchMovie movieInfo2;
        if (this.f2495t.getMovieInfo() != null && (((movieInfo = this.f2495t.getMovieInfo()) != null && movieInfo.getAweme() != null) || ((movieInfo2 = this.f2495t.getMovieInfo()) != null && movieInfo2.getBanner() != null))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.i, this.v);
            Rect rect = this.u;
            int[] iArr = this.v;
            int i = iArr[0];
            rect.set(i, iArr[1], this.i.getWidth() + i, this.v[1] + this.i.getHeight());
        } else if (SearchAutoPlayAlgorithmExperiment.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.itemView, this.v);
            Rect rect2 = this.u;
            int[] iArr2 = this.v;
            int i2 = iArr2[0];
            rect2.set(i2, iArr2[1], this.itemView.getWidth() + i2, this.v[1] + this.itemView.getHeight());
        } else {
            this.u.set(0, 0, 1, 1);
        }
        return this.u;
    }

    @Override // X.C0Y17
    public final void A2() {
        EpisodeData firstEpisodeData;
        String desc;
        String aid;
        Integer videoType;
        Aweme aweme;
        Aweme aweme2;
        if (NoDoubleClickUtils.isDoubleClick(this.h)) {
            return;
        }
        MovieSource movieSource = this.b2;
        if (movieSource != null) {
            firstEpisodeData = movieSource.getFirstEpisodeData();
        } else {
            firstEpisodeData = null;
        }
        SearchResultClickMobEvent searchResultClickMobEventK2 = K2("click_video", firstEpisodeData);
        SearchMovie movieInfo = this.f2495t.getMovieInfo();
        if (movieInfo != null && (aweme2 = movieInfo.getAweme()) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        searchResultClickMobEventK2.LJLJLJ(desc);
        SearchMovie movieInfo2 = this.f2495t.getMovieInfo();
        if (movieInfo2 != null && (aweme = movieInfo2.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEventK2.LJLLILLLL(aid);
        searchResultClickMobEventK2.LJLLJ(UGCMonitor.TYPE_VIDEO);
        searchResultClickMobEventK2.post();
        SearchMovie movieInfo3 = this.f2495t.getMovieInfo();
        if (movieInfo3 != null && (videoType = movieInfo3.getVideoType()) != null && videoType.intValue() == 1) {
            MovieSource movieSource2 = this.b2;
            Intrinsics.checkNotNull(movieSource2);
            EpisodeData firstEpisodeData2 = movieSource2.getFirstEpisodeData();
            Intrinsics.checkNotNull(firstEpisodeData2);
            N2(firstEpisodeData2);
            this.l = true;
            return;
        }
        if (this.s != null) {
            this.l = true;
            FollowStatisticsServiceImpl.LJJI().LJIJJ(this.s, "general_search");
            C0Y1L.LIZIZ().LIZLLL(v2());
            p pVarW2 = w2();
            C0Y1L.LIZIZ().LIZJ = pVarW2.LIZLLL;
            C0Y1L.LIZIZ().LJII = true;
            pVarW2.LJI = null;
            this.f2494m.LJIILJJIL(null);
            this.o = null;
            C0Z5S c0z5s = new C0Z5S();
            c0z5s.LJJLIIIJ(null, Arrays.asList(this.s));
            C562600LvD.LIZ = c0z5s;
            S2(true);
            C878160YQh.LIZ.LIZ(LJJJIL());
        }
        C0YSV.LJI(this.h, "general_search", this.s, LJJJIL().LJFF, j2(), "", "");
        Bundle bundle = new Bundle();
        bundle.putString("id", this.s.getAid());
        bundle.putString("refer", "general_search");
        bundle.putString("video_from", "from_no_request");
        bundle.putInt("profile_enterprise_type", this.s.getEnterpriseType());
        bundle.putInt("page_type", 9);
        bundle.putString("search_keyword", LJJJIL().LJFF);
        bundle.putString("userid", null);
        bundle.putString("search_result_id", this.u2);
        bundle.putString("list_result_type", UGCMonitor.TYPE_VIDEO);
        FrameLayout frameLayout = this.h;
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(frameLayout, frameLayout.getWidth(), this.h.getHeight());
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//aweme/detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
        smartRouteBuildRoute.open();
    }

    @Override // X.C0Y17
    public final void C2(Aweme aweme) {
        p pVarW2;
        p pVarW22 = w2();
        if (pVarW22 != null && pVarW22.LIZIZ == 3 && (pVarW2 = w2()) != null) {
            pVarW2.LIZIZ = 4;
        }
        super.C2(aweme);
    }

    public final void P2(String str) {
        EpisodeData firstEpisodeData;
        MovieSource movieSource = this.b2;
        if (movieSource != null) {
            firstEpisodeData = movieSource.getFirstEpisodeData();
        } else {
            firstEpisodeData = null;
        }
        K2(str, firstEpisodeData).post();
    }

    public final void S2(boolean z) {
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C865590Xqk.LIZ((FragmentActivity) context, "general_search").a = true;
        }
    }

    @Override // X.C0Y17, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.T2.getValue();
        mixSearchChangeColorManager.LJIIL = true;
        mixSearchChangeColorManager.LIZLLL(true);
    }

    public final void J2(final Movie data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CheckableImageView checkableImageView = this.u1;
        if (checkableImageView != null) {
            checkableImageView.LJI();
        }
        MediumApi.MediumDataApi mediumDataApi = MediumApi.LIZ;
        String mudiumId = data.getCid();
        Intrinsics.checkNotNull(mudiumId);
        int i = !data.is_collect() ? 1 : 0;
        Intrinsics.checkNotNullParameter(mudiumId, "mudiumId");
        MediumApi.LIZ.changeMediumState(mudiumId, i).continueWith(new Continuation(this) { // from class: X.09DK
            public final /* synthetic */ C1HIH b;

            {
                this.b = this;
            }

            @Override // bolts.Continuation
            public final Object then(Task<C08EV> task) {
                if (!data.is_collect()) {
                    this.b.P2("click_favourite_button");
                } else {
                    this.b.P2("click_cancel_favourite");
                }
                Integer numLIZ = task.getResult().LIZ();
                if (numLIZ != null && numLIZ.intValue() == 0) {
                    data.set_collect(!r1.is_collect());
                }
                if (data.is_collect()) {
                    CheckableImageView checkableImageView2 = this.b.u1;
                    if (checkableImageView2 == null) {
                        return null;
                    }
                    checkableImageView2.setImageResource(R.drawable.__res_0x7f084238);
                    return Unit.INSTANCE;
                }
                CheckableImageView checkableImageView3 = this.b.u1;
                if (checkableImageView3 == null) {
                    return null;
                }
                checkableImageView3.setImageResource(R.drawable.__res_0x7f085613);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void T2(boolean z) {
        if (z) {
            ImageView imageView = this.E;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            ImageView imageView2 = this.E;
            if (imageView2 != null) {
                imageView2.startAnimation(this.G);
            }
            ImageView imageView3 = this.E;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.E;
        if (imageView4 != null && imageView4.getVisibility() == 8) {
            return;
        }
        ImageView imageView5 = this.E;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.E;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(8);
    }

    @Override // X.C0Y17, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        if (this.o3 == null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            this.o3 = C1184410gom.LIZ(itemView);
        }
        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) this.T2.getValue();
        String str2 = this.V2;
        ItemMobParam itemMobParam = this.o3;
        if (itemMobParam != null) {
            str = itemMobParam.LJFF;
        } else {
            str = null;
        }
        mixSearchChangeColorManager.LIZJ(!TextUtils.equals(str2, str));
    }

    @Override // X.C0Y17
    public final void x2(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.x2(itemView);
        this.C = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_play);
        this.D = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.naa);
        this.E = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf__res_0x7f0a4712);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oe4);
    }

    @Override // X.C0Y17
    public final void LJJLJLI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ImageView imageView = this.C;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ImageView imageView2 = this.D;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    T2(true);
                    return;
                }
                return;
            }
            T2(false);
            ImageView imageView3 = this.D;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.C;
            if (imageView4 == null) {
                return;
            }
            imageView4.setVisibility(0);
            return;
        }
        ImageView imageView5 = this.C;
        if (imageView5 != null) {
            imageView5.setVisibility(8);
        }
        T2(false);
        ImageView imageView6 = this.D;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(0);
    }

    public final void M2(Movie data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
        enterTagDetailEvent.LJJL = data.getChallengeId();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C0YSV.LIZJ(enterTagDetailEvent, C1184410gom.LIZ(itemView));
        View view = this.itemView;
        String challengeId = data.getChallengeId();
        String str = "";
        if (challengeId == null) {
            challengeId = "";
        }
        C1176270gbe.LIZ(-1, challengeId, view);
        if (data.isMediumAnchor() != null && Intrinsics.areEqual(data.isMediumAnchor(), Boolean.TRUE)) {
            String strLIZIZ = C1339250kqW.LIZIZ();
            String cid = data.getCid();
            if (cid == null) {
                cid = "";
            }
            C1339250kqW.LIZLLL(strLIZIZ, cid, "general_search");
            EnterEntertainmentMobEvent enterEntertainmentMobEvent = new EnterEntertainmentMobEvent();
            enterEntertainmentMobEvent.LJJIJIIJI("general_search");
            String cid2 = data.getCid();
            if (cid2 != null) {
                str = cid2;
            }
            enterEntertainmentMobEvent.LJJI("entertainment_id", str);
            enterEntertainmentMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
            enterEntertainmentMobEvent.post();
            return;
        }
        MovieSource movieSource = this.b2;
        if (movieSource != null) {
            Intrinsics.checkNotNull(movieSource);
            if (movieSource.getSchema() != null) {
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                MovieSource movieSource2 = this.b2;
                Intrinsics.checkNotNull(movieSource2);
                c2249061Cth.LJFF(movieSource2.getSchema(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "general_search")));
                return;
            }
        }
        if (!TextUtils.isEmpty(data.getSchema())) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJFF(data.getSchema(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "general_search")));
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth2 = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://challenge/detail/");
        sb.append(data.getChallengeId());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("enter_from", "general_search");
        c1b0h.LIZIZ("is_commerce", "0");
        c2249061Cth2.LJIIIZ(c1b0h.LIZJ());
    }

    public final void N2(EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        String scheme = episodeData.getScheme();
        String str = "";
        if (!TextUtils.isEmpty(scheme)) {
            IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
            if (BdpApiUtils.isMicroAppSchema(scheme) && iMiniAppDistributeServiceLJ.LIZJ()) {
                Uri uri = Uri.parse(scheme);
                String queryParameter = uri.getQueryParameter(Scene.SCENE_SERVICE);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                String queryParameter2 = uri.getQueryParameter("location");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi(queryParameter, queryParameter2, "general_search", "search_card", "general_search", "aladdin_card", DistributeType.NATIVE));
                aVarLIZIZ.LIZ = scheme;
                scheme = aVarLIZIZ.LIZLLL();
            }
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            HashMap map = new HashMap();
            map.put("search_result_id", this.u2);
            String str2 = LJJJIL().LJIIL;
            if (str2 == null) {
                str2 = "";
            }
            map.put("search_id", str2);
            map.put("enter_from", "general_search");
            map.put("launch_from", "general_search");
            c2249061Cth.LJFF(scheme, map);
        }
        String episodeId = episodeData.getEpisodeId();
        if (episodeId != null) {
            str = episodeId;
        }
        this.y2 = str;
    }

    public final SearchResultClickMobEvent K2(String str, EpisodeData episodeData) {
        boolean z;
        String str2;
        String mpName;
        Integer numValueOf;
        LongVideoTag longVideoTagLIZ;
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJZ(this.p2);
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(this.v2));
        searchResultClickMobEventLIZIZ.LJLI(this.u2);
        String str3 = ProfileManager.VERSION;
        searchResultClickMobEventLIZIZ.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEventLIZIZ.LJJI("cid", this.x2);
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        ViewGroup viewGroup = this.x1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        searchResultClickMobEventLIZIZ.LJJI("is_watch_button", str2);
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        MovieSource movieSource = this.g2;
        if (movieSource == null || (mpName = movieSource.getMpName()) == null) {
            mpName = "";
        }
        searchResultClickMobEventLIZIZ.LJJI("tv_source_original", mpName);
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        MovieSource movieSource2 = this.b2;
        String tagWord = null;
        if (movieSource2 != null) {
            numValueOf = Integer.valueOf(movieSource2.getPaymentStatus());
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJI("pay_type", String.valueOf(numValueOf));
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        Movie movie = this.V1;
        if (movie != null && movie.isMovie()) {
            if (episodeData != null && (longVideoTagLIZ = C1217540hgD.LIZ(episodeData, getContext())) != null) {
                tagWord = longVideoTagLIZ.getTagWord();
            }
            if (TextUtils.isEmpty(tagWord)) {
                str3 = "0";
            }
            searchResultClickMobEventLIZIZ.LJJI("movie_is_vip", str3);
            Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        }
        return searchResultClickMobEventLIZIZ;
    }

    public final void R2(String str, String str2) {
        boolean z;
        String str3;
        String mpName;
        Integer numValueOf;
        String desc;
        EpisodeData firstEpisodeData;
        LongVideoTag longVideoTagLIZ;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        searchResultShowMobEventLIZJ.LJZ(this.p2);
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(this.v2));
        searchResultShowMobEventLIZJ.LJLI(this.u2);
        String str4 = ProfileManager.VERSION;
        searchResultShowMobEventLIZJ.LJLLI(ProfileManager.VERSION);
        searchResultShowMobEventLIZJ.LJJI("cid", this.x2);
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        ViewGroup viewGroup = this.x1;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        searchResultShowMobEventLIZJ.LJJI("is_watch_button", str3);
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        MovieSource movieSource = this.g2;
        if (movieSource == null || (mpName = movieSource.getMpName()) == null) {
            mpName = "";
        }
        searchResultShowMobEventLIZJ.LJJI("tv_source_original", mpName);
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        MovieSource movieSource2 = this.b2;
        String tagWord = null;
        if (movieSource2 != null) {
            numValueOf = Integer.valueOf(movieSource2.getPaymentStatus());
        } else {
            numValueOf = null;
        }
        searchResultShowMobEventLIZJ.LJJI("pay_type", String.valueOf(numValueOf));
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        SearchMovie movieInfo = this.f2495t.getMovieInfo();
        if (movieInfo != null && (aweme2 = movieInfo.getAweme()) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        searchResultShowMobEventLIZJ.LJLJLJ(desc);
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(getPosition()));
        searchResultShowMobEventLIZJ.LJJIIZI(str2);
        searchResultShowMobEventLIZJ.LJLLJ(str);
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            SearchMovie movieInfo2 = this.f2495t.getMovieInfo();
            if (movieInfo2 != null && (aweme = movieInfo2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        }
        Movie movie = this.V1;
        if (movie != null && movie.isMovie()) {
            MovieSource movieSource3 = this.b2;
            if (movieSource3 != null && (firstEpisodeData = movieSource3.getFirstEpisodeData()) != null && (longVideoTagLIZ = C1217540hgD.LIZ(firstEpisodeData, getContext())) != null) {
                tagWord = longVideoTagLIZ.getTagWord();
            }
            if (TextUtils.isEmpty(tagWord)) {
                str4 = "0";
            }
            searchResultShowMobEventLIZJ.LJJI("movie_is_vip", str4);
            Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        }
        searchResultShowMobEventLIZJ.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HIH(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var) {
        super(itemView, interfaceC872300Y3t, a0Var);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.A = null;
        this.B = a0Var;
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._31__res_0x7f0ac2d0);
        this.I = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sif);
        this.f4971J = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r9f);
        this.N = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.huo);
        this.f4972O = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hup);
        this.R = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qo_);
        this.v1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rle);
        this.p2 = "";
        this.u2 = "";
        this.x2 = "";
        this.y2 = "";
        this.G2 = new PthreadTimer("SearchMovieViewHolder");
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 110));
        this.P2 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 111));
        this.T2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 453));
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359, 1, 0.5f, 1, 0.5f);
        this.G = rotateAnimation;
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(1000);
        if (C860140Xhx.LIZ()) {
            itemView.setPadding(itemView.getPaddingLeft(), SearchUiQualityUpgradeHelper.LIZIZ, itemView.getPaddingRight(), itemView.getPaddingBottom());
        }
    }

    public final void O2(String str, boolean z, EpisodeData episode, boolean z2) {
        String mpName;
        String tagWord;
        Object obj;
        String tagWord2;
        Intrinsics.checkNotNullParameter(episode, "episode");
        SearchResultClickMobEvent searchResultClickMobEventK2 = K2(str, episode);
        HashMap map = new HashMap();
        MovieSource movieSource = this.b2;
        String str2 = "";
        if (movieSource == null || (mpName = movieSource.getMpName()) == null) {
            mpName = "";
        }
        map.put("tv_source", mpName);
        map.put("tv_rank", String.valueOf(episode.getSeq()));
        map.put("eid", this.y2);
        if (!z2) {
            String str3 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("tv_is_expose", obj);
            LongVideoTag longVideoTagLIZ = C1217540hgD.LIZ(episode, getContext());
            if (longVideoTagLIZ != null) {
                tagWord2 = longVideoTagLIZ.getTagWord();
            } else {
                tagWord2 = null;
            }
            if (TextUtils.isEmpty(tagWord2)) {
                str3 = "0";
            }
            map.put("tv_is_vip", str3);
        }
        LongVideoTag longVideoTagLIZ2 = C1217540hgD.LIZ(episode, getContext());
        if (longVideoTagLIZ2 != null && (tagWord = longVideoTagLIZ2.getTagWord()) != null) {
            str2 = tagWord;
        }
        map.put("link_name", str2);
        searchResultClickMobEventK2.appendExtraParams(map);
        searchResultClickMobEventK2.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:472:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I2(final com.ss.android.ugc.aweme.discover.model.Movie r22, com.ss.android.ugc.aweme.discover.model.MovieModule r23, final java.util.List<com.ss.android.ugc.aweme.discover.model.MovieSource> r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HIH.I2(com.ss.android.ugc.aweme.discover.model.Movie, com.ss.android.ugc.aweme.discover.model.MovieModule, java.util.List, boolean):void");
    }
}
