package X;

import com.bytedance.ies.xelement.common.LynxPlaybackState;

/* renamed from: X.1AzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2201721AzX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LynxPlaybackState.values().length];
        iArr[LynxPlaybackState.PLAYBACK_STATE_START.ordinal()] = 1;
        iArr[LynxPlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 2;
        iArr[LynxPlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        iArr[LynxPlaybackState.PLAYBACK_STATE_ERROR.ordinal()] = 4;
        iArr[LynxPlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 5;
        iArr[LynxPlaybackState.PLAYBACK_STATE_ENDED.ordinal()] = 6;
        LIZ = iArr;
    }
}
