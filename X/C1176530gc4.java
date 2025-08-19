package X;

import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor;

/* renamed from: X.0gc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176530gc4 {
    public static SearchLogIdListenInterceptor LIZ() {
        ISearchBusinessService iSearchBusinessServiceLIZIZ;
        if (ISearchBusinessService.LIZ != null && (iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ()) != null && iSearchBusinessServiceLIZIZ.isCustomCrashInfoOpen()) {
            return SearchLogIdListenInterceptor.c.getValue();
        }
        return null;
    }
}
