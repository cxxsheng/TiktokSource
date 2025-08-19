package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LHO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LHO {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isColdStart=");
        sb.append(C1270020j2r.LIZ().LIZIZ);
        sb.append(" getLastTimeEnterBackground=");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        sb.append(appMonitor.getLastTimeEnterBackground());
        C535900KtF.LIZ("EventHelper", StringBuilderCache.release(sb));
        if (appMonitor.getLastTimeEnterBackground() == 0) {
            return true;
        }
        return false;
    }

    public static void LJIIJ(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", position);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dysdk_system_share_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "systemSharePanelClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        eventMapBuilderNewBuilder.appendParam("style_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_to_origin_app", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobReturnToOriginApp", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        eventMapBuilderNewBuilder.appendParam("style_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_in_douyin", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobStayInDouyin", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        eventMapBuilderNewBuilder.appendParam("style_id", str2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_error_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobErrorStatus", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_method", str2);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("client_key", str);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_return_to_third", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobOpenPlatformReturnToThird", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LIZLLL(long j, String clientKey, String launchMethod, String sdkVersion, String coldStart) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(coldStart, "coldStart");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("launch_method", launchMethod);
        eventMapBuilderNewBuilder.appendParam("client_key", clientKey);
        eventMapBuilderNewBuilder.appendParam("open_sdk_launch_duration", j);
        eventMapBuilderNewBuilder.appendParam("sdk_version", sdkVersion);
        eventMapBuilderNewBuilder.appendParam("is_cold_start", coldStart);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_sdk_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobOpenPlatformSDKEvent", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJI(String clientKey, String launchMethod, String enterMethod, String sdkVersion, String coldStart, String str, String terminalPage, String videoType, String str2) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(coldStart, "coldStart");
        Intrinsics.checkNotNullParameter(terminalPage, "terminalPage");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("client_key", clientKey);
        eventMapBuilderNewBuilder.appendParam("launch_method", launchMethod);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("sdk_version", sdkVersion);
        eventMapBuilderNewBuilder.appendParam("is_cold_start", coldStart);
        eventMapBuilderNewBuilder.appendParam("IM_choose_type", str);
        eventMapBuilderNewBuilder.appendParam("terminal_page", terminalPage);
        eventMapBuilderNewBuilder.appendParam("video_type", videoType);
        eventMapBuilderNewBuilder.appendParam("video_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_success_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobOpenPlatformSuccessPanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String clientKey, String launchMethod, String enterMethod, String sdkVersion, String coldStart, String str, String clickPosition, String terminalPage, String videoType, String str2) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(coldStart, "coldStart");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(terminalPage, "terminalPage");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("client_key", clientKey);
        eventMapBuilderNewBuilder.appendParam("launch_method", launchMethod);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("sdk_version", sdkVersion);
        eventMapBuilderNewBuilder.appendParam("is_cold_start", coldStart);
        eventMapBuilderNewBuilder.appendParam("IM_choose_type", str);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        eventMapBuilderNewBuilder.appendParam("terminal_page", terminalPage);
        eventMapBuilderNewBuilder.appendParam("video_type", videoType);
        eventMapBuilderNewBuilder.appendParam("video_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_success_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "com.ss.android.ugc.aweme.openplatform.manager.EventHelper", "mobOpenPlatformSuccessPanelClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
