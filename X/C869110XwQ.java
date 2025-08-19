package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;

/* renamed from: X.0XwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869110XwQ {
    public static final int LIZ(Aweme aweme) {
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        if (aweme == null || !aweme.isMultiImage() || (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) == null) {
            return -1;
        }
        return imageAlbumMusicInfo.endTime;
    }

    public static final int LIZIZ(Aweme aweme) {
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        if (aweme == null || !aweme.isMultiImage() || (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) == null) {
            return -1;
        }
        return imageAlbumMusicInfo.beginTime;
    }
}
