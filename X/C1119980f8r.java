package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Calendar;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119980f8r {
    public static final C1119980f8r LIZ = new C1119980f8r();

    public final void onWidgetDownloadImageEvent() {
        Map<String, String> mapBuilder = EventMapBuilder.newBuilder().builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_download_image", mapBuilder);
    }

    public final void onWidgetRefreshEvent() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hour", Calendar.getInstance().get(11));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_refresh", mapBuilder);
    }

    public final void onWidgetRefreshSuccessEvent(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_empty", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_refresh_success", mapBuilder);
    }

    public final void onWidgetDownloadImageFailEvent(Throwable th) {
        String message;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        eventMapBuilderNewBuilder.appendParam("error", message);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_download_image_fail", mapBuilder);
    }

    public final void onWidgetInstalledEvent(Context context) {
        if (context == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("had_installed", C1119820f8b.LIZ.LIZ(context) ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_installed", mapBuilder);
    }

    public final void onWidgetRefreshFailEvent(Exception exc) {
        String message;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (exc == null || (message = exc.getMessage()) == null) {
            message = "";
        }
        eventMapBuilderNewBuilder.appendParam("error", message);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        onEvent("close_friends_widget_refresh_fail", mapBuilder);
    }

    public final void onEvent(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.closefriends.widget.utils.WidgetMonitor", "com.ss.android.ugc.aweme.closefriends.widget.utils.WidgetMonitor", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
