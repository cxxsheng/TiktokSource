package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;

/* renamed from: X.1IqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2399991IqY {
    void I1(FeedTryPreRenderParam feedTryPreRenderParam);

    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    void LJ(int i);

    void LJFF(Fragment fragment);

    void LJI();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIILL();

    void LJIJ();

    void LJIJJ();

    void LLILZLL();

    void onBuffering();

    void onBuffering(String str, boolean z);

    void onCompleteLoaded(String str, boolean z);

    void onDecoderBuffering(boolean z);

    void onManualResolutionChanged(String str, ManualResolution manualResolution, int i);

    void onPausePlay(String str);

    void onPlayCompleted(String str);

    void onPlayCompletedFirstTime(String str);

    void onPlayFailed(String str, MediaError mediaError);

    void onPlayPause(String str);

    void onPlayProgressChange(float f);

    void onPlayProgressChange(String str, long j, long j2);

    void onPlayProgressChange(String str, long j, long j2, boolean z);

    void onPlayRelease(String str);

    void onPlayStop();

    void onPlayStop(String str);

    void onPlaying();

    void onPlaying(String str);

    void onPreRenderSessionMissed(String str);

    void onPreparePlay(String str);

    void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent);

    void onRenderFirstFrameFromResume(String str);

    void onRenderReady(PlayerEvent playerEvent);

    void onResumePlay(String str);

    void onRetryOnError(MediaError mediaError);

    void onSeekEnd(String str, boolean z);

    void onSeekStart(String str, int i, float f);

    void onSpeedChanged(String str, float f);

    void onVideoBitrateChanged(String str, IResolution iResolution, int i);
}
