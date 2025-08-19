package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.profile.model.CommerceUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20834716Yc {
    public static boolean LIZ;
    public static final String LIZIZ;

    static {
        String cache = SharePrefCache.inst().getStarAtlasOrderWebUrl().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        LIZIZ = cache;
    }

    public static boolean LIZ() {
        CommerceUserInfo commerceUserInfo;
        User curUser = AccountProxyService.userService().getCurUser();
        if ((curUser == null || (commerceUserInfo = curUser.getCommerceUserInfo()) == null || commerceUserInfo.getStarAtlas() != 1) && (AccountProxyService.userService().getCurUser() == null || !AccountProxyService.userService().getCurUser().isWithStarAtlasEntry())) {
            return true;
        }
        return false;
    }
}
