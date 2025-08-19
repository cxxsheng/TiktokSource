package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.speed.ITeenVideoSpeedPlayService;
import com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModel;
import com.ss.android.ugc.aweme.teen.commonfeed.api.speed.TeenVideoSpeedPlayModelKt;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0k87, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311720k87 extends C2377609Df {
    public boolean e;
    public final Lazy a = TeenQuickExtKt.LIZ(this, TeenFeedActionVM.class);
    public final Lazy b = TeenQuickExtKt.LIZ(this, C782950Ugk.class);
    public final Lazy c = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);
    public final Lazy d = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);
    public final C868920Xw7 f = new OnUIPlayListener() { // from class: X.0Xw7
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
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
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
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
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
        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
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
        public final void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            this.a.T();
        }
    };

    public final Aweme U() {
        MutableLiveData<Aweme> mutableLiveData;
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (mutableLiveData = c1305840jyd.d) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    public final void T() {
        String enterFrom;
        Integer numValueOf;
        float speed;
        String aid;
        Boolean boolValueOf;
        Boolean value;
        int iHashCode;
        TeenAlbumInfo teenAlbumInfo;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1308480k2t interfaceC1308480k2t;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        AbstractC1306010jyu abstractC1306010jyu;
        TeenBaseFeedPanel teenBaseFeedPanelHV;
        AbstractC1306010jyu abstractC1306010jyu2;
        TeenBaseFeedPanel teenBaseFeedPanelHV2;
        MobParams mobParams;
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.c.getValue();
        if (teenFeedActionVM != null) {
            Fragment fragment = QPresenterKt.getFragment(this);
            String albumId = null;
            if ((fragment instanceof AbstractC1306010jyu) && (abstractC1306010jyu2 = (AbstractC1306010jyu) fragment) != null && (teenBaseFeedPanelHV2 = abstractC1306010jyu2.HV()) != null && (mobParams = teenBaseFeedPanelHV2.a) != null) {
                enterFrom = mobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            Fragment fragment2 = QPresenterKt.getFragment(this);
            if ((fragment2 instanceof AbstractC1306010jyu) && (abstractC1306010jyu = (AbstractC1306010jyu) fragment2) != null && (teenBaseFeedPanelHV = abstractC1306010jyu.HV()) != null) {
                numValueOf = Integer.valueOf(teenBaseFeedPanelHV.b);
            } else {
                numValueOf = null;
            }
            C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
            if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2t.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
            Aweme awemeU = U();
            if (awemeU != null) {
                aid = awemeU.getAid();
            } else {
                aid = null;
            }
            TeenAmeBaseFragment teenAmeBaseFragmentLJ = TeenQuickExtKt.LJ(this);
            if (teenAmeBaseFragmentLJ != null) {
                boolValueOf = Boolean.valueOf(teenAmeBaseFragmentLJ.d);
            } else {
                boolValueOf = null;
            }
            C782950Ugk c782950Ugk = (C782950Ugk) this.b.getValue();
            if (c782950Ugk != null && (mutableLiveData = c782950Ugk.a) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            Aweme awemeU2 = U();
            if (awemeU2 != null && (teenAlbumInfo = awemeU2.teenAlbumInfo) != null) {
                albumId = teenAlbumInfo.getAlbumId();
            }
            boolean z = this.e;
            Fragment fragment3 = QPresenterKt.getFragment(this);
            if (fragment3 != null) {
                iHashCode = fragment3.hashCode();
            } else {
                iHashCode = 0;
            }
            teenFeedActionVM.sendAction(TeenVideoSpeedPlayModelKt.toChangeSpeedPlay(((ITeenVideoSpeedPlayService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenVideoSpeedPlayService.class))).getVideoSpeed(new TeenVideoSpeedPlayModel(enterFrom, aid, Float.valueOf(speed), numValueOf, boolValueOf, value, albumId, Boolean.valueOf(z), Integer.valueOf(iHashCode)))));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIL(this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        LifecycleOwner lifecycleOwnerLIZLLL;
        LifecycleOwner lifecycleOwnerLIZLLL2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.a.getValue();
        if (teenFeedActionVM != null && (lifecycleOwnerLIZLLL2 = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedActionVM.getAction().observe(lifecycleOwnerLIZLLL2, new C1177104cI(new ALambdaS912S0100000_28(this, 436)));
        }
        TeenFeedActionVM teenFeedActionVM2 = (TeenFeedActionVM) this.c.getValue();
        if (teenFeedActionVM2 != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedActionVM2.getAction().observe(lifecycleOwnerLIZLLL, new C1177104cI(new ALambdaS912S0100000_28(this, 436)));
        }
        C1305840jyd c1305840jyd = (C1305840jyd) this.d.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LIZ(this.f);
        }
        TeenAmeBaseFragment teenAmeBaseFragmentLJ = TeenQuickExtKt.LJ(this);
        if (teenAmeBaseFragmentLJ != null && teenAmeBaseFragmentLJ.d) {
            T();
        }
        TeenAmeBaseFragment teenAmeBaseFragmentLJ2 = TeenQuickExtKt.LJ(this);
        if (teenAmeBaseFragmentLJ2 != null) {
            teenAmeBaseFragmentLJ2.vV(new ALambdaS905S0100000_21(this, 215));
        }
    }
}
