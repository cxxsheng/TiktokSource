package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.07ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1974307ha {
    public static void LIZ(String str, String str2, String str3) {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("leave_others_homepage");
        mobClickObtain.setLabelName(str);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("group_id", str2);
        eventJsonBuilderNewBuilder.addValuePair("author_id", str3);
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("author_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("leave_others_homepage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.statistics.FeedStatistics", "com.ss.android.ugc.aweme.main.statistics.FeedStatistics", "sendLeaveOthersHomepageEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
