package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;

/* renamed from: X.1Axi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2200591Axi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaybackState.values().length];
        iArr[PlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 1;
        iArr[PlaybackState.PLAYBACK_STATE_START.ordinal()] = 2;
        iArr[PlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        iArr[PlaybackState.PLAYBACK_STATE_ERROR.ordinal()] = 4;
        iArr[PlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 5;
        LIZ = iArr;
    }
}
