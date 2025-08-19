package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;

/* renamed from: X.1Axj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2200601Axj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaybackState.values().length];
        try {
            iArr[PlaybackState.PLAYBACK_STATE_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        LIZ = iArr;
    }
}
