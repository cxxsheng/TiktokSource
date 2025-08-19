package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1146, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1146 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(long j, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_viewer_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "sendClosePageEvent", "(Ljava/lang/String;J)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_play_list");
        if (Intrinsics.areEqual(str2, "dismiss") || Intrinsics.areEqual(str2, "agree")) {
            eventMapBuilderNewBuilder.appendParam("exit_method", "");
            eventMapBuilderNewBuilder.appendParam("status", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("viewlist_permission_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics", "mobBrowseRecordPermissionCardEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
