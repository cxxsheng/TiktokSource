package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.social.relation.storytab.ui.StoryTabBubbleManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Y0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Y0 {
    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story_tab_kv_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static void LIZJ(String str) {
        RelationService.INSTANCE.getLogService().i("story_tab_log", str);
    }

    public static boolean LIZ(ProfileBubbleManager profileBubbleManager) {
        Intrinsics.checkNotNullParameter(profileBubbleManager, "profileBubbleManager");
        if (profileBubbleManager.LIZIZ) {
            LIZJ("show bubble failed, other showing");
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            LIZJ("show bubble failed, not login");
            return false;
        }
        String strLIZJ = StoryTabBubbleManager.LIZIZ.getValue().LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            if (LIZIZ().getInt("show_count_v2", 0) < 1) {
                if (AnonymousClass1164.LIZIZ.LJIILIIL()) {
                    return true;
                }
                LIZJ("show bubble failed, privacy");
                return false;
            }
            LIZJ("show bubble failed, already shown");
            return false;
        }
        LIZJ("show bubble failed, text empty");
        return false;
    }
}
