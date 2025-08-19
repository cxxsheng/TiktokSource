package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1086, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1086 {
    @JvmStatic
    public static String LIZIZ(User user) {
        AvatarDecoration avatarDecorationLIZJ;
        String str;
        if (user == null || (avatarDecorationLIZJ = LIZJ(user)) == null || (str = avatarDecorationLIZJ.configId) == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static Long LIZ(User user) {
        AvatarDecoration avatarDecorationLIZJ;
        if (user != null && (avatarDecorationLIZJ = LIZJ(user)) != null) {
            return Long.valueOf(avatarDecorationLIZJ.getId());
        }
        return null;
    }

    public static AvatarDecoration LIZJ(User user) {
        String uid;
        Intrinsics.checkNotNullParameter(user, "<this>");
        User curUser = AccountProxyService.get().userService().getCurUser();
        String uid2 = user.getUid();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid2, uid) && (user = curUser) == null) {
            return null;
        }
        return user.getAvatarDecoration();
    }

    @JvmStatic
    public static boolean LIZLLL(User user) {
        AvatarDecoration avatarDecorationLIZJ;
        String name;
        UrlModel sourceUrl;
        List<String> urlList;
        if (user != null && (avatarDecorationLIZJ = LIZJ(user)) != null && (name = avatarDecorationLIZJ.getName()) != null && name.length() != 0 && avatarDecorationLIZJ != null && (sourceUrl = avatarDecorationLIZJ.getSourceUrl()) != null && (urlList = sourceUrl.getUrlList()) != null && (!urlList.isEmpty())) {
            return true;
        }
        return false;
    }
}
