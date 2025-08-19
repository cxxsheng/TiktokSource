package X;

import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117710f5C {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZLLL(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_remove", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetRemove", "(JLjava/lang/String;)V", "0");
    }

    public static void LJ(String bubbleStyle) {
        Intrinsics.checkNotNullParameter(bubbleStyle, "bubbleStyle");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bubble_style", bubbleStyle);
        eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String addType, String status) {
        Intrinsics.checkNotNullParameter(addType, "addType");
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("add_type", addType);
        eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
        eventMapBuilderNewBuilder.appendParam("status", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_add", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetAdd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String clickArea, String bubbleStyle) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(bubbleStyle, "bubbleStyle");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea);
        eventMapBuilderNewBuilder.appendParam("bubble_style", bubbleStyle);
        eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String currentStep, String clickArea) {
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (LIZ <= 0) {
            LIZ = SystemClock.elapsedRealtime();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("stay_duration", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("current_step", currentStep);
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea);
        eventMapBuilderNewBuilder.appendParam("enter_from", "task_page_widget");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_guide_dialog_dismiss", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetGuideDialogDismiss", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String dataFrom, int i, String enterFrom, String errorMsg, long j, long j2, int i2) {
        if ((i2 & 8) != 0) {
            errorMsg = "";
        }
        long j3 = 0;
        if ((i2 & 16) != 0) {
            j = 0;
        }
        if ((i2 & 32) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        long jCurrentTimeMillis = (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000;
        int i3 = !AppMonitor.INSTANCE.isAppBackground() ? 1 : 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("data_from", dataFrom);
        eventMapBuilderNewBuilder.appendParam("duration", j2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("request_interval", j);
        if (jCurrentTimeMillis > 0) {
            j3 = jCurrentTimeMillis;
        }
        eventMapBuilderNewBuilder.appendParam("cold_start_interval", j3);
        eventMapBuilderNewBuilder.appendParam("is_foreground", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_app_widget_update", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "com.bytedance.android.ug.expore.widget.mob.AppWidgetMonitorUtils", "mobAppWidgetUpdate", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJ)V", "0");
    }
}
