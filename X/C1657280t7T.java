package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Lazy;

/* renamed from: X.0t7T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657280t7T {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ImageUrlStruct imageUrlStruct) {
        String uri;
        Integer numValueOf;
        Video video;
        Video video2;
        VideoUrlModel playAddr;
        if (imageUrlStruct == null || (video2 = imageUrlStruct.video) == null || (playAddr = video2.getPlayAddr()) == null || (uri = playAddr.getUri()) == null) {
            uri = "";
        }
        if (TextUtils.isEmpty(uri)) {
            Lazy lazy = PhotosALog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVideoIdFromImageUrlStruct null video-");
            if (imageUrlStruct != null && (video = imageUrlStruct.video) != null) {
                numValueOf = Integer.valueOf(video.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            PhotosALog.LIZJ(6, "slides_clip", StringBuilderCache.release(sb));
        }
        return uri;
    }
}
