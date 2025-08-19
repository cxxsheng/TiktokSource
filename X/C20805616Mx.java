package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20805616Mx {
    @JvmStatic
    public static boolean LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        CrashlyticsWrapper.log(4, "IMPublishNoticeProxyImpl", "isInMainActivityBottomTab");
        if (currentActivity instanceof IMainActivity) {
            MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
            if (!mainActivityTabServiceLJI.LJFF(currentActivity)) {
                C1BQH c1bqhLIZ = C0M1D.LIZ((FragmentActivity) currentActivity);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("curTabName = ");
                sb.append(c1bqhLIZ.sc());
                sb.append(" isUnderMallTab = ");
                sb.append(mainActivityTabServiceLJI.LJ(currentActivity));
                CrashlyticsWrapper.log(4, "IMPublishNoticeProxyImpl", StringBuilderCache.release(sb));
                if (mainActivityTabServiceLJI.LIZLLL(currentActivity) || mainActivityTabServiceLJI.LIZIZ(currentActivity) || mainActivityTabServiceLJI.LLIIL(currentActivity) || mainActivityTabServiceLJI.U(currentActivity) || mainActivityTabServiceLJI.b0(currentActivity) || mainActivityTabServiceLJI.LJ(currentActivity) || Intrinsics.areEqual(c1bqhLIZ.sc(), "USER")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
