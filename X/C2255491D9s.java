package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255491D9s {
    public static String LIZ(Aweme aweme) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJL(aweme)) {
            return "friends_limited";
        }
        if (privacyPermissionService.LJJIJL(aweme)) {
            C2255511D9u c2255511D9u = C2255511D9u.LIZIZ;
            AwemeStatus status = aweme.getStatus();
            if (status != null) {
                numValueOf = Integer.valueOf(status.getPrivateStatus());
            } else {
                numValueOf = null;
            }
            if (c2255511D9u.LIZ(numValueOf)) {
                return "mutual_close_friends";
            }
            return "one_way_close_friends";
        }
        if (privacyPermissionService.LJII(aweme)) {
            return "part";
        }
        if (privacyPermissionService.LJJJJLI(aweme)) {
            return "exclude";
        }
        if (privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJJL(aweme)) {
            return "friend";
        }
        if (privacyPermissionService.LJJIJIL(aweme)) {
            return "m_friend";
        }
        if (privacyPermissionService.LJJIJIIJIL(aweme)) {
            return "mate";
        }
        if (privacyPermissionService.LJIJI(aweme)) {
            return "mate_limited";
        }
        if (privacyPermissionService.LIZ(aweme)) {
            return "private";
        }
        if (privacyPermissionService.LJFF(aweme)) {
            return "public";
        }
        return "none";
    }
}
