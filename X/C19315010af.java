package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19315010af {
    public static final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_friends_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RelationMobKt", "com.ss.android.ugc.aweme.utils.RelationMobKt", "mobExitFriendsList", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_message_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RelationMobKt", "com.ss.android.ugc.aweme.utils.RelationMobKt", "mobEnterMessageFans", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("rec_uid", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", str3);
        eventMapBuilderNewBuilder.appendParam("card_type", "item");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_post", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RelationMobKt", "com.ss.android.ugc.aweme.utils.RelationMobKt", "mobFollowPost", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
