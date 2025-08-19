package X;

import com.bytedance.ies.xelement.common.LynxPlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;

/* renamed from: X.1Gri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2349751Gri {
    void onCurrentPlaylistChanged();

    void onCurrentSrcChanged(String str);

    void onError(int i, String str);

    void onLoadStateChanged(LoadingState loadingState);

    void onPlaybackStateChanged(LynxPlaybackState lynxPlaybackState);

    void onPlaybackTimeChanged(int i);

    void onSeekCompleted(int i);
}
