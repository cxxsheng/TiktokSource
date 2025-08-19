package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;

/* renamed from: X.0rG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585750rG6 {
    public static final boolean LIZ(IBaseUser iBaseUser) {
        String idString;
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        return companion.isValidUid(idString);
    }
}
