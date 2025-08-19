package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21575419Oz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, int i2, int i3, String str, String str2) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("previous_page", str2);
        map.put("diff_count", String.valueOf(i));
        map.put("pre_count", String.valueOf(i2));
        map.put("current_count", String.valueOf(i3));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_data_changed", map, "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "monitorPlayletDataChanged", "(Ljava/lang/String;Ljava/lang/String;III)V", "0");
    }

    public static void LIZLLL(long j, String str, String str2, String str3, boolean z) {
        String str4;
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (str3 == null) {
            str3 = "";
        }
        map.put("previous_page", str3);
        if (str2 == null) {
            str2 = "";
        }
        map.put("load_url", str2);
        map.put("load_duration", String.valueOf(j));
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map.put("load_result", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_sky_light_load_result", map, "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "monitorSkyLightLoadResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "0");
    }

    public static void LIZ(String path, String enterFrom, boolean z, Map map, int i, String pullType, long j, String errorCode, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        HashMap map2 = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("status", str);
        map2.put("enter_from", enterFrom);
        map2.put("pull_type", pullType);
        map2.put("duration", String.valueOf(j));
        map2.put("list_size", String.valueOf(i));
        map2.put("error_code", errorCode);
        map2.put("error_msg", errorMsg);
        map2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        if (map != null) {
            map2.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_request_api", map2, "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "monitorApiRequest", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
