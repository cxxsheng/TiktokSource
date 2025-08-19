package X;

import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773820w9R {
    public static final C1775560wCF LIZIZ(User origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new C1775560wCF(origin);
    }

    public static final User LIZ(IMomentUser origin) {
        C1775560wCF c1775560wCF;
        Intrinsics.checkNotNullParameter(origin, "origin");
        if ((origin instanceof C1775560wCF) && (c1775560wCF = (C1775560wCF) origin) != null) {
            User userLIZ = c1775560wCF.LIZ();
            if (userLIZ != null) {
                return userLIZ;
            }
            "actualUser won't be null".toString();
            throw new IllegalArgumentException("actualUser won't be null");
        }
        "only MomentUserImpl is support within AwemeTools".toString();
        throw new IllegalArgumentException("only MomentUserImpl is support within AwemeTools");
    }
}
