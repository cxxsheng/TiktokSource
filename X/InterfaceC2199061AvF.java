package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;

/* renamed from: X.1AvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2199061AvF {
    void onBufferingUpdate(float f);

    void onCompletion();

    void onError(C2195581Apd c2195581Apd);

    void onLoadStateChanged(LoadingState loadingState);

    void onPlayableChanged(C2194581Ao1 c2194581Ao1);

    void onPlaybackStateChanged(PlaybackState playbackState);

    void onPlaybackTimeChanged(long j);

    void onPlaybackTimeChangedFast(long j);

    void onPlayerInfoSet(IPlayable iPlayable);

    void onPrepare();

    void onPrepared();

    void onRenderStart();

    void onSeekStateChanged(SeekState seekState);

    void onVideoSizeChanged(int i, int i2);
}
