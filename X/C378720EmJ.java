package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.UserCenterLaunchInitializer$initUserCenter$1;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0EmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378720EmJ {
    public static boolean LIZ;
    public static long LIZIZ;

    public static boolean LIZIZ() {
        long jLIZIZ = UserCenterConfigDowngradeSettings.LIZ().LIZIZ();
        long j = LIZIZ;
        if (jLIZIZ > 0) {
            if (j == 0 || SystemClock.elapsedRealtime() - j < jLIZIZ) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZ() {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationLaunchInitializer initUserCenter, fromMain:");
        sb.append(false);
        socialLog.LIZLLL("relation_log", StringBuilderCache.release(sb));
        if (LIZIZ == 0) {
            socialLog.LIZLLL("relation_log", "onLaunch remember");
            LIZIZ = SystemClock.elapsedRealtime();
        }
        if (LIZ) {
            return;
        }
        LIZ = true;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UserCenterLaunchInitializer$initUserCenter$1(null), 2, null);
    }
}
