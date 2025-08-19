package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0jk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296820jk5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("drag_exit_enable", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "mobDragEnable", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("drag_exit_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "mobDragFinish", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("drag_exit_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "mobDragStart", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("drag_exit_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "com.ss.android.ugc.aweme.view.swipe.DragExitMobHelper", "mobDragError", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
