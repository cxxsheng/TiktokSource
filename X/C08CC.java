package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.08CC, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CC {
    public static final Keva LIZ = Keva.getRepo("user_secret");
    public static final String LIZIZ = "can_show";

    public static String LIZ() {
        String uid;
        String str = LIZIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }
}
