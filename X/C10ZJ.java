package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZJ {
    public static int LIZ = -1;
    public static boolean LIZIZ = true;
    public static final Keva LIZJ;

    static {
        Keva repo = Keva.getRepo("keva_repo_profile_component");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZJ = repo;
    }

    public static void LIZIZ() {
        if (LIZ == 0 && LIZIZ) {
            LIZJ.storeBoolean("profile_local_close_default_recommend_usercard", true);
        }
        if (LIZ == -1 && LIZIZ) {
            Keva keva = LIZJ;
            int i = keva.getInt("profile_local_default_recommend_usercard_without_interaction_times", 0);
            if (i < 5) {
                keva.storeInt("profile_local_default_recommend_usercard_without_interaction_times", i + 1);
            }
        } else {
            LIZJ.storeInt("profile_local_default_recommend_usercard_without_interaction_times", 0);
        }
        LIZIZ = true;
        LIZ = -1;
    }

    public static boolean LIZ(User user, C19348710g6 c19348710g6) {
        if (c19348710g6 == null || user == null || !AccountProxyService.userService().isLogin() || !user.isDefaultShowRecommendUserCard() || !TextUtils.equals(c19348710g6.LJI, "homepage_hot")) {
            return false;
        }
        Keva keva = LIZJ;
        if (keva.getBoolean("profile_local_close_default_recommend_usercard", false) || keva.getInt("profile_local_default_recommend_usercard_without_interaction_times", 0) >= 5) {
            return false;
        }
        return true;
    }
}
