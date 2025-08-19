package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407830FsA {
    public static final C202614149p LIZ(Aweme aweme) {
        String str;
        UrlModel avatarMedium;
        boolean z;
        long diggCount;
        int duration;
        UrlModel cover;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String aid = aweme.getAid();
        int awemeType = aweme.getAwemeType();
        Video video = aweme.getVideo();
        String nickname = null;
        if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str = null;
        }
        String desc = aweme.getDesc();
        User author = aweme.getAuthor();
        if (author != null) {
            avatarMedium = author.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            nickname = author2.getNickname();
        }
        if (aweme.getUserDigg() != 0) {
            z = true;
        } else {
            z = false;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            duration = video2.getDuration();
        } else {
            duration = 0;
        }
        return new C202614149p(aid, awemeType, str, desc, avatarMedium, nickname, z, diggCount, duration, aweme.getAuthorUid());
    }
}
