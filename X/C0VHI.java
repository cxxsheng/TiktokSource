package X;

import com.ss.android.ugc.aweme.account.model.ThirdPartyUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHI {
    @JvmStatic
    public static ThirdPartyUserInfo LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String nickname = user.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        String strLIZ = C800420VLh.LIZ(user);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getAvatarThumbUrl(...)");
        return new ThirdPartyUserInfo(nickname, strLIZ);
    }
}
