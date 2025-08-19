package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03XP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XP {
    public static int LIZ() {
        Object curUserId;
        IAccountUserService iAccountUserServiceUserService;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL == null || (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scan_commodity_tip_count_");
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("vision_search_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt(strRelease, 0);
    }

    public static void LIZIZ(int i) {
        Object curUserId;
        IAccountUserService iAccountUserServiceUserService;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL == null || (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scan_commodity_tip_count_");
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("vision_search_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(strRelease, i);
    }
}
