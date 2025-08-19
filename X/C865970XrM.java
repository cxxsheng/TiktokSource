package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865970XrM {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme, User user) {
        if (CommonAdDataBaseUtils.LJJLL(aweme)) {
            return true;
        }
        if ((!CommonAdDataBaseUtils.LJJJ(aweme) || CommonAdDataBaseUtils.LJJLJ(aweme) || CommonAdDataBaseUtils.LJJLIL(aweme)) && user != null && user.isLive() && !user.isBlock() && !C10W6.LJIIIZ()) {
            return true;
        }
        return false;
    }
}
