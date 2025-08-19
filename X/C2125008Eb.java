package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.08Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125008Eb {
    public static boolean LIZ(Aweme aweme) {
        String authorUid;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        return TextUtils.equals(curUserId, authorUid);
    }
}
