package X;

import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799420VHl {
    @JvmStatic
    public static CommonUserInfo LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String nickname = user.getNickname();
        String str = "";
        if (nickname == null) {
            nickname = "";
        }
        String strLIZ = C800420VLh.LIZ(user);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getAvatarThumbUrl(...)");
        String secUid = user.getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        return new CommonUserInfo(nickname, strLIZ, str);
    }
}
