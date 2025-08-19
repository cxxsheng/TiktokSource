package X;

import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchUseSyncFlush;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeAsyncPending;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893660Yuv {
    public static C893570Yum LIZ(String businessName, ThreadStrategyForRendering defaultThreadStrategy) {
        boolean enable;
        SearchOptimizeAsyncPending asyncPendingConfig;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(defaultThreadStrategy, "defaultThreadStrategy");
        boolean zLIZ = SearchUseSyncFlush.LIZ(businessName);
        ISearchDynamicHost.LIZ.getClass();
        int iLIZ = C893980YvR.LIZ().LIZ(businessName);
        SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ(businessName);
        if (searchOptimizeConfigLIZ != null && (asyncPendingConfig = searchOptimizeConfigLIZ.getAsyncPendingConfig()) != null) {
            enable = asyncPendingConfig.getEnable();
        } else {
            enable = false;
        }
        return new C893570Yum(zLIZ, false, false, iLIZ, false, defaultThreadStrategy, false, false, false, false, enable, false, 251641339);
    }
}
