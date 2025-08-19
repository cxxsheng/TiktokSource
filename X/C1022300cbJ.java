package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022300cbJ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_recommend_dislike_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Intrinsics.checkNotNullExpressionValue(Keva.getRepo(StringBuilderCache.release(sb)), "getRepo(...)");
    }

    public static boolean LIZ(String str) {
        C960100ayz c960100ayzLJIIJJI = C2397141Ilx.LIZIZ.LJIIJJI(str);
        if (c960100ayzLJIIJJI != null && c960100ayzLJIIJJI.LIZIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        String aid;
        User author;
        if (!TextUtils.equals(str, "homepage_follow")) {
            return false;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!LIZ(aid) || aweme == null || (author = aweme.getAuthor()) == null || author.getFollowStatus() != 0) {
            return false;
        }
        return true;
    }
}
