package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Szk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743770Szk {
    public User LIZ;

    public final boolean equals(Object obj) {
        String uid;
        if (!(obj instanceof C743770Szk)) {
            return false;
        }
        User user = ((C743770Szk) obj).LIZ;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = this.LIZ;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        return Intrinsics.areEqual(uid, uid2);
    }
}
