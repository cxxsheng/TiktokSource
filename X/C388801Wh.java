package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.security.SecureRandom;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388801Wh {
    @JvmStatic
    public static final boolean LIZ() {
        boolean z = false;
        if (C2201991Azy.LIZIZ().LIZ("cold_start_times", 0) <= 1) {
            z = true;
        }
        Boolean boolIsFirstInstallAndFirstLaunch = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch();
        if (Intrinsics.areEqual(Boolean.valueOf(z), boolIsFirstInstallAndFirstLaunch)) {
            return z;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        List<Integer> list = C388601Wf.LIZ;
        int iNextInt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("report_fix_feed_pull_type_client_5", -1);
        if (iNextInt <= -1) {
            iNextInt = new SecureRandom().nextInt(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt("report_fix_feed_pull_type_client_5", iNextInt);
        }
        if (iNextInt != 2 && iNextInt != 3) {
            return z;
        }
        Intrinsics.checkNotNull(boolIsFirstInstallAndFirstLaunch);
        return boolIsFirstInstallAndFirstLaunch.booleanValue();
    }
}
