package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryArea;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IE {
    public static final void LIZ(HistoryArea area, String str, String str2) {
        Intrinsics.checkNotNullParameter(area, "area");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("module", TrackUtils.Module.MAIN_HISTORY_V2.getValue());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("area", area.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("secondary_page_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "mobHistoryMoreClick", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/factory/block/history/HistoryArea;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZIZ(HistoryArea area, String str, String str2) {
        Intrinsics.checkNotNullParameter(area, "area");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("module", TrackUtils.Module.MAIN_HISTORY_V2.getValue());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("area", area.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("secondary_page_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.HistoryMobKt", "mobHistoryMoreShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/factory/block/history/HistoryArea;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
