package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;

/* renamed from: X.0bH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971270bH0 {
    public static final C971210bGu LIZ(User user) {
        C971210bGu c971210bGu = new C971210bGu();
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        c971210bGu.LIZ = uid;
        user.getSecUid();
        c971210bGu.LIZIZ = UserNameUtils.LIZIZ(user, "");
        return c971210bGu;
    }
}
