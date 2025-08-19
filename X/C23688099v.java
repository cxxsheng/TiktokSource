package X;

import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;

/* renamed from: X.099v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23688099v {
    public static PlaybackMode LIZ(int i) {
        return PlaybackMode.idToMode$delegate.getValue().get(Integer.valueOf(i));
    }

    public static PlaybackMode LIZIZ(int i) {
        PlaybackMode playbackMode = PlaybackMode.indexToMode$delegate.getValue().get(Integer.valueOf(i));
        if (playbackMode == null) {
            playbackMode = PlaybackMode.AUTO_NEXT;
        }
        return playbackMode;
    }
}
