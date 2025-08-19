package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M05, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M05 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String buttonValue) {
        Intrinsics.checkNotNullParameter(buttonValue, "buttonValue");
        HashMap map = new HashMap();
        map.put("activity_name", "millionaire");
        map.put("pop_name", "video_redpacket");
        map.put("button_name", buttonValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feedpage_activity_pop_click", map, "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendRedPacketMobHelper", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendRedPacketMobHelper", "mobPopClick", "(Ljava/lang/String;)V", "0");
    }
}
