package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment;
import com.ss.android.ugc.aweme.topic.video.TopicVideoItemDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Xyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870470Xyc extends AbstractC872470Y4k {
    public static final /* synthetic */ int v = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Fragment f2488m;
    public final Lazy n;
    public final Lazy o;
    public final C873710Y9e p;
    public final Lazy q;
    public Aweme r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2489t;
    public int u;

    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        C866380Xs1 c866380Xs1;
        View view = this.itemView;
        if ((view instanceof C866380Xs1) && (c866380Xs1 = (C866380Xs1) view) != null) {
            c866380Xs1.LJFF(c871930Y2i);
        }
    }

    public final boolean u2(String str) {
        String aid;
        Aweme aweme = this.r;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, str);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v2) {
        String aid;
        Intrinsics.checkNotNullParameter(v2, "v");
        super.onViewAttachedToWindow(v2);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        Aweme aweme = this.r;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("search_result_id", aid);
        eventMapBuilder.appendParam("enter_from", "challenge");
        eventMapBuilder.appendParam("token_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilder.appendParam("rank", this.u);
        eventMapBuilder.appendParam("tag_id", LJJJIL().LJJJLIIL);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        eventMapBuilder.appendParam("previous_page", LJJJIL().LJIJJ);
        eventMapBuilder.appendParam("challenge_session_id", LJJJIL().LJJJJZI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tag_result_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailSingleCardViewHolder", "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailSingleCardViewHolder", "mobShow", "()V", "0");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C870470Xyc(BaseTopicVPContainerFragment baseTopicVPContainerFragment, final C866380Xs1 itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, CachalotContext cachalotContext) {
        SearchPlayerCore searchPlayerCore;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        super(itemView, (SearchVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, interfaceC872300Y3t, c0y11, new TopicVideoItemDelegate(searchVideoView, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, interfaceC872300Y3t, a0Var, c0y11, itemView));
        this.f2488m = baseTopicVPContainerFragment;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(590));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(589));
        C873710Y9e c873710Y9e = new C873710Y9e(this.h.getDataProvider(), this.h, cachalotContext);
        this.p = c873710Y9e;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(cachalotContext, 1048));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(588));
        this.f2489t = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1047));
        this.u = -1;
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0Xvl
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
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

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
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
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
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

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(7));
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(6));
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(MediaError mediaError) {
                String str;
                C870470Xyc c870470Xyc = this.a;
                if (mediaError != null) {
                    str = mediaError.sourceId;
                } else {
                    str = null;
                }
                if (!c870470Xyc.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(1));
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str) {
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(2));
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                C866380Xs1 c866380Xs1;
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum;
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(4));
                View view = itemView;
                if ((view instanceof C866380Xs1) && (c866380Xs1 = (C866380Xs1) view) != null && (searchSlidesPhotosAlbum = c866380Xs1.getSearchSlidesPhotosAlbum()) != null) {
                    searchSlidesPhotosAlbum.LJIIIIZZ();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                C866380Xs1 c866380Xs1;
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum;
                C0YWY c0ywy;
                if (!this.a.u2(str)) {
                    return;
                }
                SearchVideoDataProvider dataProvider = this.a.h.getDataProvider();
                if (dataProvider != null && (c0ywy = dataProvider.g) != null) {
                    this.a.LLJJIJIIJIL(new C871930Y2i(11, c0ywy.LJI(), c0ywy.LIZLLL()));
                }
                View view = itemView;
                if ((view instanceof C866380Xs1) && (c866380Xs1 = (C866380Xs1) view) != null && (searchSlidesPhotosAlbum = c866380Xs1.getSearchSlidesPhotosAlbum()) != null) {
                    searchSlidesPhotosAlbum.LJIIJ();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
                C866380Xs1 c866380Xs1;
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum;
                C870470Xyc c870470Xyc = this.a;
                String str = null;
                if (playerEvent != null) {
                    str = playerEvent.LIZ;
                }
                if (!c870470Xyc.u2(str)) {
                    return;
                }
                C20058113Tk.LIZJ();
                Aweme aweme = this.a.r;
                if (aweme != null) {
                    EventBusWrapper.post(new C0Y16(aweme));
                }
                C870470Xyc c870470Xyc2 = this.a;
                Intrinsics.checkNotNull(playerEvent);
                c870470Xyc2.LLJJIJIIJIL(new C871930Y2i(0, playerEvent.LIZJ));
                View view = itemView;
                if ((view instanceof C866380Xs1) && (c866380Xs1 = (C866380Xs1) view) != null && (searchSlidesPhotosAlbum = c866380Xs1.getSearchSlidesPhotosAlbum()) != null) {
                    searchSlidesPhotosAlbum.LJIIL(true);
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(z));
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                if (!this.a.u2(str)) {
                    return;
                }
                this.a.LLJJIJIIJIL(new C871930Y2i(5));
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        c873710Y9e.g = a0Var;
        SearchVideoDataProvider dataProvider = this.h.getDataProvider();
        if (dataProvider != null) {
            dataProvider.p = c873710Y9e;
        }
        SearchVideoDataProvider dataProvider2 = this.h.getDataProvider();
        if (dataProvider2 != null) {
            dataProvider2.LIZ(c0y3f);
        }
        this.i.setPlaceholderImage(R.color.__res_0x7f060040);
        InterfaceC872040Y2t core = this.h.getCore();
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
    }
}
