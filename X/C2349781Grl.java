package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;

/* renamed from: X.1Grl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349781Grl {
    public static PlaybackState LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return PlaybackState.PLAYBACK_STATE_STOPPED;
                    }
                    return PlaybackState.PLAYBACK_STATE_ERROR;
                }
                return PlaybackState.PLAYBACK_STATE_PAUSED;
            }
            return PlaybackState.PLAYBACK_STATE_PLAYING;
        }
        return PlaybackState.PLAYBACK_STATE_STOPPED;
    }
}
