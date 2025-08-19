package X;

import com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetKeva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115980f2P {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String iconType) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("icon_type", iconType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_remove", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "mobIconRemove", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String enterFrom, String actionType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("total_num", CameraAppWidgetKeva.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inapp_banner_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "mobInappBannerShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String enterFrom, String bannerType) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (Intrinsics.areEqual(bannerType, "camera")) {
            iLIZ = CameraAppWidgetKeva.LIZ();
        } else {
            iLIZ = CameraAppWidgetKeva.LIZJ().getInt("camera_widget_effect_path_show_count", 0);
        }
        eventMapBuilderNewBuilder.appendParam("total_num", iLIZ);
        eventMapBuilderNewBuilder.appendParam("banner_type", bannerType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("system_banner_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "com.bytedance.android.ug.expore.widget.tool.CameraAppWidgetMobUtils", "mobSystemBannerShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
