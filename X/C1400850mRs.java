package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400850mRs {
    public static void LIZ(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) params, "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentTechMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentTechMonitor", "monitorTechEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
