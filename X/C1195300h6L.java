package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195300h6L {
    public final Object LIZ;

    public C1195300h6L() {
        IAccountUserService iAccountUserServiceUserService;
        Object curUserId;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        this.LIZ = (iAccountServiceLIZLLL == null || (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) ? 0 : curUserId;
    }

    public final C1195310h6M LIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ecom_visual_search_bubble_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_bubble_model_");
        sb.append(this.LIZ);
        try {
            C1195310h6M c1195310h6M = (C1195310h6M) GsonUtil.fromJson(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString(StringBuilderCache.release(sb), ""), C1195310h6M.class);
            if (c1195310h6M == null) {
                return new C1195310h6M();
            }
            return c1195310h6M;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.eco.bub.sea387", "gbubmod", "java/lang/Exception", ProfileManager.VERSION);
            return new C1195310h6M();
        }
    }
}
