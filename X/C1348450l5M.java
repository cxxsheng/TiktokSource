package X;

import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348450l5M {
    public static final C1348450l5M LIZ = new C1348450l5M();

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getAuthor() != null) {
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.isGovMediaVip()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        List<String> urlList;
        IAvOutsideSettingService iAvOutsideSettingService = AvOutsideServiceImpl.LIZ().settingsService();
        Boolean boolValueOf = null;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().enableReact() && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            if (video.getVideoLength() > 0) {
                Intrinsics.checkNotNull(aweme.getVideo());
                if (r0.getVideoLength() <= iAvOutsideSettingService.maxDuetVideoTime() && aweme.canReactVideoType() && !aweme.isVr() && aweme.getReactSetting() != 2) {
                    if (aweme.getReactSetting() != 1 || C21629519e6.LJJJJLL(aweme)) {
                        if (aweme.getMusic() != null) {
                            Music music = aweme.getMusic();
                            Intrinsics.checkNotNull(music);
                            if (music.getMusicStatus() == 0) {
                                return false;
                            }
                        }
                        if (aweme.getMusic() == null) {
                            return false;
                        }
                        Music music2 = aweme.getMusic();
                        Intrinsics.checkNotNull(music2);
                        if (music2.getPlayUrl() == null) {
                            return false;
                        }
                        Music music3 = aweme.getMusic();
                        Intrinsics.checkNotNull(music3);
                        UrlModel playUrl = music3.getPlayUrl();
                        if (playUrl == null || playUrl.getUrlList() == null) {
                            return false;
                        }
                        Music music4 = aweme.getMusic();
                        Intrinsics.checkNotNull(music4);
                        UrlModel playUrl2 = music4.getPlayUrl();
                        if (playUrl2 != null && (urlList = playUrl2.getUrlList()) != null) {
                            boolValueOf = Boolean.valueOf(urlList.isEmpty());
                        }
                        if (C0G0D.LIZLLL(boolValueOf) || aweme.isWithPromotionalMusic()) {
                            return false;
                        }
                        LIZ.getClass();
                        if (LIZIZ(aweme) || aweme.getAuthor() == null) {
                            return false;
                        }
                        User author = aweme.getAuthor();
                        Intrinsics.checkNotNull(author);
                        if (author.isGovMediaVip() || aweme.getStatus() == null) {
                            return false;
                        }
                        AwemeStatus status = aweme.getStatus();
                        Intrinsics.checkNotNull(status);
                        if (status.getExcludeStatus() <= 0) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
