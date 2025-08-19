package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255200iex {
    public static final C1255200iex LIZ = new C1255200iex();
    public static final IRouteMonitorApi LIZIZ = RouteMonitor.LJJJJLL();

    public static void LIZ(Activity activity, String stageDescribe) {
        Intrinsics.checkNotNullParameter(stageDescribe, "stageDescribe");
        if (activity != null) {
            IRouteMonitorApi iRouteMonitorApi = LIZIZ;
            if (iRouteMonitorApi.LJJJJLI(activity)) {
                iRouteMonitorApi.LJIIL(activity, stageDescribe, null);
            }
        }
    }

    public static void LIZIZ(Activity activity, int i, String businessErrorMsg) {
        Intrinsics.checkNotNullParameter(businessErrorMsg, "businessErrorMsg");
        if (activity != null) {
            IRouteMonitorApi iRouteMonitorApi = LIZIZ;
            if (iRouteMonitorApi.LJJJJLI(activity)) {
                iRouteMonitorApi.LJJJJ(activity, i, businessErrorMsg);
            }
        }
    }
}
