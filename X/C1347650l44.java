package X;

import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347650l44 {
    public static final C1347650l44 LIZ = new C1347650l44();

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return StringUtils.equal(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId());
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme != null && aweme.isMusicInvalidAndShouldTell() && LIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (C427420Gif.LIZ()) {
            if (aweme != null) {
                if ((aweme.isMusicInvalidAndShouldTell() || aweme.isNoRightAndShouldTell()) && LIZ(aweme)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (aweme != null) {
            if ((aweme.isMusicInvalidAndShouldTell() || aweme.isNoRightAndShouldTell()) && LIZ(aweme) && !C21629519e6.LJJJLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme, String eventType) {
        VideoMuteStruct videoMuteStatus;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null || aweme.getMusic() == null || aweme.isMultiImage() || (videoMuteStatus = aweme.getVideoMuteStatus()) == null || !videoMuteStatus.isMute()) {
            return false;
        }
        if ((aweme.getMusicEditStatus() != 1 && aweme.getMusicEditStatus() != 2) || TextUtils.equals(eventType, "homepage_hot") || TextUtils.equals(eventType, "homepage_follow") || !LIZ(aweme)) {
            return false;
        }
        return true;
    }
}
