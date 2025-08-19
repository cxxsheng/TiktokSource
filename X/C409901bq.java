package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HpTrackBlackList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C409901bq {
    public static void LIZ(String str, Map map) {
        Map map2 = (Map) HpTrackBlackList.LIZ.getValue();
        boolean z = false;
        if (map2 == null || !Intrinsics.areEqual(map2.get(str), Boolean.TRUE)) {
            z = true;
        }
        if (!z) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) map, "com.ss.android.ugc.aweme.activitytab.monitor.HomePageActivityMonitorCore", "com.ss.android.ugc.aweme.activitytab.monitor.HomePageActivityMonitorCore", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
