package X;

import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618960s7f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", actionType);
        linkedHashMap.put("page_from", "inner_push");
        MiddlewareLiveLogger.inst().sendLog("livesdk_experienceopt_topspeed_mode_guide", linkedHashMap, C274780Aj3.class, Room.class);
    }

    public static void LIZIZ(String clickArea, String clickType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("capability_status", TopSpeedModeUtils.LIZJ());
        linkedHashMap.put("click_area", clickArea);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("after_status", str);
        linkedHashMap.put("click_type", clickType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_experienceopt_page_click", linkedHashMap, C274780Aj3.class, Room.class);
    }
}
