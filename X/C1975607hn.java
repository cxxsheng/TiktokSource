package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1975607hn {
    public static final C1975607hn LIZ = new C1975607hn();

    public static boolean LIZ(Aweme aweme) {
        User author;
        if (aweme != null && (author = aweme.getAuthor()) != null && author.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        User author;
        if (!PrivacyPermissionService.LIZIZ.LJIIJJI(aweme) || ((aweme != null && (author = aweme.getAuthor()) != null && author.getFollowStatus() == 2) || C21629519e6.LJJJJLL(aweme))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme != null && aweme.getAuthor() != null) {
            if (C10W6.LJJ(aweme.getAuthorUid())) {
                return AccountProxyService.userService().getCurUser().isSecret();
            }
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            return author.isSecret();
        }
        return false;
    }
}
