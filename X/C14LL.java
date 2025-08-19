package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14LL, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14LL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String controlType) {
        Intrinsics.checkNotNullParameter(controlType, "controlType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("control_type", controlType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_mfr_client_control_center_shortcut_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.tile.TileEventHelper", "com.bytedance.android.ug.legacy.tile.TileEventHelper", "onShortcutClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String controlType) {
        Intrinsics.checkNotNullParameter(controlType, "controlType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("control_type", controlType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_mfr_client_control_center_shortcut_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.tile.TileEventHelper", "com.bytedance.android.ug.legacy.tile.TileEventHelper", "onShortcutShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String controlType, String clickTarget) {
        Intrinsics.checkNotNullParameter(controlType, "controlType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String lowerCase = controlType.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("control_type", lowerCase);
        eventMapBuilderNewBuilder.appendParam("click_target", clickTarget);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_mfr_client_control_add_guide_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.tile.TileEventHelper", "com.bytedance.android.ug.legacy.tile.TileEventHelper", "onAddGuideClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String controlType, String failReason, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(controlType, "controlType");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String lowerCase = controlType.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("control_type", lowerCase);
        if (z) {
            str = "show";
        } else {
            str = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("fail_reason", failReason);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_mfr_client_control_add_guide_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.tile.TileEventHelper", "com.bytedance.android.ug.legacy.tile.TileEventHelper", "onAddGuideShow", "(Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
