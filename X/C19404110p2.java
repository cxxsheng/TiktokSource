package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.10p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19404110p2 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_homepage_bottomtoast_toasttype_user_group_limit");
        sb.append(curUserId);
        sb.append(i);
        return repo.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZIZ(int i) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_homepage_bottomtoast_toasttype_user_type_limit");
        sb.append(curUserId);
        sb.append(i);
        return repo.getInt(StringBuilderCache.release(sb), 0);
    }

    public static void LIZLLL(int i) {
        int iLIZ = LIZ(i);
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_homepage_bottomtoast_toasttype_user_group_limit");
        sb.append(curUserId);
        sb.append(i);
        repo.storeInt(StringBuilderCache.release(sb), iLIZ + 1);
    }

    public static void LJ(int i) {
        int iLIZIZ = LIZIZ(i);
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_homepage_bottomtoast_toasttype_user_type_limit");
        sb.append(curUserId);
        sb.append(i);
        repo.storeInt(StringBuilderCache.release(sb), iLIZIZ + 1);
    }

    public static void LIZJ(int i, long j) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_homepage_bottomtoast_toasttype_user_group_last_close_time");
        sb.append(curUserId);
        sb.append(i);
        repo.storeLong(StringBuilderCache.release(sb), j);
    }
}
