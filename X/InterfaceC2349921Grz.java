package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;

/* renamed from: X.1Grz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2349921Grz {
    void LJ(ErrorCode errorCode);

    void LJIIJJI(PlaybackState playbackState);

    void LJIIL(SeekState seekState);

    void LJIILIIL(C2349611GrU c2349611GrU);

    void onCompletion();

    void onLoadStateChanged(LoadingState loadingState);

    void onPlaybackTimeChanged(long j);

    void onPlaybackTimeChangedFast(long j);

    void onPrepare();

    void onPrepared();
}
