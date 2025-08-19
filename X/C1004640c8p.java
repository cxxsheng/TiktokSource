package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponVersionFlagAB;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004640c8p {
    public static void LIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z) {
        EventMapBuilder eventMapBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilder);
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (nearbyGeneralBubbleStruct != null) {
            eventMapBuilder.appendParam("bubble_id", nearbyGeneralBubbleStruct.getBubbleId());
            eventMapBuilder.appendParam("type", nearbyGeneralBubbleStruct.getType());
            eventMapBuilder.appendParam("style", nearbyGeneralBubbleStruct.getStyle());
            eventMapBuilder.appendParam("bubble_action", nearbyGeneralBubbleStruct.getBubbleAction());
            eventMapBuilder.appendParam(Scene.SCENE_SERVICE, nearbyGeneralBubbleStruct.getScene());
            eventMapBuilder.appendParam("bubble_text", nearbyGeneralBubbleStruct.getBubbleText());
            eventMapBuilder.appendParam("page_type", nearbyGeneralBubbleStruct.getPageType());
            eventMapBuilder.appendParam("has_groupon_tab", C2401111IsM.LIZIZ.z7() ? 1 : 0);
            eventMapBuilder.appendParam("aweme_homepage_reach_key_version_flag", MsgReachGrouponVersionFlagAB.LIZ());
        }
        eventMapBuilder.appendParam("result", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("receive_general_bubble_downstream", mapBuilder);
    }
}
