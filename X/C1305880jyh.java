package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenEyeRemindEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeGestureSeekContainer;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeSeekBar;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.TeenLandscapeLoadingWidget;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305880jyh extends TeenBaseFeedPanel {
    public TeenLandscapeLoadingWidget u;
    public boolean v;
    public final C871390Y0g w;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLIZIL(boolean z, Aweme aweme, Aweme aweme2) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y0g] */
    public C1305880jyh() {
        super(8, 1);
        this.w = new OnUIPlayListener() { // from class: X.0Y0g
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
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
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                this.a.LLILZ(z, false);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                C1305880jyh c1305880jyh = this.a;
                if (!c1305880jyh.v) {
                    UiExtKt.LJIILL(c1305880jyh.u);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                this.a.LLILZ(z, true);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1305930jym LLILII() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        final MobParams mobParams = this.a;
        final C1308400k2l c1308400k2l = this.p;
        return new AbstractC1305930jym(context, fragment, mobParams, c1308400k2l) { // from class: X.0jyi
            public final Fragment b;
            public final MobParams c;
            public final C1308400k2l d;

            @Override // X.AbstractC1305930jym
            public final int LJJII() {
                return R.layout.__res_0x7f0d365d;
            }

            @Override // X.AbstractC1305930jym
            public final InterfaceC1306000jyt LJJI(int i, View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TeenBaseFeedViewHolder(itemView, this.b, this.c, this.d) { // from class: X.0k2r
                    public final boolean I;

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
                    public final String LJIILLIIL() {
                        return "landscape_play";
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
                    public final boolean isLandscape() {
                        return this.I;
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
                    public final void onViewHolderUnSelected() {
                        super.onViewHolderUnSelected();
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
                    public final void unBind() {
                        super.unBind();
                        EventBusWrapper.unregister(this);
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
                    public final C1308740k3J LJIIL() {
                        String aid;
                        String enterFrom = this.c.getEnterFrom();
                        boolean z = this.I;
                        Aweme aweme = this.x;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        return new C1308740k3J(enterFrom, 0, z ? 1 : 0, aid);
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
                    public void onEyeRemindEvent(TeenEyeRemindEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        super.onEyeRemindEvent(event);
                        if (event.isShow()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.z3l));
                            C903803Yj.LIZIZ(arrayList, null).start();
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.z3l));
                            C903803Yj.LIZ(arrayList2).start();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
                    public final void LJIIJ(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        this.d.getClass();
                        C1308400k2l c1308400k2l2 = this.d;
                        Context context2 = this.a.getContext();
                        Video video = aweme.getVideo();
                        FrameLayout frameLayout = this.j;
                        SmartImageView smartImageView = this.k;
                        aweme.getOcrLocation();
                        c1308400k2l2.getClass();
                        C1308400k2l.LIZJ(context2, video, frameLayout, smartImageView);
                        int i2 = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        ViewUtils.LJIILJJIL(c14he.LJIIJ, this.p, this.q);
                        ViewUtils.LJIILJJIL(c14he.LJIIJJI, this.r, this.s);
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
                    public final void onViewHolderSelected(int i2) {
                        TeenAmeBaseFragment teenAmeBaseFragment;
                        String str;
                        Boolean boolValueOf;
                        TeenVideoMobPresenter teenVideoMobPresenter;
                        AbstractC1306010jyu abstractC1306010jyu;
                        TeenBaseFeedPanel teenBaseFeedPanelHV;
                        C1309880k59 c1309880k59;
                        C1309880k59 c1309880k592;
                        super.onViewHolderSelected(i2);
                        C1318760kJT c1318760kJT = this.z;
                        if (c1318760kJT != null) {
                            c1318760kJT.bl1(Integer.valueOf(i2), "on_page_selected");
                        }
                        Fragment fragment2 = this.b;
                        AbstractC1304120jvr abstractC1304120jvrLLIIJI = null;
                        if (fragment2 instanceof TeenAmeBaseFragment) {
                            teenAmeBaseFragment = (TeenAmeBaseFragment) fragment2;
                        } else {
                            teenAmeBaseFragment = null;
                        }
                        if (teenAmeBaseFragment != null && teenAmeBaseFragment.d) {
                            Aweme aweme = this.x;
                            if (aweme == null) {
                                return;
                            }
                            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL = LJIILL();
                            if (teenSharedVideoStateVMLJIILL != null && (c1309880k592 = teenSharedVideoStateVMLJIILL.b) != null) {
                                str = c1309880k592.LIZJ;
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.areEqual(str, C1310410k60.LIZJ(aweme))) {
                                LJJI(0L, "landscape_play", true);
                                return;
                            }
                            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL2 = LJIILL();
                            if (teenSharedVideoStateVMLJIILL2 != null && (c1309880k59 = teenSharedVideoStateVMLJIILL2.b) != null) {
                                boolValueOf = Boolean.valueOf(c1309880k59.LIZLLL);
                            } else {
                                boolValueOf = null;
                            }
                            LJJII(true);
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                return;
                            }
                            Fragment fragment3 = this.b;
                            if ((fragment3 instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment3) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null) {
                                abstractC1304120jvrLLIIJI = teenBaseFeedPanelHV.LLIIJI();
                            }
                            if (!(abstractC1304120jvrLLIIJI instanceof TeenVideoMobPresenter) || (teenVideoMobPresenter = (TeenVideoMobPresenter) abstractC1304120jvrLLIIJI) == null) {
                                return;
                            }
                            teenVideoMobPresenter.LJIILIIL.onPlaying(aweme.getAid());
                            return;
                        }
                        this.D = false;
                    }

                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
                    public final void bind(Aweme aweme, int i2) {
                        super.bind(aweme, i2);
                        EventBusWrapper.register(this);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        TeenAmeBaseFragment teenAmeBaseFragment;
                        super(itemView, fragment, mobParams, feedAdaptationHelper, 8);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
                        C1304650jwi c1304650jwiLIZ = null;
                        if ((fragment instanceof TeenAmeBaseFragment) && (teenAmeBaseFragment = (TeenAmeBaseFragment) fragment) != null) {
                            c1304650jwiLIZ = C1300460jpx.LIZ(teenAmeBaseFragment);
                        }
                        AbstractC1309620k4j abstractC1309620k4j = new AbstractC1309620k4j() { // from class: X.0k3B
                            @Override // X.AbstractC1330370kcC
                            public final int LJIILLIIL() {
                                return R.layout.__res_0x7f0d3675;
                            }

                            @Override // X.AbstractC1309620k4j
                            public final AbstractC1309630k4k LJIJJLI(final View view) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                return new TeenLandscapePlayControlWidgetView(view) { // from class: X.0k3R

                                    /* renamed from: X, reason: collision with root package name */
                                    public LikeLayout f3146X;

                                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
                                    public final void LJIILJJIL() {
                                    }

                                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
                                    public final void LJIIZILJ() {
                                    }

                                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
                                    public final void LJIJ() {
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(view);
                                        Intrinsics.checkNotNullParameter(view, "view");
                                    }

                                    @Override // X.InterfaceC1309380k4L
                                    public final void LIZIZ(MotionEvent motionEvent) {
                                        LikeLayout likeLayout;
                                        float rawX;
                                        C1318760kJT c1318760kJT = this.a;
                                        if (c1318760kJT != null) {
                                            c1318760kJT.bl1(1, "digg_aweme");
                                        }
                                        if (C1305620jyH.LIZIZ.hasLogin() && (likeLayout = this.f3146X) != null) {
                                            float rawY = 0.0f;
                                            if (motionEvent != null) {
                                                rawX = motionEvent.getRawX();
                                                rawY = motionEvent.getRawY();
                                            } else {
                                                rawX = 0.0f;
                                            }
                                            likeLayout.LIZ(rawX, rawY);
                                        }
                                        LJIILIIL();
                                    }

                                    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapePlayControlWidgetView
                                    public final void LJJIII(View view2) {
                                        Intrinsics.checkNotNullParameter(view2, "view");
                                        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7q);
                                        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bki);
                                        this.f12920m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7r);
                                        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c66);
                                        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c67);
                                        this.s = (TeenLandscapeGestureSeekContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z3v);
                                        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2e);
                                        this.x = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2g);
                                        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nbi);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7m);
                                        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7n);
                                        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7k);
                                        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n76);
                                        this.F = (TeenLandscapeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7p);
                                        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_pop_time_current);
                                        this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_pop_time_total);
                                        this.f12918J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bvp);
                                        this.K = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iv_play);
                                        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7j);
                                        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7i);
                                        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n7o);
                                        this.f3146X = (LikeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n8l);
                                    }
                                };
                            }
                        };
                        C1308620k37 c1308620k37 = new C1308620k37(c1304650jwiLIZ);
                        WidgetManager widgetManagerOf = WidgetManager.of(fragment, itemView);
                        this.I = true;
                        this.f12912t.setVisibility(8);
                        this.u.setVisibility(8);
                        LJIJI();
                        if (widgetManagerOf != null) {
                            widgetManagerOf.setDataCenter(this.z);
                            widgetManagerOf.load(R.id.z3l, abstractC1309620k4j);
                            widgetManagerOf.load(R.id.z69, c1308620k37);
                        }
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(c1308400k2l, "feedAdaptationHelper");
                this.b = fragment;
                this.c = mobParams;
                this.d = c1308400k2l;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onDestroyView();
        C1305840jyd c1305840jydLLIILZL = LLIILZL();
        if (c1305840jydLLIILZL != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
            interfaceC1308480k2t.LJIIL(this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1304120jvr LLILL(TeenAmeBaseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TeenVideoMobPresenter(it, true);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void handlePageResume(boolean z) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof C1308460k2r) && (teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL) != null) {
            teenBaseFeedViewHolder.handlePageResume();
        }
    }

    public final void LLILZ(boolean z, boolean z2) {
        this.v = z;
        if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
            DmtToast.makeNeutralToast(UiExtKt.LJI(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
        }
        if (z && (!z2 || !NetworkUtils.isNetworkAvailable(UiExtKt.LJI()))) {
            UiExtKt.LJJIFFI(this.u, true);
        } else {
            UiExtKt.LJIILL(this.u);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        C1309880k59 c1309880k59;
        Aweme aweme;
        TeenSharedVideoStateVM teenSharedVideoStateVMLLIIJLIL;
        C1309880k59 c1309880k592;
        C1309880k59 c1309880k593;
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onViewCreated(view, bundle);
        if (view != null) {
            this.u = (TeenLandscapeLoadingWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie4);
            C1305840jyd c1305840jydLLIILZL = LLIILZL();
            if (c1305840jydLLIILZL != null && (interfaceC1308480k2t = c1305840jydLLIILZL.a) != null) {
                interfaceC1308480k2t.LIZ(this.w);
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLLIIJLIL2 = LLIIJLIL();
            if (teenSharedVideoStateVMLLIIJLIL2 != null && (c1309880k593 = teenSharedVideoStateVMLLIIJLIL2.b) != null && c1309880k593.LJ) {
                LLILZ(true, false);
            } else if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI()) && ((teenSharedVideoStateVMLLIIJLIL = LLIIJLIL()) == null || (c1309880k592 = teenSharedVideoStateVMLLIIJLIL.b) == null || !c1309880k592.LIZLLL)) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
                UiExtKt.LJJIFFI(this.u, true);
            }
        }
        TeenSharedVideoStateVM teenSharedVideoStateVMLLIIJLIL3 = LLIIJLIL();
        if (teenSharedVideoStateVMLLIIJLIL3 != null && (c1309880k59 = teenSharedVideoStateVMLLIIJLIL3.b) != null && (aweme = c1309880k59.LIZIZ) != null) {
            LLIIIZ().setData(CollectionsKt__CollectionsJVMKt.listOf(aweme));
        }
    }
}
