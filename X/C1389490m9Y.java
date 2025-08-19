package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389490m9Y {
    public static final boolean LIZ(Aweme aweme) {
        if (aweme != null && !aweme.isAd() && !aweme.isLive()) {
            Set<String> set = C1675600tb1.LIZ;
            if (!C1675600tb1.LIZJ(aweme)) {
                if (Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if (!privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJJIJIL(aweme) && !privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme)) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
