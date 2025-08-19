package X;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.shopping.api.playback.IECPlaybackVideoView;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.bytedance.android.shopping.api.playback.IECVideoListener;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.android.shopping.api.video.VideoModelConvertor;
import com.bytedance.common.utility.DigestUtils;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECLegacyVideoPlayer;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.144K, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144K implements IECPlaybackVideoView, OnUIPlayListener {
    public final boolean a;
    public final String b;
    public final String c;
    public IPlayerManager d;
    public C144L e;
    public IECVideoListener f;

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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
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

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void saveSharePlayer() {
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final View getView() {
        return this.e;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void pauseVideo() {
        C144L c144l = this.e;
        if (c144l != null) {
            c144l.pause();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void resumeVideo() {
        C144L c144l = this.e;
        if (c144l != null) {
            c144l.resume();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean useSharePlayer() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final Surface getSurface() {
        C144L c144l = this.e;
        if (c144l != null) {
            return c144l.getSurface();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final TextureView getTextureView() {
        C144L c144l = this.e;
        if (c144l != null) {
            return c144l.getTextureView();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final int getWatchedDuration() {
        C144L c144l = this.e;
        if (c144l != null) {
            return (int) c144l.getWatchedDuration();
        }
        return 0;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean isIdle() {
        C144L c144l = this.e;
        if (c144l == null || !c144l.isIdle()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final boolean isPlaying() {
        C144L c144l = this.e;
        if (c144l == null || !c144l.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void playVideo() {
        C144L c144l = this.e;
        if (c144l != null) {
            c144l.LIZJ(this);
        }
        C144L c144l2 = this.e;
        if (c144l2 != null) {
            c144l2.setPlayListener(this);
        }
        if (getWatchedDuration() > 0 && this.d == null) {
            resumeVideo();
            return;
        }
        C144L c144l3 = this.e;
        if (c144l3 == null) {
            return;
        }
        c144l3.play();
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setECVideoListener(IECVideoListener iECVideoListener) {
        this.f = iECVideoListener;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setSpeed(float f) {
        C144L c144l = this.e;
        if (c144l != null) {
            c144l.setSpeed(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onPaused();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onPlayCompleted();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onPlaying();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onPlaying();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void release(boolean z) {
        if (this.d == null || z) {
            C144L c144l = this.e;
            if (c144l != null) {
                c144l.stop();
            }
            C144L c144l2 = this.e;
            if (c144l2 != null) {
                c144l2.release();
            }
        }
        C144L c144l3 = this.e;
        if (c144l3 != null) {
            c144l3.LIZJ(this);
        }
        this.e = null;
        this.f = null;
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void seek(float f) {
        C144L c144l = this.e;
        if (c144l != null) {
            Long lValueOf = Long.valueOf(c144l.getDuration());
            long jLongValue = lValueOf.longValue();
            if (jLongValue > 0 && f <= jLongValue) {
                long jLongValue2 = lValueOf.longValue();
                C144L c144l2 = this.e;
                if (c144l2 != null) {
                    c144l2.seekTo((f / jLongValue2) * 100);
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final View initialize(Context context) {
        IPlayerManager iPlayerManagerLJJIJL;
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        C144L c144l = this.e;
        if (c144l != null) {
            return c144l;
        }
        IFollowFeedService iFollowFeedServiceLJ = FollowFeedServiceImpl.LJ();
        String str3 = "";
        if (iFollowFeedServiceLJ != null) {
            String str4 = this.b;
            if (str4 == null) {
                str4 = "";
            }
            iPlayerManagerLJJIJL = iFollowFeedServiceLJ.LJJIJL(str4);
        } else {
            iPlayerManagerLJJIJL = null;
        }
        String str5 = this.b;
        if (str5 != null && str5.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (str = this.c) != null && str.length() > 0 && (str2 = this.b) != null) {
            String str6 = this.c;
            if (str6 != null) {
                str3 = str6;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str3, false, 2, (Object) null)) {
                this.d = iPlayerManagerLJJIJL;
            }
        }
        C144L c144l2 = new C144L(context, new SimPlayerStrategyConfig(AVScene.CONTENT_LIVE_REPLAY, false, false, 0, true, null, false, false, 238, null));
        this.e = c144l2;
        IPlayerManager playerManager = this.d;
        if (this.a) {
            if (playerManager == null) {
                int i = C0YVD.LIZJ;
                playerManager = C0LOC.LIZ.LIZ();
            }
            Intrinsics.checkNotNull(playerManager);
            Intrinsics.checkNotNullParameter(playerManager, "playerManager");
            ECLegacyVideoPlayer eCLegacyVideoPlayer = new ECLegacyVideoPlayer(playerManager);
            c144l2.setPlayer(eCLegacyVideoPlayer);
            C20180513qy c20180513qy = new C20180513qy(c144l2);
            eCLegacyVideoPlayer.LJIIL(c20180513qy, false);
            c144l2.setPlayHost(c20180513qy);
            c144l2.LJI(eCLegacyVideoPlayer);
            C144L c144l3 = this.e;
            if (c144l3 != null) {
                IECVideoView.DefaultImpls.setScaleType$default(c144l3, ScaleType.CENTER_CROP, null, 2, null);
            }
        }
        return c144l2;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onBuffering();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onRenderStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        Integer numValueOf;
        String string;
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            if (mediaError != null) {
                numValueOf = Integer.valueOf(mediaError.errorCode);
                string = Integer.valueOf(mediaError.errorCode).toString();
                if (string == null) {
                }
                iECVideoListener.onError(numValueOf, string);
            }
            numValueOf = null;
            string = "";
            iECVideoListener.onError(numValueOf, string);
        }
    }

    public C144K(boolean z, String str, String str2) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        IECVideoListener iECVideoListener = this.f;
        if (iECVideoListener != null) {
            iECVideoListener.onProgressUpdate((int) j, (int) j2);
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECPlaybackVideoView
    public final void setVideoInfo(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, int i, List<ExplainReplaySubTitle> list, final IECSubTitleListener iECSubTitleListener) {
        ECVideoModel eCVideoModelBuild;
        C144L c144l;
        C144L c144l2;
        String videoId;
        if (this.a) {
            if (explainPlaybackVideoInfo != null && (c144l2 = this.e) != null) {
                Video video = new Video();
                video.setHeight((int) explainPlaybackVideoInfo.getHeight());
                video.setWidth((int) explainPlaybackVideoInfo.getWidth());
                VideoUrlModel videoUrlModel = new VideoUrlModel();
                String awemeId = explainPlaybackVideoInfo.getAwemeId();
                if (awemeId != null && awemeId.length() > 0) {
                    videoId = explainPlaybackVideoInfo.getAwemeId();
                } else {
                    videoId = explainPlaybackVideoInfo.getVideoId();
                }
                videoUrlModel.setSourceId(videoId);
                videoUrlModel.setH265(false);
                videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(explainPlaybackVideoInfo.getPlayUrl()));
                videoUrlModel.setUrlKey(DigestUtils.md5Hex(explainPlaybackVideoInfo.getPlayUrl()));
                videoUrlModel.setUri(explainPlaybackVideoInfo.getPlayUrl());
                video.setRationAndSourceId(explainPlaybackVideoInfo.getPlayUrl());
                video.setPlayAddr(videoUrlModel);
                c144l2.LIZIZ(video);
                return;
            }
            return;
        }
        ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(false, false, 0, 0, 0, false, false, false, null, 509, null);
        if (i > 0) {
            eCPlayerOptions.setInitialStartTimeMs(i);
        }
        IECSubTitleListener iECSubTitleListener2 = new IECSubTitleListener() { // from class: X.13kD
            @Override // com.bytedance.android.shopping.api.playback.IECSubTitleListener
            public final void onSubInfo(String info) {
                Intrinsics.checkNotNullParameter(info, "info");
                IECSubTitleListener iECSubTitleListener3 = iECSubTitleListener;
                if (iECSubTitleListener3 != null) {
                    iECSubTitleListener3.onSubInfo(info);
                }
            }
        };
        if (eCReplayVideo != null) {
            VideoModelConvertor.INSTANCE.getClass();
            eCVideoModelBuild = VideoModelConvertor.LIZIZ(eCReplayVideo, eCPlayerOptions, list, iECSubTitleListener2);
        } else {
            if (explainPlaybackVideoInfo == null) {
                return;
            }
            PlayItemBuilder playItemBuilder = new PlayItemBuilder();
            playItemBuilder.setVideoKey(explainPlaybackVideoInfo.getVideoId());
            playItemBuilder.setKey(explainPlaybackVideoInfo.getVideoId());
            String playUrl = explainPlaybackVideoInfo.getPlayUrl();
            if (playUrl == null) {
                playUrl = "";
            }
            playItemBuilder.addUrl(playUrl);
            ECPlayItem eCPlayItemBuild = playItemBuilder.build();
            if (eCPlayItemBuild == null) {
                return;
            }
            ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
            eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
            eCVideoModelBuilder.setPlayerOptions(eCPlayerOptions);
            eCVideoModelBuilder.setVideoSize((int) explainPlaybackVideoInfo.getHeight(), (int) explainPlaybackVideoInfo.getWidth());
            eCVideoModelBuilder.setVid(explainPlaybackVideoInfo.getVideoId());
            eCVideoModelBuilder.LJII = list;
            eCVideoModelBuilder.LJIIIIZZ = iECSubTitleListener2;
            eCVideoModelBuild = eCVideoModelBuilder.build();
        }
        if (eCVideoModelBuild == null || (c144l = this.e) == null) {
            return;
        }
        c144l.bindVideoModel(eCVideoModelBuild);
    }
}
