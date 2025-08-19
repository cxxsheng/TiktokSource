package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146590fpm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String originSchema, String flowerSchema, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(flowerSchema, "flowerSchema");
        HashMap map = new HashMap();
        map.put("container", "flower");
        map.put("flower_schema", flowerSchema);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("open_result", str);
        map.put("origin_schema", originSchema);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mayday_offline_ab_monitor_service", map, "com.ss.android.ugc.campaign.utils.MaydayOfflineMonitorHelper", "com.ss.android.ugc.campaign.utils.MaydayOfflineMonitorHelper", "addCommonKey", "(Ljava/util/HashMap;ZLjava/lang/String;)V", "0");
    }
}
