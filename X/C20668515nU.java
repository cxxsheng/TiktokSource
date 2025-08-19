package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;

/* renamed from: X.15nU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20668515nU {
    public static SocialShareExt LIZ(User user, String str) {
        String uid;
        SocialShareExt socialShareExt = new SocialShareExt();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            str = C785020Uk5.LIZ("");
        }
        socialShareExt.setShareId(str);
        if (user != null && (uid = user.getUid()) != null) {
            str2 = uid;
        }
        socialShareExt.setAuthorId(str2);
        socialShareExt.setShareUserId(AccountProxyService.userService().getCurUserId());
        socialShareExt.setShareTimeString(String.valueOf(System.currentTimeMillis() / 1000));
        return socialShareExt;
    }
}
