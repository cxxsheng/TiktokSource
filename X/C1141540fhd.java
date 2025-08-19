package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0fhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141540fhd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("share_scene", "share_fission_inner_feed");
        eventMapBuilderNewBuilder.appendParam("channel_type", 0);
        eventMapBuilderNewBuilder.appendParam("style", "button");
        eventMapBuilderNewBuilder.appendParam("channel", "wechat");
        eventMapBuilderNewBuilder.appendParam("form", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobSharePanelClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("share_scene", "share_fission_inner_feed");
        eventMapBuilderNewBuilder.appendParam("channel_type", 0);
        eventMapBuilderNewBuilder.appendParam("style", "button");
        eventMapBuilderNewBuilder.appendParam("channel_list", "wechat");
        eventMapBuilderNewBuilder.appendParam("form_list", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobSharePanelShow", "(Ljava/lang/String;)V", "0");
    }
}
