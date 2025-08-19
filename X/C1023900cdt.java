package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0cdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023900cdt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, Aweme aweme) {
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("duplicate_aweme_type", String.valueOf(aweme.getAwemeType()));
            eventMapBuilderNewBuilder.appendParam("familiar_source_type", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_tab_duplicated", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "mobFamiliarFeedDuplicated", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
        }
    }

    public static void LIZ(String str, String str2, boolean z, Integer num, String str3) {
        String str4;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("come_from", str3);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilder.appendParam("is_fast", str4);
        eventMapBuilder.appendParam("duplicate_id", str);
        eventMapBuilder.appendParam("duplicate_aweme_type", String.valueOf(num));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_duplicate_filter", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarDuplicateStatistics", "mobDuplicateFromModel", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
