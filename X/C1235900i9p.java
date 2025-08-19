package X;

import com.bytedance.squirtle.security.logbook.log.RouterRelatedLog;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0i9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235900i9p {
    public static final RouterRelatedLog.TrafficType LIZ(RouteLogType routeLogType) {
        int i = C1235890i9o.LIZ[routeLogType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return RouterRelatedLog.TrafficType.Empty;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return RouterRelatedLog.TrafficType.Web;
                }
                return RouterRelatedLog.TrafficType.External;
            }
            return RouterRelatedLog.TrafficType.Internal;
        }
        return RouterRelatedLog.TrafficType.Internal;
    }

    public static final String LIZIZ(RouteLogType routeLogType) {
        int i = C1235890i9o.LIZIZ[routeLogType.ordinal()];
        if (i == 1 || i == 2) {
            return "Internal";
        }
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    return "";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "Hybrid";
        }
        return "External";
    }
}
