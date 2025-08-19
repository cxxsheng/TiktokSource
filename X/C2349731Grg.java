package X;

import com.bytedance.ies.xelement.common.LoopMode;
import com.bytedance.ies.xelement.common.PlayerType;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;

/* renamed from: X.1Grg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2349731Grg {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[LoopMode.values().length];
        iArr[LoopMode.SINGLE.ordinal()] = 1;
        iArr[LoopMode.ORDER.ordinal()] = 2;
        iArr[LoopMode.LIST.ordinal()] = 3;
        LIZ = iArr;
        int[] iArr2 = new int[PlayerType.values().length];
        iArr2[PlayerType.LIGHT.ordinal()] = 1;
        iArr2[PlayerType.SHORT.ordinal()] = 2;
        LIZIZ = iArr2;
        int[] iArr3 = new int[PlaybackState.values().length];
        iArr3[PlaybackState.PLAYBACK_STATE_START.ordinal()] = 1;
        iArr3[PlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 2;
        iArr3[PlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        iArr3[PlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 4;
        iArr3[PlaybackState.PLAYBACK_STATE_ERROR.ordinal()] = 5;
        LIZJ = iArr3;
    }
}
