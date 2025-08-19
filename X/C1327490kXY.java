package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowCoefficient;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowIgnoreTimes;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowInterval;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327490kXY {
    public static final C1327490kXY LIZ = new C1327490kXY();

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_guide_fill_flow_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZIZ() {
        LIZ().storeInt("impression_times", LIZ().getInt("impression_times", 0) + 1);
        LIZ().storeLong("last_show_timestamp", System.currentTimeMillis());
    }

    public static void LIZJ() {
        LIZ().storeInt("IGNORE_TIMES", LIZ().getInt("IGNORE_TIMES", 0) + 1);
        if (LIZ().getInt("IGNORE_TIMES", 0) >= ((Number) ProfileGuideFillFlowIgnoreTimes.LIZ.getValue()).intValue()) {
            LIZ().storeLong("DYNAMIC_INTERVAL", (long) (LIZ().getLong("DYNAMIC_INTERVAL", ((Number) ProfileGuideFillFlowInterval.LIZ.getValue()).intValue()) * ((Number) ProfileGuideFillFlowCoefficient.LIZ.getValue()).floatValue()));
            LIZ().storeBoolean("is_z_interval", true);
            LIZ().storeInt("IGNORE_TIMES", 0);
        }
    }
}
