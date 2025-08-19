package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817990VwA {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        boolean zIsSecret;
        AwemeStatus status;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LIZ(aweme) || privacyPermissionService.LJIIJJI(aweme) || ((aweme != null && (status = aweme.getStatus()) != null && status.isProhibited()) || C10W6.LJIIIZ())) {
            return true;
        }
        if (aweme != null && aweme.getAuthor() != null) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
            User author = aweme.getAuthor();
            Intrinsics.checkNotNull(author);
            if (iAccountUserServiceUserService.isMe(author.getUid()) && AccountProxyService.userService().getCurUser() != null) {
                zIsSecret = AccountProxyService.userService().getCurUser().isSecret();
            } else {
                User author2 = aweme.getAuthor();
                Intrinsics.checkNotNull(author2);
                zIsSecret = author2.isSecret();
            }
            if (zIsSecret) {
                return true;
            }
            return false;
        }
        return false;
    }
}
