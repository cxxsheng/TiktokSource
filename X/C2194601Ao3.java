package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194601Ao3 {
    public static final void LIZ(NetVideo netVideo, Video video) {
        Intrinsics.checkNotNullParameter(netVideo, "<this>");
        Intrinsics.checkNotNullParameter(video, "video");
        video.setVideoId(netVideo.getVideoId());
        video.setArtists(netVideo.getArtists());
        video.setDescription(netVideo.getDescription());
        video.setDuration(netVideo.getDuration());
        video.setImageUrl(netVideo.getImageUrl());
        video.setCoverUrl(netVideo.getCoverUrl());
        video.setVid(netVideo.getVid());
        video.setStatus(netVideo.getStatus());
        video.setWidth(netVideo.getWidth());
        video.setHeight(netVideo.getHeight());
        video.setTitle(netVideo.getTitle());
        video.setAlbum(netVideo.getAlbum());
        C2188471AeA c2188471AeA = NetMediaType.Companion;
        String type = netVideo.getType();
        c2188471AeA.getClass();
        video.setType(C2188471AeA.LIZ(type));
        video.setCountShared(netVideo.getStats().getCountShared());
        video.setCountComment(netVideo.getStats().getCountComment());
        video.setCountCollected(netVideo.getStats().getCountCollected());
        video.setVideoTags(netVideo.getVideoTags());
        video.setVolumeInfo(netVideo.getVolumeInfo());
        video.setCollected(netVideo.getState().isCollected());
        video.setBackgroundUrl(netVideo.getBackgroundUrl());
        video.setLabelInfo(netVideo.getLabelInfo());
        video.setOriginalMedia(netVideo.getOriginalMedia());
        String sourceQueue = netVideo.getSourceQueue();
        if (sourceQueue != null) {
            video.setSourceQueue(sourceQueue);
        }
    }
}
