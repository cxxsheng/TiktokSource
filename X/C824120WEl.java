package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824120WEl {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return "inactive";
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return "new";
        }
        return "other";
    }

    public static void LIZIZ(String buttonName, String userType) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Intrinsics.checkNotNullParameter(userType, "userType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_name", buttonName);
        eventMapBuilderNewBuilder.appendParam("user_type", userType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "mobBigRedPacketResultClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
