package X;

import Y.AObjectS140S0000000_50;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.1FRX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRX {
    public static Keva LIZ;

    static {
        AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(3));
    }

    public static boolean LIZ() {
        Keva repo = LIZ;
        if (repo == null) {
            repo = Keva.getRepo("ab_repo_cold_boot");
            LIZ = repo;
        }
        if (repo.getInt("new_user_first_install", 0) == 0) {
            if (!Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                repo.storeInt("new_user_first_install", 1);
            } else {
                return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(4))).booleanValue();
            }
        }
        return false;
    }
}
