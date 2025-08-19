package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045810dDE {
    public static final C1046600dEV LIZ(Aweme aweme) {
        String str;
        String str2;
        String str3 = null;
        if (aweme != null) {
            str = aweme.commentCommonData;
        } else {
            str = null;
        }
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null) {
            str2 = userLIZJ.commentServerUserData;
        } else {
            str2 = null;
        }
        if (aweme != null) {
            str3 = aweme.commentServerCommentData;
        }
        return new C1046600dEV(str, str2, str3);
    }
}
