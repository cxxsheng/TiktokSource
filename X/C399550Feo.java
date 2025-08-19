package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Feo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399550Feo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme forwardItem = aweme.getForwardItem();
        if (forwardItem != null) {
            if (forwardItem.getVideo() != null) {
                Video video = forwardItem.getVideo();
                Intrinsics.checkNotNull(video);
                if (video.getPlayAddr() == null && aweme.getVideo() != null) {
                    Video video2 = aweme.getVideo();
                    Intrinsics.checkNotNull(video2);
                    if (video2.getPlayAddr() != null) {
                        Video video3 = forwardItem.getVideo();
                        Intrinsics.checkNotNull(video3);
                        Video video4 = aweme.getVideo();
                        Intrinsics.checkNotNull(video4);
                        video3.setPlayAddr(video4.getPlayAddr());
                    }
                }
            }
            if (forwardItem.getAuthor() == null) {
                User user = new User();
                user.setNickname("null");
                forwardItem.setAuthor(user);
            }
            aweme.setVideo(forwardItem.getVideo());
            aweme.setImageInfos(forwardItem.getImageInfos());
            aweme.setMusic(forwardItem.getMusic());
            aweme.setStickerIDs(forwardItem.getStickerIDs());
            aweme.setAwemeControl(forwardItem.getAwemeControl());
            aweme.setVideoControl(forwardItem.getVideoControl());
            aweme.setMicroAppInfo(forwardItem.getMicroAppInfo());
            aweme.setUploadMiscInfoStructStr(forwardItem.getUploadMiscInfoStructStr());
            aweme.setAnchorInfo(forwardItem.getAnchorInfo());
            aweme.setAnchorType(forwardItem.getAnchorType());
            aweme.setAnchors(forwardItem.getAnchors());
            if (aweme.getStatus() != null && forwardItem.getStatus() != null) {
                AwemeStatus status = aweme.getStatus();
                Intrinsics.checkNotNull(status);
                AwemeStatus status2 = forwardItem.getStatus();
                Intrinsics.checkNotNull(status2);
                status.setDownloadStatus(status2.getDownloadStatus());
            }
            aweme.setHasSyncForwardAweme(true);
            AwemeService.LJIJI().LLIIIZ(forwardItem);
        }
    }
}
