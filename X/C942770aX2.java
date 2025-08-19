package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942770aX2 {
    public static final /* synthetic */ int LIZ = 0;

    public static C942780aX3 LIZ(String str, Integer num, String str2, boolean z) {
        String str3;
        C942780aX3 c942780aX3 = new C942780aX3();
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c942780aX3.LJ("status", str3, InterfaceC940690aTg.LIZ);
        if (!z) {
            c942780aX3.LIZJ(num, "error_code");
            c942780aX3.LIZLLL("error_msg", str);
            c942780aX3.LIZLLL("log_id", str2);
        }
        Intrinsics.checkNotNull(c942780aX3);
        return c942780aX3;
    }

    public static void LIZLLL(String str, String str2, boolean z, Integer num, String str3) {
        C942780aX3 c942780aX3LIZ = LIZ(str2, num, str3, z);
        c942780aX3LIZ.LJ("mv_id", str, InterfaceC940690aTg.LIZ);
        Map<String, String> map = c942780aX3LIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mv_media_template_detail_error_state", map, "com.ss.android.ugc.aweme.movie.imuse.ImuseMonitor", "com.ss.android.ugc.aweme.movie.imuse.ImuseMonitor", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZIZ(boolean z, String str, boolean z2, Integer num, String str2, String str3) {
        String str4;
        C942780aX3 c942780aX3LIZ = LIZ(str2, num, str3, z);
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3LIZ.LJ("mv_id", str, c940680aTf);
        if (z2) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c942780aX3LIZ.LJ("operation_type", str4, c940680aTf);
        Map<String, String> map = c942780aX3LIZ.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mv_media_template_collect_error_state", map, "com.ss.android.ugc.aweme.movie.imuse.ImuseMonitor", "com.ss.android.ugc.aweme.movie.imuse.ImuseMonitor", "mob", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
