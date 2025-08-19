package X;

import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackVideoStruct;

/* renamed from: X.0CkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326450CkC {
    public static final PlayInfo LIZ(PlaybackVideoStruct playbackVideoStruct) {
        if (playbackVideoStruct == null) {
            return null;
        }
        return new PlayInfo(playbackVideoStruct.getPlayUrl(), null, playbackVideoStruct.getVideoId(), playbackVideoStruct.getWidth(), playbackVideoStruct.getHeight(), playbackVideoStruct.getDuration(), playbackVideoStruct.getCoverUrl(), true, true, true, false, true, null, false, 0L, null, null);
    }
}
