package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.08Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2123308Dk {
    public static final boolean LIZ(Comment comment) {
        String uid;
        User user = comment.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return true;
        }
        return false;
    }
}
