package X;

import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0kKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319620kKr implements IPlayListener {
    public final /* synthetic */ FormatLiveSingleFeedCard a;

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        IPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        IPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        IPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        IPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        IPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final /* synthetic */ void onPreRenderReady(String str) {
        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        IPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        IPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public C1319620kKr(FormatLiveSingleFeedCard formatLiveSingleFeedCard) {
        this.a = formatLiveSingleFeedCard;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlaying(String str) {
        FormatLiveSingleFeedCard formatLiveSingleFeedCard = this.a;
        if (formatLiveSingleFeedCard.P) {
            formatLiveSingleFeedCard.LJIJI();
        }
        if (FormatLiveFragment.e) {
            this.a.LJIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        long jCurrentTimeMillis;
        IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        this.a.LJIILL();
        FormatLiveSingleFeedCard formatLiveSingleFeedCard = this.a;
        formatLiveSingleFeedCard.getClass();
        HashMap map = new HashMap();
        formatLiveSingleFeedCard.LJIIZILJ(map);
        if (formatLiveSingleFeedCard.f4761t > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - formatLiveSingleFeedCard.f4761t;
        } else {
            jCurrentTimeMillis = -1;
        }
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_feed_video_show", map, "com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard", "com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard", "mobVideoShow", "()V", "0");
        FormatLiveSingleFeedCard formatLiveSingleFeedCard2 = this.a;
        if (formatLiveSingleFeedCard2.P) {
            formatLiveSingleFeedCard2.LJIJI();
        }
        if (FormatLiveFragment.e) {
            this.a.LJIJI();
        }
    }
}
