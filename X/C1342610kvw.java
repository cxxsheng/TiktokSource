package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342610kvw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService().onEventV3(eventName, (Map<String, String>) map);
    }

    public static void LIZIZ(String str, String str2, String str3, String mobMvType, String str4, boolean z) {
        String str5;
        Intrinsics.checkNotNullParameter(mobMvType, "mobMvType");
        if (z) {
            str5 = "favourite_mv";
        } else {
            str5 = "cancel_favourite_mv";
        }
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("enter_from", str, c940680aTf);
        c942780aX3.LJ("mv_id", str2, c940680aTf);
        c942780aX3.LJ("from_group_id", str3, c940680aTf);
        c942780aX3.LJ("group_id", str3, c940680aTf);
        c942780aX3.LJ("previous_page", str, c940680aTf);
        c942780aX3.LJ("mv_type", mobMvType, c940680aTf);
        c942780aX3.LJ("mv_loki_id", str4, c940680aTf);
        c942780aX3.LJ("mv_detail_type", "single_detail", c940680aTf);
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        LIZ(str5, map);
    }

    public static void LIZJ(boolean z, Integer num, String mvId, String str, String str2, int i, boolean z2) {
        String str3;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        C942780aX3 c942780aX3 = new C942780aX3();
        String str4 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("status", str3, c940680aTf);
        c942780aX3.LJ("mv_id", mvId, c940680aTf);
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        c942780aX3.LJ("operation_type", str4, c940680aTf);
        c942780aX3.LIZ(i, "type");
        if (!z) {
            c942780aX3.LIZJ(num, "error_code");
            c942780aX3.LIZLLL("error_msg", str);
            c942780aX3.LIZLLL("log_id", str2);
        }
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        LIZ("mv_template_collection_error_state", map);
    }

    public static void LJ(String str, Integer num, String str2, long j, long j2, boolean z, String str3, Integer num2) {
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("mv_id", str, c940680aTf);
        c942780aX3.LIZJ(num, "mv_type");
        c942780aX3.LJ("mv_loki_id", str2, c940680aTf);
        c942780aX3.LIZIZ(j, "total_duration");
        c942780aX3.LIZIZ(j2, "video_duration");
        c942780aX3.LIZ(z ? 1 : 0, "success");
        c942780aX3.LIZJ(num2, "error_code");
        c942780aX3.LJ("error_msg", str3, c940680aTf);
        Map<String, String> map = c942780aX3.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        LIZ("tools_template_detail_video_first_frame_performance", map);
    }
}
