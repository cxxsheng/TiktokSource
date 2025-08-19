package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664540tJB {
    public static boolean LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1660490tCe.LJII(aweme);
    }

    public static boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        Music music = aweme.getMusic();
        if (music != null && music.getDuration() > 0) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(Aweme aweme) {
        int duration;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PhotosService photosService = PhotosService.LIZIZ;
        if (photosService.LJJJ().isSlides(aweme)) {
            List<ImageUrlStruct> listFilterVideoClips = photosService.LJJJ().filterVideoClips(aweme);
            int i = 0;
            if (listFilterVideoClips != null) {
                Iterator<T> it = listFilterVideoClips.iterator();
                i = 0;
                while (it.hasNext()) {
                    Video video = ((ImageUrlStruct) it.next()).video;
                    if (video != null) {
                        duration = video.getDuration();
                    } else {
                        duration = 0;
                    }
                    i += duration;
                }
            }
            if (PhotosService.LIZIZ.LJJJ().filterImageClips(aweme) != null) {
                return i + ((r0.size() * 2700) - 700);
            }
            return i;
        }
        if (aweme.images != null) {
            return (r0.size() * 2700) - 700;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static boolean LJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (z && C21629519e6.LJJJIL(aweme)) {
            return true;
        }
        return false;
    }

    public static int LIZ(Aweme aweme, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJ(aweme, z) && !C1660490tCe.LJII(aweme) && !LIZLLL(aweme)) {
            int i2 = 0;
            if (C21629519e6.LJJJIL(aweme)) {
                ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo != null && imageAlbumMusicInfo.endTime > imageAlbumMusicInfo.beginTime) {
                    if (imageAlbumMusicInfo != null) {
                        i = imageAlbumMusicInfo.endTime;
                        i2 = imageAlbumMusicInfo.beginTime;
                    } else {
                        i = 0;
                    }
                    return i - i2;
                }
                Music music = aweme.getMusic();
                if (music == null) {
                    return 0;
                }
                return music.getDuration() * 1000;
            }
            Video video = aweme.getVideo();
            if (video == null) {
                return 0;
            }
            return video.getDuration();
        }
        return LIZIZ(aweme);
    }
}
