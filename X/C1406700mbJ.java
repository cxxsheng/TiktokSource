package X;

import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;

/* renamed from: X.0mbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406700mbJ {
    public static final /* synthetic */ int LIZ = 0;

    public static AudioPlayerState LIZ(DPlayerState dPlayerState) {
        if (dPlayerState == null) {
            return null;
        }
        switch (C1683040tn1.LIZ[dPlayerState.ordinal()]) {
            case 1:
                return AudioPlayerState.STATE_ERROR;
            case 2:
                return AudioPlayerState.STATE_IDLE;
            case 3:
                return AudioPlayerState.STATE_PREPARE;
            case 4:
                return AudioPlayerState.STATE_PLAYING;
            case 5:
                return AudioPlayerState.STATE_BUFFERING;
            case 6:
                return AudioPlayerState.STATE_PAUSED;
            case 7:
                return AudioPlayerState.STATE_STOPPED;
            case 8:
                return AudioPlayerState.STATE_COMPLETED;
            case 9:
                return AudioPlayerState.STATE_RELEASED;
            default:
                return AudioPlayerState.STATE_UNKNOWN;
        }
    }
}
