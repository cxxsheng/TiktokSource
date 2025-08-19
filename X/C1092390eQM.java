package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092390eQM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LongPressNotInterestingReason reason) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        switch (C1092380eQL.LIZ[reason.ordinal()]) {
            case 1:
            case 2:
                str = "author";
                break;
            case 3:
            case 4:
                str = "music";
                break;
            case 5:
            case 6:
                str = "category";
                break;
            default:
                str = "default";
                break;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_reason", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingMobUtils", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingMobUtils", "mobCommonFeedDislikeReason", "(Lcom/ss/android/ugc/aweme/feed/experiment/LongPressNotInterestingReason;)V", "0");
    }

    public static void LIZIZ(Aweme aweme, String enterFrom, String toUserId, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", toUserId);
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        eventMapBuilderNewBuilder.appendParam("is_friend_watching", c2253641D2p.LJJZ(aweme));
        eventMapBuilderNewBuilder.appendParam("friend_user_id", c2253641D2p.LJIIIZ(aweme, true));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_familiar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingMobUtils", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingMobUtils", "mobFriendDislike", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
